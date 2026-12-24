package com.anadooon.aincrad.client.screen;

import com.anadooon.aincrad.AincradMod;
import com.anadooon.aincrad.core.data.PlayerSaoData;
import com.anadooon.aincrad.registry.ModDataAttachments;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.Locale;

public class SaoMenuScreen extends Screen {
    private static final int PANEL_BG = 0xCC1B2026;
    private static final int TAB_BG = 0xC81B2026;
    private static final int TAB_HOVER_BG = 0xD82A313A;
    private static final int BORDER_DEFAULT = 0xE6F4F7FA;
    private static final int AMBER_ACTIVE = 0xFFF59E0B;
    private static final int ACCENT_CYAN = 0xFF38BDF8;
    private static final int SEPARATOR_COLOR = 0x80F4F7FA;

    private static boolean menuOpen = false;

    public static boolean isMenuOpen() {
        return menuOpen;
    }

    public enum Tab {
        STATS("menu.aincrad.stats", "textures/gui/icon_stats.png"),
        EQUIPMENT("menu.aincrad.equipment", "textures/gui/icon_sword.png"),
        ITEMS("menu.aincrad.items", "textures/gui/icon_col.png"),
        PARTY("menu.aincrad.party", "textures/gui/icon_party.png"),
        TELEPORT("menu.aincrad.teleport", "textures/gui/icon_map.png");

        private final String langKey;
        private final Identifier icon;

        Tab(String langKey, String iconPath) {
            this.langKey = langKey;
            this.icon = Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, iconPath);
        }

        public Component label() {
            return Component.translatable(langKey);
        }

        public Identifier icon() {
            return icon;
        }
    }

    private Tab activeTab = Tab.STATS;

    public SaoMenuScreen() {
        super(Component.translatable("menu.aincrad.title"));
    }

    @Override
    protected void init() {
        super.init();
        menuOpen = true;

        int startX = tabStartX();
        int startY = tabStartY();
        int btnW = 104;
        int btnH = 22;
        int gap = 4;

        Tab[] tabs = Tab.values();
        for (int i = 0; i < tabs.length; i++) {
            Tab tab = tabs[i];
            int y = startY + i * (btnH + gap);
            this.addRenderableWidget(new SaoTabButton(startX, y, btnW, btnH, tab));
        }
    }

    @Override
    public void removed() {
        menuOpen = false;
        super.removed();
    }

    @Override
    protected void extractBlurredBackground(GuiGraphicsExtractor graphics) {
        // No heavy menu blur; keep the world crisp behind the translucent SAO panels.
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, this.width, this.height, 0x24000000);
    }

    private int tabStartX() {
        return this.width / 2 - 155;
    }

    private int tabStartY() {
        return this.height / 2 - 68;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);

        int panelX = tabStartX() + 104 + 10;
        int panelY = tabStartY();
        int panelW = 205;
        int panelH = 126;

        graphics.fill(panelX, panelY, panelX + panelW, panelY + panelH, PANEL_BG);
        graphics.outline(panelX, panelY, panelW, panelH, BORDER_DEFAULT);

        // Header + 1px separator
        graphics.text(this.font, activeTab.label(), panelX + 10, panelY + 8, ACCENT_CYAN, false);
        graphics.fill(panelX + 8, panelY + 20, panelX + panelW - 8, panelY + 21, SEPARATOR_COLOR);

        if (this.minecraft != null && this.minecraft.player != null && activeTab == Tab.STATS) {
            PlayerSaoData data = this.minecraft.player.getData(ModDataAttachments.PLAYER_SAO_DATA);
            int col1X = panelX + 10;
            int col2X = panelX + 112;

            // Level & Cursor
            graphics.text(this.font, Component.translatable("hud.aincrad.level", data.getLevel()), col1X, panelY + 27, 0xFFF4F7FA, false);
            int cursorColor = switch (data.getCursor()) {
                case GREEN -> 0xFF22C55E;
                case ORANGE -> 0xFFF59E0B;
                case RED -> 0xFFEF4444;
            };
            Component cursorLabel = Component.translatable("cursor.aincrad." + data.getCursor().name().toLowerCase(Locale.ROOT));
            graphics.text(this.font, Component.translatable("menu.aincrad.cursor", cursorLabel), col2X, panelY + 27, cursorColor, false);

            // XP Bar
            long xp = data.getXp();
            long needed = Math.max(1L, data.xpForNextLevel());
            float xpRatio = Math.clamp((float) xp / (float) needed, 0.0f, 1.0f);
            graphics.text(this.font, Component.translatable("menu.aincrad.xp", xp, needed), col1X, panelY + 41, 0xFFCBD5E1, false);
            int xpBarY = panelY + 51;
            int xpBarW = panelW - 20;
            graphics.fill(col1X, xpBarY, col1X + xpBarW, xpBarY + 5, 0xFF0F172A);
            graphics.fill(col1X, xpBarY, col1X + (int) (xpBarW * xpRatio), xpBarY + 5, ACCENT_CYAN);
            graphics.outline(col1X, xpBarY, xpBarW, 5, SEPARATOR_COLOR);

            // HP & Floor
            float hp = this.minecraft.player.getHealth();
            float maxHp = Math.max(1.0f, this.minecraft.player.getMaxHealth());
            float hpRatio = Math.clamp(hp / maxHp, 0.0f, 1.0f);
            int hpColor = hpRatio > 0.5f ? 0xFF22C55E : (hpRatio >= 0.2f ? 0xFFEAB308 : 0xFFEF4444);
            String hpStr = String.format(Locale.ROOT, "%.0f / %.0f", hp, maxHp);
            graphics.text(this.font, Component.translatable("menu.aincrad.hp", hpStr), col1X, panelY + 63, hpColor, false);
            graphics.text(this.font, Component.translatable("hud.aincrad.floor", data.getCurrentFloor()), col2X, panelY + 63, 0xFFCBD5E1, false);

            // ATK & DEF
            graphics.text(this.font, Component.translatable("menu.aincrad.atk", String.format(Locale.ROOT, "%.1f", data.getBaseAtk())), col1X, panelY + 80, 0xFFF4F7FA, false);
            graphics.text(this.font, Component.translatable("menu.aincrad.def", String.format(Locale.ROOT, "%.1f", data.getBaseDef())), col2X, panelY + 80, 0xFFF4F7FA, false);

            // Col
            graphics.text(this.font, Component.translatable("hud.aincrad.col", data.getCol()), col1X, panelY + 98, 0xFFFDE047, false);
        } else {
            graphics.text(this.font, Component.translatable("menu.aincrad.coming_soon"), panelX + 10, panelY + 30, 0xFF94A3B8, false);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private final class SaoTabButton extends AbstractButton {
        private final Tab tab;

        private SaoTabButton(int x, int y, int width, int height, Tab tab) {
            super(x, y, width, height, tab.label());
            this.tab = tab;
        }

        @Override
        public void onPress(InputWithModifiers input) {
            SaoMenuScreen.this.activeTab = this.tab;
        }

        @Override
        protected void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
            boolean active = SaoMenuScreen.this.activeTab == this.tab;
            int bg = this.isHoveredOrFocused() ? TAB_HOVER_BG : TAB_BG;
            int border = active ? AMBER_ACTIVE : BORDER_DEFAULT;
            int textColor = active ? AMBER_ACTIVE : 0xFFF4F7FA;

            graphics.fill(this.getX(), this.getY(), this.getX() + this.getWidth(), this.getY() + this.getHeight(), bg);
            graphics.outline(this.getX(), this.getY(), this.getWidth(), this.getHeight(), border);
            graphics.blit(RenderPipelines.GUI_TEXTURED, this.tab.icon(), this.getX() + 5, this.getY() + 3, 0.0f, 0.0f, 16, 16, 16, 16);
            graphics.text(Minecraft.getInstance().font, this.tab.label(), this.getX() + 25, this.getY() + 7, textColor, false);
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput narration) {
            this.defaultButtonNarrationText(narration);
        }
    }
}
