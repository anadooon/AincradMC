package com.anadooon.aincrad.core.economy;

import com.anadooon.aincrad.item.SaoWeaponItem;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public final class ForgeUpgradeService {
    public static final int MAX_UPGRADE = 10;

    private ForgeUpgradeService() {
    }

    public static long getUpgradeCost(int currentLevel) {
        return 100L * (currentLevel + 1) * (currentLevel + 1);
    }

    public static boolean tryUpgrade(ServerPlayer player, ItemStack weapon) {
        if (!(weapon.getItem() instanceof SaoWeaponItem)) {
            return false;
        }
        int current = SaoWeaponItem.getUpgradeLevel(weapon);
        if (current >= MAX_UPGRADE) {
            return false;
        }
        long cost = getUpgradeCost(current);
        if (!ColManager.spendCol(player, cost)) {
            return false;
        }
        SaoWeaponItem.setUpgradeLevel(weapon, current + 1);
        return true;
    }
}
