package com.anadooon.aincrad.combat;

import com.anadooon.aincrad.core.data.PlayerSaoData;
import com.anadooon.aincrad.item.SaoWeaponItem;
import com.anadooon.aincrad.registry.ModDataAttachments;
import com.anadooon.aincrad.registry.ModParticles;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.List;

public final class SwordSkillHandler {
    private SwordSkillHandler() {
    }

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            player.getData(ModDataAttachments.PLAYER_SAO_DATA).tickCooldowns();
        }
    }

    public static boolean executeSkill(ServerPlayer player, String skillId) {
        SwordSkill skill = SwordSkillRegistry.get(skillId).orElse(null);
        if (skill == null || !player.isAlive()) {
            return false;
        }
        PlayerSaoData data = player.getData(ModDataAttachments.PLAYER_SAO_DATA);
        if (!data.hasSkill(skillId) || data.getCooldown(skillId) > 0) {
            return false;
        }
        if (skill.requiresDualWield() && !DualWieldHandler.canDualWield(player)) {
            return false;
        }

        ItemStack main = player.getMainHandItem();
        double weaponAtk = main.getItem() instanceof SaoWeaponItem w ? w.getEffectiveAtk(main) : 4.0;
        double totalAtk = data.getBaseAtk() + weaponAtk + DualWieldHandler.getOffhandBonusAtk(player);
        float damage = (float) (totalAtk * skill.damageMultiplier());

        // Server-side dash impulse
        Vec3 look = player.getLookAngle().normalize();
        if (skill.dashImpulse() > 0.0) {
            player.push(look.x * skill.dashImpulse(), 0.12, look.z * skill.dashImpulse());
        }

        // Geometric arc/range hit detection
        Vec3 origin = player.getEyePosition();
        AABB box = player.getBoundingBox().inflate(skill.range());
        List<LivingEntity> targets = player.level().getEntitiesOfClass(LivingEntity.class, box,
                e -> e != player && e.isAlive() && e.distanceTo(player) <= skill.range());

        double minDot = Math.cos(Math.toRadians(skill.arcDegrees() * 0.5));
        for (LivingEntity target : targets) {
            Vec3 toTarget = target.getEyePosition().subtract(origin).normalize();
            if (look.dot(toTarget) >= minDot) {
                target.hurtServer(player.level(), player.damageSources().playerAttack(player), damage);
            }
        }

        // Slash particles
        if (player.level() instanceof ServerLevel serverLevel) {
            Vec3 slashPos = origin.add(look.scale(1.5));
            serverLevel.sendParticles(ModParticles.SKILL_SLASH.get(), slashPos.x, slashPos.y, slashPos.z, 8, 0.3, 0.2, 0.3, 0.05);
        }

        data.setCooldown(skillId, skill.cooldownTicks());
        if (skill.postMotionFreezeTicks() > 0) {
            player.addEffect(new MobEffectInstance(StatusEffectRegistry.POST_MOTION_FREEZE, skill.postMotionFreezeTicks(), 0, false, false));
        }
        SwitchMechanicHandler.notifyPartySwitchWindow(player);
        return true;
    }
}
