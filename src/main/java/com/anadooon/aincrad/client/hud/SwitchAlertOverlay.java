package com.anadooon.aincrad.client.hud;

import com.anadooon.aincrad.AincradMod;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class SwitchAlertOverlay {
    public static final Identifier ID = Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "switch_alert");

    private static int remainingTicks = 0;

    private SwitchAlertOverlay() {
    }

    public static void trigger(int ticks) {
        remainingTicks = Math.max(remainingTicks, ticks);
    }

    public static void tick() {
        if (remainingTicks > 0) {
            remainingTicks--;
        }
    }

    public static void render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
        if (remainingTicks <= 0) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();

        int screenW = mc.getWindow().getGuiScaledWidth();
        int screenH = mc.getWindow().getGuiScaledHeight();
        Component text = Component.translatable("hud.aincrad.switch");
        int w = mc.font.width(text) + 16;
        int x = (screenW - w) / 2;
        int y = screenH / 3;

        graphics.fill(x, y, x + w, y + 18, 0xD01B2026);
        graphics.outline(x, y, w, 18, 0xFF38BDF8);
        graphics.centeredText(mc.font, text, screenW / 2, y + 5, 0xFF38BDF8);
    }
}
