package com.anadooon.aincrad.combat;

import com.anadooon.aincrad.config.AincradServerConfig;
import com.anadooon.aincrad.core.data.PlayerSaoData;
import com.anadooon.aincrad.item.SaoWeaponItem;
import com.anadooon.aincrad.registry.ModDataAttachments;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public final class DualWieldHandler {
    private DualWieldHandler() {
    }

    public static boolean canDualWield(ServerPlayer player) {
        PlayerSaoData data = player.getData(ModDataAttachments.PLAYER_SAO_DATA);
        if (!data.isDualWieldUnlocked() && data.getLevel() < AincradServerConfig.DUAL_WIELD_UNLOCK_LEVEL.get()) {
            return false;
        }
        ItemStack main = player.getMainHandItem();
        ItemStack off = player.getOffhandItem();
        return main.getItem() instanceof SaoWeaponItem && off.getItem() instanceof SaoWeaponItem;
    }

    public static double getOffhandBonusAtk(ServerPlayer player) {
        if (!canDualWield(player)) {
            return 0.0;
        }
        ItemStack off = player.getOffhandItem();
        if (off.getItem() instanceof SaoWeaponItem weapon) {
            return weapon.getEffectiveAtk(off) * 0.65;
        }
        return 0.0;
    }
}
