package com.anadooon.aincrad.world;

import com.anadooon.aincrad.core.data.AincradWorldData;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;

public final class BossRoomTrigger {
    private BossRoomTrigger() {
    }

    public static void onBossDefeated(ServerLevel level, String bossId, int unlockedFloor) {
        AincradWorldData worldData = AincradWorldData.get(level.getServer());
        worldData.markBossDefeated(bossId, unlockedFloor);
        level.getServer().getPlayerList().broadcastSystemMessage(
                Component.translatable("message.aincrad.boss_defeated", bossId, unlockedFloor),
                false
        );
    }
}
