package de.knito.verticalcut;

import java.util.List;
import java.util.Random;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

/**
 * Slime ball module: which chunks are slime chunks. Only the server knows
 * the world seed, so the client asks it about the chunks along the cut.
 */
public final class SlimeChunks {
	/** Slimes only spawn in slime chunks below this Y (vanilla rule). */
	public static final int BELOW_Y = 40;
	/** Most chunks one question may hold. */
	public static final int MAX_CHUNKS = 64;

	private SlimeChunks() {
	}

	/** One number for a chunk position, as the questions and answers carry it. */
	public static long pack(int chunkX, int chunkZ) {
		return (long) chunkX << 32 | chunkZ & 0xFFFFFFFFL;
	}

	/** The vanilla Java Edition formula. Swamps don't count, only the chunk. */
	static boolean isSlimeChunk(long seed, long chunk) {
		int x = (int) (chunk >> 32);
		int z = (int) chunk;
		return new Random(seed + (long) (x * x * 4987142) + (long) (x * 5947611) + (long) (z * z) * 4392871L
				+ (long) (z * 389711) ^ 987234911L).nextInt(10) == 0;
	}

	/** Answers a client's question. Outside the Overworld there are no slime chunks, and no answer. */
	static void answer(ServerPlayer player, SlimeQueryPayload query) {
		ServerLevel level = player.level();
		if (level.dimension() != Level.OVERWORLD) {
			return;
		}
		if (!VerticalCutConfig.get().slimeChunks) {
			ServerPlayNetworking.send(player, new SlimeAnswerPayload(false, query.chunks(), List.of()));
			return;
		}
		long seed = level.getSeed();
		List<Long> slime = query.chunks().stream().filter(chunk -> isSlimeChunk(seed, chunk)).toList();
		ServerPlayNetworking.send(player, new SlimeAnswerPayload(true, query.chunks(), slime));
	}
}
