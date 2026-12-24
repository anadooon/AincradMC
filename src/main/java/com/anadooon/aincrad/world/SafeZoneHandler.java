package com.anadooon.aincrad.world;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

public final class SafeZoneHandler {
    private SafeZoneHandler() {
    }

    public static void onLivingDamage(LivingIncomingDamageEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            if (FloorManager.isInSafeZone(player.level(), player.blockPosition())) {
                event.setCanceled(true);
            }
        }
    }

    public static void onBlockBreak(PlayerInteractEvent.LeftClickBlock event) {
        if (event.getEntity() instanceof ServerPlayer player && !player.isCreative()) {
            if (FloorManager.isInSafeZone(player.level(), event.getPos())) {
                event.setCanceled(true);
            }
        }
    }

    public static void onBlockPlace(BlockEvent.EntityPlaceEvent event) {
        if (event.getEntity() instanceof ServerPlayer player && !player.isCreative()) {
            if (FloorManager.isInSafeZone(player.level(), event.getPos())) {
                event.setCanceled(true);
            }
        }
    }
}
