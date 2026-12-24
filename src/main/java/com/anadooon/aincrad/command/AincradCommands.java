package com.anadooon.aincrad.command;

import com.anadooon.aincrad.core.data.AincradWorldData;
import com.anadooon.aincrad.core.data.PlayerSaoData;
import com.anadooon.aincrad.core.economy.ColManager;
import com.anadooon.aincrad.entity.bosses.IllfangTheKoboldLord;
import com.anadooon.aincrad.registry.ModDataAttachments;
import com.anadooon.aincrad.registry.ModEntities;
import com.anadooon.aincrad.world.FloorManager;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

public final class AincradCommands {
    private AincradCommands() {
    }

    public static void register(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal("aincrad")
                .then(Commands.literal("floor")
                        .then(Commands.argument("number", IntegerArgumentType.integer(1, 10))
                                .executes(ctx -> {
                                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                                    int floor = IntegerArgumentType.getInteger(ctx, "number");
                                    AincradWorldData.get(player.level().getServer()).unlockFloor(floor);
                                    FloorManager.teleportToFloor(player, floor);
                                    return 1;
                                })))
                .then(Commands.literal("boss")
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            IllfangTheKoboldLord boss = new IllfangTheKoboldLord(ModEntities.ILLFANG_KOBOLD_LORD.get(), player.level());
                            boss.setPos(player.getX() + 4.0, player.getY(), player.getZ() + 4.0);
                            player.level().addFreshEntity(boss);
                            ctx.getSource().sendSuccess(() -> Component.translatable("command.aincrad.boss_spawned"), false);
                            return 1;
                        }))
                .then(Commands.literal("col")
                        .then(Commands.argument("amount", IntegerArgumentType.integer(1))
                                .executes(ctx -> {
                                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                                    int amount = IntegerArgumentType.getInteger(ctx, "amount");
                                    ColManager.addCol(player, amount);
                                    ctx.getSource().sendSuccess(() -> Component.translatable("command.aincrad.col_added", amount), false);
                                    return 1;
                                })))
                .then(Commands.literal("xp")
                        .then(Commands.argument("amount", IntegerArgumentType.integer(1))
                                .executes(ctx -> {
                                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                                    int amount = IntegerArgumentType.getInteger(ctx, "amount");
                                    PlayerSaoData data = player.getData(ModDataAttachments.PLAYER_SAO_DATA);
                                    data.addXp(amount);
                                    ColManager.syncToClient(player);
                                    ctx.getSource().sendSuccess(() -> Component.translatable("command.aincrad.xp_added", amount), false);
                                    return 1;
                                })))
        );
    }
}
