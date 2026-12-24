package com.anadooon.aincrad.registry;

import com.anadooon.aincrad.AincradMod;
import com.anadooon.aincrad.item.SaoArmorItem;
import com.anadooon.aincrad.item.SaoWeaponItem;
import com.anadooon.aincrad.item.crystals.SaoCrystalItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AincradMod.MOD_ID);

    public static final DeferredItem<Item> COL_COIN = ITEMS.registerSimpleItem("col_coin");

    public static final DeferredItem<SaoCrystalItem> HEALING_CRYSTAL = ITEMS.registerItem(
            "healing_crystal",
            props -> new SaoCrystalItem(SaoCrystalItem.CrystalType.HEALING, props.stacksTo(16))
    );

    public static final DeferredItem<SaoCrystalItem> ANTIDOTE_CRYSTAL = ITEMS.registerItem(
            "antidote_crystal",
            props -> new SaoCrystalItem(SaoCrystalItem.CrystalType.ANTIDOTE, props.stacksTo(16))
    );

    public static final DeferredItem<SaoCrystalItem> TELEPORT_CRYSTAL = ITEMS.registerItem(
            "teleport_crystal",
            props -> new SaoCrystalItem(SaoCrystalItem.CrystalType.TELEPORT, props.stacksTo(16))
    );

    public static final DeferredItem<SaoWeaponItem> ANNEAL_BLADE = ITEMS.registerItem(
            "anneal_blade",
            props -> new SaoWeaponItem(SaoWeaponItem.WeaponFamily.ONE_HANDED, SaoWeaponItem.Rarity.COMMON, 1, 8.0, 1.6, "slant", props)
    );

    public static final DeferredItem<SaoWeaponItem> IRON_RAPIER = ITEMS.registerItem(
            "iron_rapier",
            props -> new SaoWeaponItem(SaoWeaponItem.WeaponFamily.RAPIER, SaoWeaponItem.Rarity.COMMON, 1, 7.0, 2.2, "linear", props)
    );

    public static final DeferredItem<SaoWeaponItem> KOBOLD_DAGGER = ITEMS.registerItem(
            "kobold_dagger",
            props -> new SaoWeaponItem(SaoWeaponItem.WeaponFamily.DAGGER, SaoWeaponItem.Rarity.RARE, 3, 6.5, 2.6, "rage_spike", props)
    );

    public static final DeferredItem<SaoWeaponItem> ELUCIDATOR = ITEMS.registerItem(
            "elucidator",
            props -> new SaoWeaponItem(SaoWeaponItem.WeaponFamily.ICONIC, SaoWeaponItem.Rarity.LEGENDARY, 30, 22.0, 1.9, "starburst_stream", props)
    );

    public static final DeferredItem<SaoArmorItem> COAT_OF_MIDNIGHT = ITEMS.registerItem(
            "coat_of_midnight",
            props -> new SaoArmorItem(8.0, 5, props)
    );

    // BlockItems
    public static final DeferredItem<BlockItem> CITY_STONE_ITEM = ITEMS.registerSimpleBlockItem("city_stone", ModBlocks.CITY_STONE);
    public static final DeferredItem<BlockItem> DUNGEON_WALL_ITEM = ITEMS.registerSimpleBlockItem("dungeon_wall", ModBlocks.DUNGEON_WALL);
    public static final DeferredItem<BlockItem> BOSS_DOOR_ITEM = ITEMS.registerSimpleBlockItem("boss_door", ModBlocks.BOSS_DOOR);
    public static final DeferredItem<BlockItem> TELEPORT_GATE_ITEM = ITEMS.registerSimpleBlockItem("teleport_gate", ModBlocks.TELEPORT_GATE);
    public static final DeferredItem<BlockItem> FORGE_ANVIL_ITEM = ITEMS.registerSimpleBlockItem("forge_anvil", ModBlocks.FORGE_ANVIL);
    public static final DeferredItem<BlockItem> WILD_WHEAT_ITEM = ITEMS.registerSimpleBlockItem("wild_wheat", ModBlocks.WILD_WHEAT);
    public static final DeferredItem<BlockItem> AZURE_BLOSSOM_ITEM = ITEMS.registerSimpleBlockItem("azure_blossom", ModBlocks.AZURE_BLOSSOM);
    public static final DeferredItem<BlockItem> WHITE_STARFLOWER_ITEM = ITEMS.registerSimpleBlockItem("white_starflower", ModBlocks.WHITE_STARFLOWER);
    public static final DeferredItem<BlockItem> BERRY_BUSH_ITEM = ITEMS.registerSimpleBlockItem("berry_bush", ModBlocks.BERRY_BUSH);

    private ModItems() {
    }
}
