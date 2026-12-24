package com.anadooon.aincrad.combat;

import com.anadooon.aincrad.core.data.PartyManager;
import com.anadooon.aincrad.network.SwitchAlertPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class SwitchMechanicHandler {
    private static final Map<UUID, Long> SWITCH_WINDOWS = new ConcurrentHashMap<>();
    private static final int WINDOW_TICKS = 60;

    private SwitchMechanicHandler() {
    }

    public static void notifyPartySwitchWindow(ServerPlayer attacker) {
        long expiresAt = attacker.level().getGameTime() + WINDOW_TICKS;
        String attackerName = attacker.getName().getString();
        for (UUID memberId : PartyManager.getPartyMembers(attacker.getUUID())) {
            if (memberId.equals(attacker.getUUID())) {
                continue;
            }
            SWITCH_WINDOWS.put(memberId, expiresAt);
            ServerPlayer partner = attacker.level().getServer().getPlayerList().getPlayer(memberId);
            if (partner != null) {
                PacketDistributor.sendToPlayer(partner, new SwitchAlertPacket(attackerName, WINDOW_TICKS));
            }
        }
    }

    public static boolean tryExecuteSwitch(ServerPlayer player) {
        Long expiresAt = SWITCH_WINDOWS.remove(player.getUUID());
        if (expiresAt == null || player.level().getGameTime() > expiresAt) {
            return false;
        }
        player.addEffect(new MobEffectInstance(MobEffects.SPEED, 60, 1));
        player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 60, 0));
        return true;
    }
}
