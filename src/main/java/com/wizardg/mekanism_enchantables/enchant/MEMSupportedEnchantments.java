package com.wizardg.mekanism_enchantables.enchant;

import mekanism.common.registries.MekanismBlocks;
import mekanism.common.registries.MekanismItems;
import net.minecraft.core.Holder;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;

public class MEMSupportedEnchantments {
    public static final EnchantmentSupporters<Item> ITEM_ENCHANTMENTS = new EnchantmentSupporters<>();
    public static final EnchantmentSupporters<Block> BLOCK_ENCHANTMENTS = new EnchantmentSupporters<>();

    static {
        initItems();
        initBlocks();
    }

    public static void initBlocks() {
        MekanismBlocks.BLOCKS.getPrimaryEntries().forEach(holder ->
                BLOCK_ENCHANTMENTS.registerSupports(holder.get(), Enchantments.BLAST_PROTECTION));

        BLOCK_ENCHANTMENTS.registerSupportsLike(MekanismBlocks.DIGITAL_MINER.get(), Items.DIAMOND_PICKAXE);
    }

    public static void initItems() {
        MekanismItems.ITEMS.getEntries().forEach(holder ->
                ITEM_ENCHANTMENTS.registerSupports(holder.get(), Enchantments.VANISHING_CURSE));

        // The Robit acts like a suit of armor: cover every slot so slot-specific enchants all apply.
        Item robit = MekanismItems.ROBIT.asItem();
        ITEM_ENCHANTMENTS.registerSupportsLike(robit, Items.DIAMOND_HELMET);
        ITEM_ENCHANTMENTS.registerSupportsLike(robit, Items.DIAMOND_CHESTPLATE);
        ITEM_ENCHANTMENTS.registerSupportsLike(robit, Items.DIAMOND_LEGGINGS);
        ITEM_ENCHANTMENTS.registerSupportsLike(robit, Items.DIAMOND_BOOTS);
    }

    public static boolean hasAnySupport(Item item) {
        if (ITEM_ENCHANTMENTS.hasSupports(item)) {
            return true;
        }
        return item instanceof BlockItem blockItem && BLOCK_ENCHANTMENTS.hasSupports(blockItem.getBlock());
    }

    public static boolean isSupported(Item item, Holder<Enchantment> enchantment) {
        // Durability-based enchants do nothing on machines.
        if (enchantment.is(Enchantments.UNBREAKING) || enchantment.is(Enchantments.MENDING)) {
            return false;
        }
        if (ITEM_ENCHANTMENTS.isEnchantmentSupported(item, enchantment)) {
            return true;
        }
        return item instanceof BlockItem blockItem
                && BLOCK_ENCHANTMENTS.isEnchantmentSupported(blockItem.getBlock(), enchantment);
    }
}
