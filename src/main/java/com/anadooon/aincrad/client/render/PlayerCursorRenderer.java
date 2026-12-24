package com.anadooon.aincrad.client.render;

import com.anadooon.aincrad.core.data.PlayerSaoData;
import com.anadooon.aincrad.registry.ModDataAttachments;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;

public final class PlayerCursorRenderer {
    private PlayerCursorRenderer() {
    }

    public static int getCursorHex(Player player) {
        PlayerSaoData data = player.getData(ModDataAttachments.PLAYER_SAO_DATA);
        return switch (data.getCursor()) {
            case GREEN -> 0xFF22C55E;
            case ORANGE -> 0xFFF59E0B;
            case RED -> 0xFFEF4444;
        };
    }

    public static boolean shouldRenderCursor(Player target) {
        Minecraft mc = Minecraft.getInstance();
        return mc.player != null && target != mc.player && !target.isInvisible();
    }
}
