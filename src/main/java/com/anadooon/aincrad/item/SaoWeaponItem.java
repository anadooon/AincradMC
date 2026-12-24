package com.anadooon.aincrad.item;

import com.anadooon.aincrad.registry.ModDataComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.Locale;
import java.util.function.Consumer;

public class SaoWeaponItem extends Item {
    public enum WeaponFamily {
        ONE_HANDED("weapon.aincrad.family.1h"),
        TWO_HANDED("weapon.aincrad.family.2h"),
        RAPIER("weapon.aincrad.family.rapier"),
        DAGGER("weapon.aincrad.family.dagger"),
        ICONIC("weapon.aincrad.family.iconic");

        private final String langKey;

        WeaponFamily(String langKey) {
            this.langKey = langKey;
        }

        public Component label() {
            return Component.translatable(langKey);
        }
    }

    public enum Rarity {
        COMMON("rarity.aincrad.common", ChatFormatting.GRAY),
        RARE("rarity.aincrad.rare", ChatFormatting.AQUA),
        EPIC("rarity.aincrad.epic", ChatFormatting.DARK_PURPLE),
        LEGENDARY("rarity.aincrad.legendary", ChatFormatting.GOLD);

        private final String langKey;
        private final ChatFormatting color;

        Rarity(String langKey, ChatFormatting color) {
            this.langKey = langKey;
            this.color = color;
        }

        public Component label() {
            return Component.translatable(langKey).withStyle(color);
        }
    }

    private final WeaponFamily family;
    private final Rarity rarity;
    private final int requiredLevel;
    private final double baseAtk;
    private final double attackSpeed;
    private final String compatibleSkill;

    public SaoWeaponItem(WeaponFamily family, Rarity rarity, int requiredLevel,
                         double baseAtk, double attackSpeed, String compatibleSkill,
                         Properties properties) {
        super(properties.stacksTo(1));
        this.family = family;
        this.rarity = rarity;
        this.requiredLevel = requiredLevel;
        this.baseAtk = baseAtk;
        this.attackSpeed = attackSpeed;
        this.compatibleSkill = compatibleSkill;
    }

    public WeaponFamily getFamily() {
        return family;
    }

    public Rarity getRarity() {
        return rarity;
    }

    public int getRequiredLevel() {
        return requiredLevel;
    }

    public double getBaseAtk() {
        return baseAtk;
    }

    public double getAttackSpeed() {
        return attackSpeed;
    }

    public String getCompatibleSkill() {
        return compatibleSkill;
    }

    public static int getUpgradeLevel(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.UPGRADE_LEVEL.get(), 0);
    }

    public static void setUpgradeLevel(ItemStack stack, int level) {
        stack.set(ModDataComponents.UPGRADE_LEVEL.get(), Math.clamp(level, 0, 10));
    }

    public double getEffectiveAtk(ItemStack stack) {
        return baseAtk * (1.0 + 0.08 * getUpgradeLevel(stack));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltip, TooltipFlag flag) {
        int upgrade = getUpgradeLevel(stack);
        tooltip.accept(Component.translatable("tooltip.aincrad.weapon.family", family.label()).withStyle(ChatFormatting.GRAY));
        tooltip.accept(Component.translatable("tooltip.aincrad.weapon.rarity", rarity.label()));
        tooltip.accept(Component.translatable("tooltip.aincrad.weapon.req_level", requiredLevel).withStyle(ChatFormatting.YELLOW));
        tooltip.accept(Component.translatable("tooltip.aincrad.weapon.atk", String.format(Locale.ROOT, "%.1f", getEffectiveAtk(stack))).withStyle(ChatFormatting.RED));
        tooltip.accept(Component.translatable("tooltip.aincrad.weapon.speed", String.format(Locale.ROOT, "%.1f", attackSpeed)).withStyle(ChatFormatting.AQUA));
        if (upgrade > 0) {
            tooltip.accept(Component.translatable("tooltip.aincrad.weapon.upgrade", upgrade).withStyle(ChatFormatting.GOLD));
        }
        tooltip.accept(Component.translatable("tooltip.aincrad.weapon.skill", Component.translatable("skill.aincrad." + compatibleSkill)).withStyle(ChatFormatting.BLUE));
    }
}
