package com.anadooon.aincrad.registry;

import com.anadooon.aincrad.AincradMod;
import com.anadooon.aincrad.item.SaoArmorItem;
import com.anadooon.aincrad.item.SaoWeaponItem;
import com.anadooon.aincrad.item.crystals.SaoCrystalItem;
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

    private ModItems() {
    }
}
