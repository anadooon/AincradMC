package com.anadooon.aincrad.world;

import com.anadooon.aincrad.AincradMod;
import com.anadooon.aincrad.core.data.AincradWorldData;
import com.anadooon.aincrad.core.data.PlayerSaoData;
import com.anadooon.aincrad.core.economy.ColManager;
import com.anadooon.aincrad.registry.ModDataAttachments;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class FloorManager {
    private static final Map<Integer, FloorDefinition> FLOORS = new LinkedHashMap<>();

    static {
        register(new FloorDefinition(1, "floor_1", 1, new BlockPos(0, 65, 0), 48, new BlockPos(0, 65, 160), "illfang_kobold_lord"));
    }

    private FloorManager() {
    }

    public static void register(FloorDefinition def) {
        FLOORS.put(def.floorNumber(), def);
    }

    public static Optional<FloorDefinition> getFloor(int floorNumber) {
        return Optional.ofNullable(FLOORS.get(floorNumber));
    }

    public static ResourceKey<Level> getDimensionKey(int floorNumber) {
        return ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "floor_" + floorNumber));
    }

    public static boolean teleportToFloor(ServerPlayer player, int floorNumber) {
        AincradWorldData worldData = AincradWorldData.get(player.level().getServer());
        if (!worldData.isFloorUnlocked(floorNumber)) {
            player.sendOverlayMessage(Component.translatable("message.aincrad.floor_locked", floorNumber));
            return false;
        }
        FloorDefinition def = FLOORS.get(floorNumber);
        if (def == null) {
            return false;
        }
        ServerLevel targetLevel = player.level().getServer().getLevel(getDimensionKey(floorNumber));
        if (targetLevel == null) {
            targetLevel = player.level().getServer().overworld();
        }
        BlockPos pos = def.citySpawn();
        player.teleportTo(targetLevel, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5,
                Set.of(), player.getYRot(), player.getXRot(), false);

        PlayerSaoData data = player.getData(ModDataAttachments.PLAYER_SAO_DATA);
        data.setCurrentFloor(floorNumber);
        ColManager.syncToClient(player);
        player.sendOverlayMessage(Component.translatable("message.aincrad.teleported_floor", floorNumber));
        return true;
    }

    public static boolean isInSafeZone(Level level, BlockPos pos) {
        for (FloorDefinition def : FLOORS.values()) {
            if (level.dimension().equals(getDimensionKey(def.floorNumber())) || level.dimension().equals(Level.OVERWORLD)) {
                double dx = pos.getX() - def.citySpawn().getX();
                double dz = pos.getZ() - def.citySpawn().getZ();
                if (dx * dx + dz * dz <= (double) def.safeZoneRadius() * def.safeZoneRadius()) {
                    return true;
                }
            }
        }
        return false;
    }
}
