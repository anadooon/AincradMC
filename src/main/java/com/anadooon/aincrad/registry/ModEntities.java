package com.anadooon.aincrad.registry;

import com.anadooon.aincrad.AincradMod;
import com.anadooon.aincrad.entity.bosses.IllfangTheKoboldLord;
import com.anadooon.aincrad.entity.mobs.FrenzyBoarEntity;
import com.anadooon.aincrad.entity.mobs.KoboldSentinelEntity;
import com.anadooon.aincrad.entity.npc.SaoNpcEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, AincradMod.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<FrenzyBoarEntity>> FRENZY_BOAR =
            ENTITY_TYPES.register("frenzy_boar", () -> EntityType.Builder.of(FrenzyBoarEntity::new, MobCategory.MONSTER)
                    .sized(0.9f, 0.9f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "frenzy_boar"))));

    public static final DeferredHolder<EntityType<?>, EntityType<KoboldSentinelEntity>> KOBOLD_SENTINEL =
            ENTITY_TYPES.register("kobold_sentinel", () -> EntityType.Builder.of(KoboldSentinelEntity::new, MobCategory.MONSTER)
                    .sized(0.7f, 1.9f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "kobold_sentinel"))));

    public static final DeferredHolder<EntityType<?>, EntityType<IllfangTheKoboldLord>> ILLFANG_KOBOLD_LORD =
            ENTITY_TYPES.register("illfang_kobold_lord", () -> EntityType.Builder.of(IllfangTheKoboldLord::new, MobCategory.MONSTER)
                    .sized(1.2f, 2.6f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "illfang_kobold_lord"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SaoNpcEntity>> MERCHANT_NPC =
            ENTITY_TYPES.register("merchant_npc", () -> EntityType.Builder.<SaoNpcEntity>of((t, l) -> new SaoNpcEntity(t, l, SaoNpcEntity.NpcRole.MERCHANT), MobCategory.CREATURE)
                    .sized(0.6f, 1.95f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "merchant_npc"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SaoNpcEntity>> BLACKSMITH_NPC =
            ENTITY_TYPES.register("blacksmith_npc", () -> EntityType.Builder.<SaoNpcEntity>of((t, l) -> new SaoNpcEntity(t, l, SaoNpcEntity.NpcRole.BLACKSMITH), MobCategory.CREATURE)
                    .sized(0.6f, 1.95f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(AincradMod.MOD_ID, "blacksmith_npc"))));

    private ModEntities() {
    }

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(FRENZY_BOAR.get(), FrenzyBoarEntity.createAttributes().build());
        event.put(KOBOLD_SENTINEL.get(), KoboldSentinelEntity.createAttributes().build());
        event.put(ILLFANG_KOBOLD_LORD.get(), IllfangTheKoboldLord.createAttributes().build());
        event.put(MERCHANT_NPC.get(), SaoNpcEntity.createAttributes().build());
        event.put(BLACKSMITH_NPC.get(), SaoNpcEntity.createAttributes().build());
    }
}
