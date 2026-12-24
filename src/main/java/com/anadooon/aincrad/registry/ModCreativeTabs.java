package com.anadooon.aincrad.registry;

import com.anadooon.aincrad.AincradMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AincradMod.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> AINCRAD_TAB =
            CREATIVE_MODE_TABS.register("aincrad_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.aincrad"))
                    .icon(() -> new ItemStack(ModItems.COL_COIN.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.COL_COIN.get());
                        output.accept(ModItems.HEALING_CRYSTAL.get());
                        output.accept(ModItems.ANTIDOTE_CRYSTAL.get());
                        output.accept(ModItems.TELEPORT_CRYSTAL.get());
                        output.accept(ModItems.ANNEAL_BLADE.get());
                        output.accept(ModItems.IRON_RAPIER.get());
                        output.accept(ModItems.KOBOLD_DAGGER.get());
                        output.accept(ModItems.ELUCIDATOR.get());
                        output.accept(ModItems.COAT_OF_MIDNIGHT.get());
                        output.accept(ModItems.CITY_STONE_ITEM.get());
                        output.accept(ModItems.DUNGEON_WALL_ITEM.get());
                        output.accept(ModItems.BOSS_DOOR_ITEM.get());
                        output.accept(ModItems.TELEPORT_GATE_ITEM.get());
                        output.accept(ModItems.FORGE_ANVIL_ITEM.get());
                        output.accept(ModItems.WILD_WHEAT_ITEM.get());
                        output.accept(ModItems.AZURE_BLOSSOM_ITEM.get());
                        output.accept(ModItems.WHITE_STARFLOWER_ITEM.get());
                        output.accept(ModItems.BERRY_BUSH_ITEM.get());
                    })
                    .build()
            );

    private ModCreativeTabs() {
    }
}
