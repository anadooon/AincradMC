package com.anadooon.aincrad.block;

import com.anadooon.aincrad.core.data.PlayerSaoData;
import com.anadooon.aincrad.registry.ModDataAttachments;
import com.anadooon.aincrad.world.FloorManager;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class TeleportGateBlock extends Block {
    public TeleportGateBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
            PlayerSaoData data = serverPlayer.getData(ModDataAttachments.PLAYER_SAO_DATA);
            int nextFloor = data.getCurrentFloor() == 1 ? 2 : 1;
            FloorManager.teleportToFloor(serverPlayer, nextFloor);
        }
        return InteractionResult.SUCCESS;
    }
}
