package com.anadooon.aincrad.client;

import com.anadooon.aincrad.AincradMod;
import com.anadooon.aincrad.client.hud.BossBarOverlay;
import com.anadooon.aincrad.client.hud.SaoHudOverlay;
import com.anadooon.aincrad.client.hud.SwitchAlertOverlay;
import com.anadooon.aincrad.client.particle.DeathShardsParticle;
import com.anadooon.aincrad.client.particle.SkillSlashParticle;
import com.anadooon.aincrad.client.render.SaoEntityRenderer;
import com.anadooon.aincrad.client.render.SwordSkillTrailRenderer;
import com.anadooon.aincrad.registry.ModEntities;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import com.anadooon.aincrad.client.screen.SaoMenuScreen;
import com.anadooon.aincrad.item.SaoWeaponItem;
import com.anadooon.aincrad.network.TriggerSwordSkillPacket;
import com.anadooon.aincrad.registry.ModParticles;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.common.NeoForge;

public final class AincradClientInit {
    private AincradClientInit() {
    }

    public static void init(IEventBus modEventBus) {
        modEventBus.addListener(ModKeybinds::register);
        modEventBus.addListener(AincradClientInit::registerGuiLayers);
        modEventBus.addListener(AincradClientInit::registerParticles);
        modEventBus.addListener(AincradClientInit::registerEntityRenderers);
        NeoForge.EVENT_BUS.addListener(AincradClientInit::onClientTick);
        NeoForge.EVENT_BUS.addListener(AincradClientInit::onRenderGuiLayerPre);
    }

    private static void onRenderGuiLayerPre(RenderGuiLayerEvent.Pre event) {
        if (SaoMenuScreen.isMenuOpen() && event.getName().equals(VanillaGuiLayers.CROSSHAIR)) {
            event.setCanceled(true);
        }
    }

    private static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(SaoHudOverlay.ID, SaoHudOverlay::render);
        event.registerAboveAll(BossBarOverlay.ID, BossBarOverlay::render);
        event.registerAboveAll(SwitchAlertOverlay.ID, SwitchAlertOverlay::render);
    }

    private static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticles.DEATH_SHARDS.get(), DeathShardsParticle.Provider::new);
        event.registerSpriteSet(ModParticles.SKILL_SLASH.get(), SkillSlashParticle.Provider::new);
    }

    private static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.FRENZY_BOAR.get(),
                ctx -> new SaoEntityRenderer(ctx, Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "textures/entity/frenzy_boar.png")));
        event.registerEntityRenderer(ModEntities.KOBOLD_SENTINEL.get(),
                ctx -> new SaoEntityRenderer(ctx, Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "textures/entity/kobold_sentinel.png")));
        event.registerEntityRenderer(ModEntities.ILLFANG_KOBOLD_LORD.get(),
                ctx -> new SaoEntityRenderer(ctx, Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "textures/entity/illfang_kobold_lord.png")));
        event.registerEntityRenderer(ModEntities.MERCHANT_NPC.get(),
                ctx -> new SaoEntityRenderer(ctx, Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "textures/entity/merchant_npc.png")));
        event.registerEntityRenderer(ModEntities.BLACKSMITH_NPC.get(),
                ctx -> new SaoEntityRenderer(ctx, Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "textures/entity/blacksmith_npc.png")));
    }

    private static void onClientTick(ClientTickEvent.Post event) {
        SwitchAlertOverlay.tick();
        SwordSkillTrailRenderer.tick();
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null && ModKeybinds.OPEN_MENU.consumeClick()) {
            mc.setScreenAndShow(new SaoMenuScreen());
        }
        if (mc.player != null && ModKeybinds.SWORD_SKILL.consumeClick()) {
            String skillId = mc.player.getMainHandItem().getItem() instanceof SaoWeaponItem w
                    ? w.getCompatibleSkill()
                    : "slant";
            SwordSkillTrailRenderer.triggerTrail(10);
            ClientPacketDistributor.sendToServer(new TriggerSwordSkillPacket(skillId));
        }
    }
}
