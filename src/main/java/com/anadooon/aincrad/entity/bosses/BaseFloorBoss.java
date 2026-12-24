package com.anadooon.aincrad.entity.bosses;

import com.anadooon.aincrad.world.BossRoomTrigger;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public abstract class BaseFloorBoss extends Monster {
    private final String bossId;
    private final int totalBars;
    private final int unlocksFloor;

    protected BaseFloorBoss(EntityType<? extends Monster> type, Level level,
                            String bossId, int totalBars, int unlocksFloor) {
        super(type, level);
        this.bossId = bossId;
        this.totalBars = Math.max(1, totalBars);
        this.unlocksFloor = unlocksFloor;
        this.xpReward = 250;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.15, false));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 12.0f));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public int getTotalBars() {
        return totalBars;
    }

    public int getRemainingBars() {
        float ratio = Math.clamp(this.getHealth() / Math.max(1.0f, this.getMaxHealth()), 0.0f, 1.0f);
        return Math.max(1, (int) Math.ceil(ratio * totalBars));
    }

    public float getCurrentBarRatio() {
        float totalRatio = Math.clamp(this.getHealth() / Math.max(1.0f, this.getMaxHealth()), 0.0f, 1.0f);
        float perBar = 1.0f / totalBars;
        float rem = totalRatio % perBar;
        return rem == 0.0f && totalRatio > 0.0f ? 1.0f : rem / perBar;
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (this.level() instanceof ServerLevel serverLevel) {
            BossRoomTrigger.onBossDefeated(serverLevel, bossId, unlocksFloor);
        }
    }
}
