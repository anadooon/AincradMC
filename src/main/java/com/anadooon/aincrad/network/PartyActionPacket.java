package com.anadooon.aincrad.network;

import com.anadooon.aincrad.AincradMod;
import com.anadooon.aincrad.core.data.PartyManager;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.UUID;

public record PartyActionPacket(String action, String targetUuid) implements CustomPacketPayload {
    public static final Type<PartyActionPacket> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "party_action"));

    public static final StreamCodec<RegistryFriendlyByteBuf, PartyActionPacket> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.STRING_UTF8, PartyActionPacket::action,
                    ByteBufCodecs.STRING_UTF8, PartyActionPacket::targetUuid,
                    PartyActionPacket::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(PartyActionPacket pkt, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) {
                return;
            }
            switch (pkt.action()) {
                case "create" -> PartyManager.createParty(player.getUUID());
                case "leave" -> PartyManager.leaveParty(player.getUUID());
                case "invite" -> {
                    try {
                        UUID target = UUID.fromString(pkt.targetUuid());
                        PartyManager.addMember(player.getUUID(), target);
                    } catch (IllegalArgumentException ignored) {
                    }
                }
                default -> {
                }
            }
        });
    }
}
