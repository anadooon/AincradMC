package com.anadooon.aincrad.core.death;

import com.anadooon.aincrad.config.AincradServerConfig;
import com.anadooon.aincrad.core.data.PlayerSaoData;
import com.anadooon.aincrad.core.economy.ColManager;
import com.anadooon.aincrad.registry.ModDataAttachments;
import com.anadooon.aincrad.registry.ModParticles;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.UserBanListEntry;
import net.minecraft.world.level.GameType;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.Date;

public final class DeathHandler {
    private DeathHandler() {
    }

    public static void onLivingDeath(LivingDeathEvent event) {
        if (!(event.getEntity().level() instanceof ServerLevel serverLevel)) {
            return;
        }
        serverLevel.sendParticles(
                ModParticles.DEATH_SHARDS.get(),
                event.getEntity().getX(),
                event.getEntity().getY() + event.getEntity().getBbHeight() * 0.5,
                event.getEntity().getZ(),
                24,
                0.4, 0.5, 0.4,
                0.12
        );

        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        AincradServerConfig.DeathMode mode = AincradServerConfig.DEATH_MODE.get();
        switch (mode) {
            case HARDCORE_BAN -> {
                player.level().getServer().getPlayerList().getBans().add(
                        new UserBanListEntry(player.nameAndId(), new Date(), "Aincrad", null,
                                Component.translatable("death.aincrad.ban_reason").getString())
                );
                player.connection.disconnect(Component.translatable("death.aincrad.ban_reason"));
            }
            case SPECTATOR -> player.setGameMode(GameType.SPECTATOR);
            case LOSS_COL -> {
                PlayerSaoData data = player.getData(ModDataAttachments.PLAYER_SAO_DATA);
                long loss = Math.round(data.getCol() * AincradServerConfig.COL_LOSS_PERCENT.get());
                data.spendCol(loss);
                ColManager.syncToClient(player);
            }
            case RESPAWN_CITY -> {
                PlayerSaoData data = player.getData(ModDataAttachments.PLAYER_SAO_DATA);
                data.setCurrentFloor(1);
                ColManager.syncToClient(player);
            }
        }
    }

    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            ColManager.syncToClient(player);
        }
    }

    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            ColManager.syncToClient(player);
        }
    }
}
