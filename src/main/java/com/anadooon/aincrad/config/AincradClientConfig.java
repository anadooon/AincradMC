package com.anadooon.aincrad.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class AincradClientConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.DoubleValue HUD_SCALE = BUILDER
            .comment("Scale factor for the SAO HUD overlay.")
            .defineInRange("hudScale", 1.0, 0.5, 2.0);

    public static final ModConfigSpec.DoubleValue HUD_OPACITY = BUILDER
            .comment("Opacity of SAO HUD panels (0.1 to 1.0).")
            .defineInRange("hudOpacity", 0.85, 0.1, 1.0);

    public static final ModConfigSpec.IntValue HUD_OFFSET_X = BUILDER
            .comment("Horizontal offset in pixels for the top-left player HUD.")
            .defineInRange("hudOffsetX", 10, 0, 500);

    public static final ModConfigSpec.IntValue HUD_OFFSET_Y = BUILDER
            .comment("Vertical offset in pixels for the top-left player HUD.")
            .defineInRange("hudOffsetY", 10, 0, 500);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private AincradClientConfig() {
    }
}
