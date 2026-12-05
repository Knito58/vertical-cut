package de.knito.verticalcut;

import java.util.List;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

/** Client to server: which of these chunks (see {@link SlimeChunks#pack}) are slime chunks? */
public record SlimeQueryPayload(List<Long> chunks) implements CustomPacketPayload {
	public static final Type<SlimeQueryPayload> TYPE = new Type<>(VerticalCut.id("slime_query"));
	public static final StreamCodec<RegistryFriendlyByteBuf, SlimeQueryPayload> CODEC = StreamCodec.composite(
			ByteBufCodecs.LONG.apply(ByteBufCodecs.list(SlimeChunks.MAX_CHUNKS)), SlimeQueryPayload::chunks,
			SlimeQueryPayload::new);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
