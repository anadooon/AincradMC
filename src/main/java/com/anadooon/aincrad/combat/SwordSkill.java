package com.anadooon.aincrad.combat;

public record SwordSkill(
        String id,
        double damageMultiplier,
        double range,
        double arcDegrees,
        double dashImpulse,
        int cooldownTicks,
        int postMotionFreezeTicks,
        boolean requiresDualWield,
        int trailColorHex
) {
}
