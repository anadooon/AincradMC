package com.anadooon.aincrad.block;

import com.anadooon.aincrad.core.economy.ForgeUpgradeService;
import com.anadooon.aincrad.item.SaoWeaponItem;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class ForgeAnvilBlock extends Block {
    public ForgeAnvilBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                          Player player, InteractionHand hand, BlockHitResult hit) {
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer && stack.getItem() instanceof SaoWeaponItem) {
            if (ForgeUpgradeService.tryUpgrade(serverPlayer, stack)) {
                int newLv = SaoWeaponItem.getUpgradeLevel(stack);
                serverPlayer.sendOverlayMessage(Component.translatable("message.aincrad.forge_success", newLv));
            } else {
                serverPlayer.sendOverlayMessage(Component.translatable("message.aincrad.forge_fail"));
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}
