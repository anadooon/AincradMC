package com.anadooon.aincrad.network;

import com.anadooon.aincrad.AincradMod;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record SwitchAlertPacket(String partnerName, int bonusTicks) implements CustomPacketPayload {
    public static final Type<SwitchAlertPacket> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "switch_alert"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SwitchAlertPacket> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.STRING_UTF8, SwitchAlertPacket::partnerName,
                    ByteBufCodecs.VAR_INT, SwitchAlertPacket::bonusTicks,
                    SwitchAlertPacket::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleClient(SwitchAlertPacket pkt, IPayloadContext context) {
        context.enqueueWork(() ->
                AincradMod.LOGGER.debug("Switch alert received from {} ({} ticks)", pkt.partnerName(), pkt.bonusTicks())
        );
    }
}
