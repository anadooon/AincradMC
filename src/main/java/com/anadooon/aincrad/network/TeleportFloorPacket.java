package com.anadooon.aincrad.network;

import com.anadooon.aincrad.AincradMod;
import com.anadooon.aincrad.world.FloorManager;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record TeleportFloorPacket(int targetFloor) implements CustomPacketPayload {
    public static final Type<TeleportFloorPacket> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "teleport_floor"));

    public static final StreamCodec<RegistryFriendlyByteBuf, TeleportFloorPacket> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT, TeleportFloorPacket::targetFloor,
                    TeleportFloorPacket::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(TeleportFloorPacket pkt, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player) || !player.isAlive()) {
                return;
            }
            if (pkt.targetFloor() < 1 || pkt.targetFloor() > 10) {
                return;
            }
            FloorManager.teleportToFloor(player, pkt.targetFloor());
        });
    }
}
