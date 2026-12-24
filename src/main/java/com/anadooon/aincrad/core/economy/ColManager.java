package com.anadooon.aincrad.core.economy;

import com.anadooon.aincrad.core.data.PlayerSaoData;
import com.anadooon.aincrad.network.SyncPlayerSaoDataPacket;
import com.anadooon.aincrad.registry.ModDataAttachments;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;

public final class ColManager {
    private ColManager() {
    }

    public static long getCol(ServerPlayer player) {
        return player.getData(ModDataAttachments.PLAYER_SAO_DATA).getCol();
    }

    public static void addCol(ServerPlayer player, long amount) {
        if (amount <= 0) {
            return;
        }
        PlayerSaoData data = player.getData(ModDataAttachments.PLAYER_SAO_DATA);
        data.addCol(amount);
        syncToClient(player);
    }

    public static boolean spendCol(ServerPlayer player, long amount) {
        PlayerSaoData data = player.getData(ModDataAttachments.PLAYER_SAO_DATA);
        if (!data.spendCol(amount)) {
            return false;
        }
        syncToClient(player);
        return true;
    }

    public static void syncToClient(ServerPlayer player) {
        PlayerSaoData data = player.getData(ModDataAttachments.PLAYER_SAO_DATA);
        PacketDistributor.sendToPlayer(player, new SyncPlayerSaoDataPacket(
                data.getLevel(),
                data.getXp(),
                data.getBaseAtk(),
                data.getBaseDef(),
                data.getCol(),
                data.getCursor().name(),
                data.getCurrentFloor(),
                data.isDualWieldUnlocked()
        ));
    }
}
