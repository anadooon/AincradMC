package com.anadooon.aincrad.combat;

import com.anadooon.aincrad.AincradMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class StatusEffectRegistry {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, AincradMod.MOD_ID);

    public static final DeferredHolder<MobEffect, MobEffect> PARALYSIS =
            MOB_EFFECTS.register("paralysis", () -> new SaoMobEffect(MobEffectCategory.HARMFUL, 0xF59E0B)
                    .addAttributeModifier(
                            Attributes.MOVEMENT_SPEED,
                            Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "paralysis_slow"),
                            -0.85,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    ));

    public static final DeferredHolder<MobEffect, MobEffect> BLEED =
            MOB_EFFECTS.register("bleed", () -> new SaoMobEffect(MobEffectCategory.HARMFUL, 0xDC2626));

    public static final DeferredHolder<MobEffect, MobEffect> POST_MOTION_FREEZE =
            MOB_EFFECTS.register("post_motion_freeze", () -> new SaoMobEffect(MobEffectCategory.NEUTRAL, 0x38BDF8)
                    .addAttributeModifier(
                            Attributes.MOVEMENT_SPEED,
                            Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "post_motion_slow"),
                            -0.65,
                            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                    ));

    private StatusEffectRegistry() {
    }

    private static class SaoMobEffect extends MobEffect {
        protected SaoMobEffect(MobEffectCategory category, int color) {
            super(category, color);
        }
    }
}
