package com.wizardg.mekanism_enchantables.loot;

import com.mojang.serialization.MapCodec;
import com.wizardg.mekanism_enchantables.MekanismEnchantables;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class MEMLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> MODIFIER_SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.GLOBAL_LOOT_MODIFIER_SERIALIZERS, MekanismEnchantables.MODID);

    public static final Supplier<MapCodec<EnchantmentTagLoot>> ENCHANTMENT_LOOT_MODIFIER =
            MODIFIER_SERIALIZERS.register("enchantment_loot", () -> EnchantmentTagLoot.CODEC);
}
