package com.anadooon.aincrad.item.crystals;

import com.anadooon.aincrad.core.data.PlayerSaoData;
import com.anadooon.aincrad.core.economy.ColManager;
import com.anadooon.aincrad.registry.ModDataAttachments;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SaoCrystalItem extends Item {
    public enum CrystalType {
        HEALING,
        ANTIDOTE,
        TELEPORT
    }

    private final CrystalType crystalType;

    public SaoCrystalItem(CrystalType crystalType, Properties properties) {
        super(properties);
        this.crystalType = crystalType;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide() || !(player instanceof ServerPlayer serverPlayer)) {
            return InteractionResult.SUCCESS;
        }

        boolean consumed = switch (crystalType) {
            case HEALING -> {
                if (serverPlayer.getHealth() >= serverPlayer.getMaxHealth()) {
                    yield false;
                }
                serverPlayer.heal(Math.max(8.0f, serverPlayer.getMaxHealth() * 0.4f));
                serverPlayer.sendOverlayMessage(Component.translatable("message.aincrad.crystal_healed"));
                yield true;
            }
            case ANTIDOTE -> {
                boolean hadNegative = serverPlayer.removeEffect(MobEffects.POISON)
                        || serverPlayer.removeEffect(MobEffects.WITHER)
                        || serverPlayer.removeEffect(MobEffects.WEAKNESS)
                        || serverPlayer.removeEffect(MobEffects.SLOWNESS);
                if (hadNegative) {
                    serverPlayer.sendOverlayMessage(Component.translatable("message.aincrad.crystal_cured"));
                }
                yield hadNegative;
            }
            case TELEPORT -> {
                ServerLevel overworld = serverPlayer.level().getServer().overworld();
                BlockPos spawn = overworld.getRespawnData().pos();
                serverPlayer.teleportTo(overworld, spawn.getX() + 0.5, spawn.getY() + 1.0, spawn.getZ() + 0.5,
                        java.util.Set.of(), serverPlayer.getYRot(), serverPlayer.getXRot(), false);
                PlayerSaoData data = serverPlayer.getData(ModDataAttachments.PLAYER_SAO_DATA);
                data.setCurrentFloor(1);
                ColManager.syncToClient(serverPlayer);
                serverPlayer.sendOverlayMessage(Component.translatable("message.aincrad.crystal_teleported"));
                yield true;
            }
        };

        if (consumed) {
            if (!serverPlayer.getAbilities().instabuild) {
                stack.shrink(1);
            }
            serverPlayer.getCooldowns().addCooldown(stack, 40);
            return InteractionResult.CONSUME;
        }
        return InteractionResult.PASS;
    }
}
