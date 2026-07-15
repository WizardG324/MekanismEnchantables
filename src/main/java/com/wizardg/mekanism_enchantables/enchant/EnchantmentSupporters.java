package com.wizardg.mekanism_enchantables.enchant;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ListMultimap;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.Arrays;
import java.util.List;

public class EnchantmentSupporters<T> {

    private final ListMultimap<T, IEnchantmentSupporter> enchantmentSupporters = ArrayListMultimap.create();

    public void registerSupporter(T entry, IEnchantmentSupporter supporter) {
        this.enchantmentSupporters.put(entry, supporter);
    }

    @SafeVarargs
    public final void registerSupports(T entry, ResourceKey<Enchantment>... supportKeys) {
        List<ResourceKey<Enchantment>> supported = Arrays.asList(supportKeys);
        registerSupporter(entry, enchantment -> supported.stream().anyMatch(enchantment::is));
    }

    public void registerSupportsLike(T entry, Item representative) {
        Holder<Item> itemHolder = representative.builtInRegistryHolder();
        registerSupporter(entry, enchantment ->
                enchantment.value().definition().supportedItems().contains(itemHolder));
    }

    public boolean hasSupports(T entry) {
        return enchantmentSupporters.containsKey(entry);
    }

    public boolean isEnchantmentSupported(T entry, Holder<Enchantment> enchantment) {
        for (IEnchantmentSupporter resolver : enchantmentSupporters.get(entry)) {
            if (resolver.supportEnchantment(enchantment)) {
                return true;
            }
        }
        return false;
    }
}
