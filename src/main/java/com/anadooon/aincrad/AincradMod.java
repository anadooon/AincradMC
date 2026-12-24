package com.anadooon.aincrad;

import com.anadooon.aincrad.config.AincradClientConfig;
import com.anadooon.aincrad.config.AincradServerConfig;
import com.anadooon.aincrad.network.AincradNetwork;
import com.anadooon.aincrad.registry.ModDataAttachments;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(AincradMod.MOD_ID)
public class AincradMod {
    public static final String MOD_ID = "aincrad";
    public static final Logger LOGGER = LogUtils.getLogger();

    public AincradMod(IEventBus modEventBus, ModContainer modContainer) {
        ModDataAttachments.ATTACHMENT_TYPES.register(modEventBus);
        modEventBus.addListener(AincradNetwork::register);

        modContainer.registerConfig(ModConfig.Type.SYNCED, AincradServerConfig.SPEC);
        modContainer.registerConfig(ModConfig.Type.CLIENT, AincradClientConfig.SPEC);

        LOGGER.info("Aincrad Mod initialized.");
    }
}
