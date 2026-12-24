package com.anadooon.aincrad.client.hud;

import com.anadooon.aincrad.AincradMod;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class BossBarOverlay {
    public static final Identifier ID = Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "boss_bar");

    private static Component activeBossName = Component.empty();
    private static float healthRatio = 0.0f;
    private static int remainingBars = 0;

    private BossBarOverlay() {
    }

    public static void setBossState(Component name, float ratio, int bars) {
        activeBossName = name;
        healthRatio = Math.clamp(ratio, 0.0f, 1.0f);
        remainingBars = Math.max(0, bars);
    }

    public static void clear() {
        remainingBars = 0;
        activeBossName = Component.empty();
    }

    public static void render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
        if (remainingBars <= 0) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();

        int screenW = mc.getWindow().getGuiScaledWidth();
        int barW = 200;
        int barH = 8;
        int x = (screenW - barW) / 2;
        int y = 14;

        graphics.centeredText(mc.font, activeBossName, screenW / 2, y - 10, 0xFFF4F7FA);
        graphics.fill(x - 1, y - 1, x + barW + 1, y + barH + 1, 0xD01B2026);
        graphics.fill(x, y, x + (int) (barW * healthRatio), y + barH, 0xFFEF4444);
        graphics.outline(x - 1, y - 1, barW + 2, barH + 2, 0xE6F4F7FA);

        String counter = "x" + remainingBars;
        graphics.text(mc.font, counter, x + barW + 6, y, 0xFF38BDF8, false);
    }
}
