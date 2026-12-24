package com.anadooon.aincrad;

import com.anadooon.aincrad.client.AincradClientInit;
import com.anadooon.aincrad.combat.StatusEffectRegistry;
import com.anadooon.aincrad.combat.SwordSkillHandler;
import com.anadooon.aincrad.command.AincradCommands;
import com.anadooon.aincrad.config.AincradClientConfig;
import com.anadooon.aincrad.config.AincradServerConfig;
import com.anadooon.aincrad.core.death.DeathHandler;
import com.anadooon.aincrad.network.AincradNetwork;
import com.anadooon.aincrad.registry.ModBlocks;
import com.anadooon.aincrad.registry.ModCreativeTabs;
import com.anadooon.aincrad.registry.ModDataAttachments;
import com.anadooon.aincrad.registry.ModDataComponents;
import com.anadooon.aincrad.registry.ModEntities;
import com.anadooon.aincrad.registry.ModItems;
import com.anadooon.aincrad.registry.ModParticles;
import com.anadooon.aincrad.world.SafeZoneHandler;
import com.mojang.logging.LogUtils;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(AincradMod.MOD_ID)
public class AincradMod {
    public static final String MOD_ID = "aincrad";
    public static final Logger LOGGER = LogUtils.getLogger();

    public AincradMod(IEventBus modEventBus, ModContainer modContainer) {
        ModDataAttachments.ATTACHMENT_TYPES.register(modEventBus);
        ModDataComponents.DATA_COMPONENTS.register(modEventBus);
        StatusEffectRegistry.MOB_EFFECTS.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModParticles.PARTICLE_TYPES.register(modEventBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);

        modEventBus.addListener(AincradNetwork::register);
        modEventBus.addListener(ModEntities::registerAttributes);

        NeoForge.EVENT_BUS.addListener(DeathHandler::onLivingDeath);
        NeoForge.EVENT_BUS.addListener(DeathHandler::onPlayerLogin);
        NeoForge.EVENT_BUS.addListener(DeathHandler::onPlayerRespawn);
        NeoForge.EVENT_BUS.addListener(SwordSkillHandler::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(SafeZoneHandler::onLivingDamage);
        NeoForge.EVENT_BUS.addListener(SafeZoneHandler::onBlockBreak);
        NeoForge.EVENT_BUS.addListener(SafeZoneHandler::onBlockPlace);
        NeoForge.EVENT_BUS.addListener(AincradCommands::register);

        modContainer.registerConfig(ModConfig.Type.SYNCED, AincradServerConfig.SPEC);
        modContainer.registerConfig(ModConfig.Type.CLIENT, AincradClientConfig.SPEC);

        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            AincradClientInit.init(modEventBus);
        }

        LOGGER.info("Aincrad Mod initialized.");
    }
}
