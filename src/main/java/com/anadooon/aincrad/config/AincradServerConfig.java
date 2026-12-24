package com.anadooon.aincrad.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class AincradServerConfig {
    public enum DeathMode {
        HARDCORE_BAN,
        SPECTATOR,
        LOSS_COL,
        RESPAWN_CITY
    }

    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.EnumValue<DeathMode> DEATH_MODE = BUILDER
            .comment("Behavior when a player dies in Aincrad.")
            .defineEnum("deathMode", DeathMode.RESPAWN_CITY);

    public static final ModConfigSpec.DoubleValue COL_LOSS_PERCENT = BUILDER
            .comment("Percentage of Col lost on death when deathMode is LOSS_COL.")
            .defineInRange("colLossPercent", 0.25, 0.0, 1.0);

    public static final ModConfigSpec.DoubleValue MOB_HP_MULTIPLIER = BUILDER
            .comment("Global multiplier for Aincrad mob and boss max HP.")
            .defineInRange("mobHpMultiplier", 1.0, 0.1, 10.0);

    public static final ModConfigSpec.DoubleValue MOB_DAMAGE_MULTIPLIER = BUILDER
            .comment("Global multiplier for Aincrad mob and boss damage.")
            .defineInRange("mobDamageMultiplier", 1.0, 0.1, 10.0);

    public static final ModConfigSpec.BooleanValue PVP_ENABLED = BUILDER
            .comment("Whether PvP and Orange/Red cursor karma are enabled outside safe zones.")
            .define("pvpEnabled", true);

    public static final ModConfigSpec.IntValue DUAL_WIELD_UNLOCK_LEVEL = BUILDER
            .comment("Minimum player level required to unlock Dual Wielding.")
            .defineInRange("dualWieldUnlockLevel", 30, 1, 100);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private AincradServerConfig() {
    }
}
