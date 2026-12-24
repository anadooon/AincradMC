package com.anadooon.aincrad.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;

public final class SwordSkillTrailRenderer {
    private static int trailTicks = 0;

    private SwordSkillTrailRenderer() {
    }

    public static void triggerTrail(int ticks) {
        trailTicks = Math.max(trailTicks, ticks);
    }

    public static void tick() {
        if (trailTicks <= 0) {
            return;
        }
        trailTicks--;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) {
            return;
        }
        Vec3 look = mc.player.getLookAngle().normalize();
        Vec3 pos = mc.player.getEyePosition().add(look.scale(1.2));
        mc.level.addParticle(ParticleTypes.ELECTRIC_SPARK, pos.x, pos.y, pos.z, 0.0, 0.02, 0.0);
    }
}
