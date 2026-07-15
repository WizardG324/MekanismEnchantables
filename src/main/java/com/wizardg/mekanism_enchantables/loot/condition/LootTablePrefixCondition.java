package com.wizardg.mekanism_enchantables.loot.condition;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.wizardg.mekanism_enchantables.loot.MEMLootConditions;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import org.jetbrains.annotations.NotNull;

public record LootTablePrefixCondition(String location) implements LootItemCondition {

    public static final MapCodec<LootTablePrefixCondition> CODEC =
            RecordCodecBuilder.mapCodec(inst -> inst.group(
                    Codec.STRING.fieldOf("loot_table_prefix").forGetter(LootTablePrefixCondition::location)
            ).apply(inst, LootTablePrefixCondition::new));

    @Override
    public @NotNull LootItemConditionType getType() {
        return MEMLootConditions.LOOT_TABLE_PREFIX.get();
    }

    @Override
    public boolean test(LootContext lootContext) {
        return lootContext.getQueriedLootTableId().toString().startsWith(location);
    }
}
