package com.anadooon.aincrad.client.hud;

import com.anadooon.aincrad.AincradMod;
import com.anadooon.aincrad.client.screen.SaoMenuScreen;
import com.anadooon.aincrad.config.AincradClientConfig;
import com.anadooon.aincrad.core.data.PlayerSaoData;
import com.anadooon.aincrad.registry.ModDataAttachments;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class SaoHudOverlay {
    public static final Identifier ID = Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "sao_hud");

    private static final int BG_COLOR = 0xD01B2026;
    private static final int BORDER_COLOR = 0xE6F4F7FA;
    private static final int ACCENT_COLOR = 0xFF38BDF8;
    private static final int HP_GREEN = 0xFF22C55E;
    private static final int HP_YELLOW = 0xFFEAB308;
    private static final int HP_RED = 0xFFEF4444;

    private SaoHudOverlay() {
    }

    public static void render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || SaoMenuScreen.isMenuOpen()) {
            return;
        }

        int x = AincradClientConfig.HUD_OFFSET_X.get();
        int y = AincradClientConfig.HUD_OFFSET_Y.get();
        int width = 160;
        int height = 38;

        // Translucent SAO panel with 1px crisp border
        graphics.fill(x, y, x + width, y + height, BG_COLOR);
        graphics.outline(x, y, width, height, BORDER_COLOR);

        PlayerSaoData data = mc.player.getData(ModDataAttachments.PLAYER_SAO_DATA);
        String name = mc.player.getName().getString();
        Component lvText = Component.translatable("hud.aincrad.level", data.getLevel());

        graphics.text(mc.font, name, x + 6, y + 5, 0xFFF4F7FA, false);
        graphics.text(mc.font, lvText, x + width - mc.font.width(lvText) - 6, y + 5, ACCENT_COLOR, false);

        // Dynamic HP Bar
        float hp = mc.player.getHealth();
        float maxHp = Math.max(1.0f, mc.player.getMaxHealth());
        float ratio = Math.clamp(hp / maxHp, 0.0f, 1.0f);
        int barColor = ratio > 0.5f ? HP_GREEN : (ratio >= 0.2f ? HP_YELLOW : HP_RED);

        int barX = x + 6;
        int barY = y + 17;
        int barW = width - 12;
        int barH = 7;
        graphics.fill(barX, barY, barX + barW, barY + barH, 0xFF0F172A);
        graphics.fill(barX, barY, barX + (int) (barW * ratio), barY + barH, barColor);
        graphics.outline(barX, barY, barW, barH, BORDER_COLOR);

        // Col & Floor line
        Component colText = Component.translatable("hud.aincrad.col", data.getCol());
        Component floorText = Component.translatable("hud.aincrad.floor", data.getCurrentFloor());
        graphics.text(mc.font, colText, x + 6, y + 27, 0xFFFDE047, false);
        graphics.text(mc.font, floorText, x + width - mc.font.width(floorText) - 6, y + 27, 0xFFCBD5E1, false);
    }
}
