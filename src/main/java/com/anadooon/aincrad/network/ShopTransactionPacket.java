package com.anadooon.aincrad.network;

import com.anadooon.aincrad.AincradMod;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ShopTransactionPacket(String shopId, String itemId, int quantity, boolean isBuy) implements CustomPacketPayload {
    public static final Type<ShopTransactionPacket> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "shop_transaction"));

    public static final StreamCodec<RegistryFriendlyByteBuf, ShopTransactionPacket> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.STRING_UTF8, ShopTransactionPacket::shopId,
                    ByteBufCodecs.STRING_UTF8, ShopTransactionPacket::itemId,
                    ByteBufCodecs.VAR_INT, ShopTransactionPacket::quantity,
                    ByteBufCodecs.BOOL, ShopTransactionPacket::isBuy,
                    ShopTransactionPacket::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServer(ShopTransactionPacket pkt, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player) || !player.isAlive()) {
                return;
            }
            if (pkt.quantity() <= 0 || pkt.quantity() > 64) {
                return;
            }
            AincradMod.LOGGER.debug("Player {} shop transaction {} x{} (buy={})",
                    player.getName().getString(), pkt.itemId(), pkt.quantity(), pkt.isBuy());
        });
    }
}
