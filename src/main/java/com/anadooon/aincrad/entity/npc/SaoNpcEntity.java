package com.anadooon.aincrad.entity.npc;

import com.anadooon.aincrad.core.economy.ForgeUpgradeService;
import com.anadooon.aincrad.item.SaoWeaponItem;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SaoNpcEntity extends PathfinderMob {
    public enum NpcRole {
        MERCHANT,
        BLACKSMITH,
        QUEST
    }

    private final NpcRole role;

    public SaoNpcEntity(EntityType<? extends PathfinderMob> type, Level level, NpcRole role) {
        super(type, level);
        this.role = role;
        this.setPersistenceRequired();
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 8.0f));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 40.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!this.level().isClientSide() && player instanceof ServerPlayer serverPlayer && hand == InteractionHand.MAIN_HAND) {
            switch (role) {
                case MERCHANT -> serverPlayer.sendOverlayMessage(Component.translatable("npc.aincrad.merchant_greet"));
                case BLACKSMITH -> {
                    ItemStack held = serverPlayer.getMainHandItem();
                    if (held.getItem() instanceof SaoWeaponItem) {
                        if (ForgeUpgradeService.tryUpgrade(serverPlayer, held)) {
                            serverPlayer.sendOverlayMessage(Component.translatable("message.aincrad.forge_success", SaoWeaponItem.getUpgradeLevel(held)));
                        } else {
                            serverPlayer.sendOverlayMessage(Component.translatable("message.aincrad.forge_fail"));
                        }
                    } else {
                        serverPlayer.sendOverlayMessage(Component.translatable("npc.aincrad.blacksmith_greet"));
                    }
                }
                case QUEST -> serverPlayer.sendOverlayMessage(Component.translatable("npc.aincrad.quest_greet"));
            }
        }
        return InteractionResult.SUCCESS;
    }
}
