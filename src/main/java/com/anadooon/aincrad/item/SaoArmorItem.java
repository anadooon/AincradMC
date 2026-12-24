package com.anadooon.aincrad.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.Locale;
import java.util.function.Consumer;

public class SaoArmorItem extends Item {
    private final double defenseBonus;
    private final int requiredLevel;

    public SaoArmorItem(double defenseBonus, int requiredLevel, Properties properties) {
        super(properties.stacksTo(1));
        this.defenseBonus = defenseBonus;
        this.requiredLevel = requiredLevel;
    }

    public double getDefenseBonus() {
        return defenseBonus;
    }

    public int getRequiredLevel() {
        return requiredLevel;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltip, TooltipFlag flag) {
        tooltip.accept(Component.translatable("tooltip.aincrad.armor.def", String.format(Locale.ROOT, "%.1f", defenseBonus)).withStyle(ChatFormatting.BLUE));
        tooltip.accept(Component.translatable("tooltip.aincrad.weapon.req_level", requiredLevel).withStyle(ChatFormatting.YELLOW));
    }
}
