package de.knito.verticalcut.client;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.Level;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

import de.knito.verticalcut.SlimeAnswerPayload;
import de.knito.verticalcut.SlimeChunks;
import de.knito.verticalcut.SlimeQueryPayload;

/**
 * Slime ball module, client side: asks the server about the chunks along the
 * cut it doesn't know yet, and remembers the answers until the player leaves
 * the world (slime chunks never change). Also decides what the lamp on the frame shows.
 */
final class SlimeView {
	/** What the lamp on the frame shows. */
	enum Lamp {
		/** Black: you don't stand in a slime chunk. */
		DARK,
		/** Green: you stand in a slime chunk. */
		SLIME,
		/** Red cross: no answers (not the Overworld, server without the mod or switched off, no answer in time). */
		BROKEN
	}

	/** No answer for this long: the lamp shows the red cross. */
	private static final long ANSWER_MILLIS = 3000;

	private final Set<Long> known = new HashSet<>();
	private final Set<Long> slime = new HashSet<>();
	private final Set<Long> pending = new HashSet<>();
	/** When the oldest unanswered question was sent; 0 = none open. */
	private long askedAt;
	/** The server's config switched the module off. */
	private boolean switchedOff;
	private ClientLevel level;
	/** Counts up with every answer, so the picture knows to redraw. */
	private int version;

	/** Forgets everything; on joining a world. */
	void reset() {
		known.clear();
		slime.clear();
		pending.clear();
		askedAt = 0;
		switchedOff = false;
		level = null;
		version++;
	}

	int version() {
		return version;
	}

	boolean isSlime(long chunk) {
		return slime.contains(chunk);
	}

	/**
	 * Asks about the chunks the player and the cut stand in that are not known yet.
	 *
	 * @param chunks chunks of the cut's columns, see {@link SlimeChunks#pack}
	 */
	Lamp tick(Minecraft client, long[] chunks, int count) {
		if (client.level != level) {
			// Questions asked in another dimension stay unanswered: ask again.
			level = client.level;
			pending.clear();
			askedAt = 0;
		}
		if (level.dimension() != Level.OVERWORLD || switchedOff
				|| !ClientPlayNetworking.canSend(SlimeQueryPayload.TYPE)) {
			return Lamp.BROKEN;
		}
		long here = SlimeChunks.pack(client.player.getBlockX() >> 4, client.player.getBlockZ() >> 4);
		List<Long> ask = new ArrayList<>();
		addQuestion(ask, here);
		for (int i = 0; i < count; i++) {
			addQuestion(ask, chunks[i]);
		}
		long now = System.currentTimeMillis();
		if (!ask.isEmpty()) {
			ClientPlayNetworking.send(new SlimeQueryPayload(ask));
			pending.addAll(ask);
			if (askedAt == 0) {
				askedAt = now;
			}
		}
		if (askedAt != 0 && now - askedAt > ANSWER_MILLIS) {
			return Lamp.BROKEN;
		}
		return slime.contains(here) ? Lamp.SLIME : Lamp.DARK;
	}

	private void addQuestion(List<Long> ask, long chunk) {
		if (ask.size() < SlimeChunks.MAX_CHUNKS && !known.contains(chunk) && !pending.contains(chunk)
				&& !ask.contains(chunk)) {
			ask.add(chunk);
		}
	}

	void answer(SlimeAnswerPayload answer) {
		if (!answer.enabled()) {
			switchedOff = true;
		}
		known.addAll(answer.asked());
		pending.removeAll(answer.asked());
		slime.addAll(answer.slime());
		askedAt = pending.isEmpty() ? 0 : System.currentTimeMillis();
		version++;
	}
}
