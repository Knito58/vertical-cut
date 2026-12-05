package de.knito.verticalcut;

import java.util.List;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

/**
 * Server to client: the answer to a {@link SlimeQueryPayload}. Of the asked
 * chunks, these are slime chunks. Not enabled = the server's config switched
 * the slime ball module off.
 */
public record SlimeAnswerPayload(boolean enabled, List<Long> asked, List<Long> slime) implements CustomPacketPayload {
	public static final Type<SlimeAnswerPayload> TYPE = new Type<>(VerticalCut.id("slime_answer"));
	public static final StreamCodec<RegistryFriendlyByteBuf, SlimeAnswerPayload> CODEC = StreamCodec.composite(
			ByteBufCodecs.BOOL, SlimeAnswerPayload::enabled,
			ByteBufCodecs.LONG.apply(ByteBufCodecs.list(SlimeChunks.MAX_CHUNKS)), SlimeAnswerPayload::asked,
			ByteBufCodecs.LONG.apply(ByteBufCodecs.list(SlimeChunks.MAX_CHUNKS)), SlimeAnswerPayload::slime,
			SlimeAnswerPayload::new);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
