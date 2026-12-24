package com.anadooon.aincrad.world;

import net.minecraft.core.BlockPos;

public record FloorDefinition(
        int floorNumber,
        String id,
        int recommendedLevel,
        BlockPos citySpawn,
        int safeZoneRadius,
        BlockPos bossRoomCenter,
        String bossId
) {
}
