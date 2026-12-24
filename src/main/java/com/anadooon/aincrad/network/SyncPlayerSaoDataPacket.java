package com.anadooon.aincrad.network;

import com.anadooon.aincrad.AincradMod;
import com.anadooon.aincrad.core.data.PlayerSaoData;
import com.anadooon.aincrad.registry.ModDataAttachments;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record SyncPlayerSaoDataPacket(
        int level,
        long xp,
        double baseAtk,
        double baseDef,
        long col,
        String cursor,
        int currentFloor,
        boolean dualWieldUnlocked
) implements CustomPacketPayload {

    public static final Type<SyncPlayerSaoDataPacket> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "sync_player_sao_data"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SyncPlayerSaoDataPacket> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT, SyncPlayerSaoDataPacket::level,
                    ByteBufCodecs.VAR_LONG, SyncPlayerSaoDataPacket::xp,
                    ByteBufCodecs.DOUBLE, SyncPlayerSaoDataPacket::baseAtk,
                    ByteBufCodecs.DOUBLE, SyncPlayerSaoDataPacket::baseDef,
                    ByteBufCodecs.VAR_LONG, SyncPlayerSaoDataPacket::col,
                    ByteBufCodecs.STRING_UTF8, SyncPlayerSaoDataPacket::cursor,
                    ByteBufCodecs.VAR_INT, SyncPlayerSaoDataPacket::currentFloor,
                    ByteBufCodecs.BOOL, SyncPlayerSaoDataPacket::dualWieldUnlocked,
                    SyncPlayerSaoDataPacket::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleClient(SyncPlayerSaoDataPacket pkt, IPayloadContext context) {
        context.enqueueWork(() -> {
            PlayerSaoData data = context.player().getData(ModDataAttachments.PLAYER_SAO_DATA);
            data.setLevel(pkt.level());
            data.setXp(pkt.xp());
            data.setBaseAtk(pkt.baseAtk());
            data.setBaseDef(pkt.baseDef());
            data.setCol(pkt.col());
            try {
                data.setCursor(PlayerSaoData.CursorColor.valueOf(pkt.cursor()));
            } catch (IllegalArgumentException ignored) {
                data.setCursor(PlayerSaoData.CursorColor.GREEN);
            }
            data.setCurrentFloor(pkt.currentFloor());
            data.setDualWieldUnlocked(pkt.dualWieldUnlocked());
        });
    }
}
