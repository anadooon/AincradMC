package com.anadooon.aincrad.client;

import com.anadooon.aincrad.AincradMod;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

public final class ModKeybinds {
    public static final KeyMapping.Category CATEGORY =
            new KeyMapping.Category(Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "aincrad"));

    public static final KeyMapping OPEN_MENU = new KeyMapping(
            "key.aincrad.open_menu",
            InputConstants.KEY_M,
            CATEGORY
    );

    public static final KeyMapping SWORD_SKILL = new KeyMapping(
            "key.aincrad.sword_skill",
            InputConstants.KEY_R,
            CATEGORY
    );

    public static final KeyMapping SWITCH_ACTION = new KeyMapping(
            "key.aincrad.switch_action",
            InputConstants.KEY_G,
            CATEGORY
    );

    private ModKeybinds() {
    }

    public static void register(RegisterKeyMappingsEvent event) {
        event.register(OPEN_MENU);
        event.register(SWORD_SKILL);
        event.register(SWITCH_ACTION);
    }
}
