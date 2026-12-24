package com.anadooon.aincrad.entity.bosses;

import com.anadooon.aincrad.registry.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class IllfangTheKoboldLord extends BaseFloorBoss {
    public IllfangTheKoboldLord(EntityType<? extends Monster> type, Level level) {
        super(type, level, "illfang_kobold_lord", 3, 2);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 240.0)
                .add(Attributes.MOVEMENT_SPEED, 0.30)
                .add(Attributes.ATTACK_DAMAGE, 9.0)
                .add(Attributes.ARMOR, 6.0);
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (this.level() instanceof ServerLevel serverLevel) {
            this.spawnAtLocation(serverLevel, new ItemStack(ModItems.COAT_OF_MIDNIGHT.get()));
            this.spawnAtLocation(serverLevel, new ItemStack(ModItems.COL_COIN.get(), 10));
        }
    }
}
