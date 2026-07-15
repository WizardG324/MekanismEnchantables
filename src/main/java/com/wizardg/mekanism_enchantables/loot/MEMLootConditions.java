package com.wizardg.mekanism_enchantables.loot;

import com.wizardg.mekanism_enchantables.MekanismEnchantables;
import com.wizardg.mekanism_enchantables.loot.condition.LootTablePrefixCondition;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class MEMLootConditions {

    public static final DeferredRegister<LootItemConditionType> CONDITION_TYPES =
            DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, MekanismEnchantables.MODID);

    public static final Supplier<LootItemConditionType> LOOT_TABLE_PREFIX = CONDITION_TYPES.register(
            "loot_table_prefix",
            () -> new LootItemConditionType(LootTablePrefixCondition.CODEC)
    );
}
