package com.wizardg.mekanism_enchantables.enchant;

import net.minecraft.core.Holder;
import net.minecraft.world.item.enchantment.Enchantment;

public interface IEnchantmentSupporter {
    boolean supportEnchantment(Holder<Enchantment> enchantment);
}
