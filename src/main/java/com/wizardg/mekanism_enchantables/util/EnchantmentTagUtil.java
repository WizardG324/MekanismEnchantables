package com.wizardg.mekanism_enchantables.util;

import com.wizardg.mekanism_enchantables.attachment.MEMAttachments;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.neoforged.neoforge.attachment.IAttachmentHolder;

public class EnchantmentTagUtil {
    public static ItemEnchantments get(IAttachmentHolder holder) {
        return holder.getData(MEMAttachments.ENCHANTMENTS.get());
    }

    public static boolean isEnchanted(IAttachmentHolder holder) {
        return !get(holder).isEmpty();
    }

    public static boolean hasEnchantment(IAttachmentHolder holder, ResourceKey<Enchantment> enchantment) {
        return getEnchantmentLevel(holder, enchantment) != 0;
    }

    public static int getEnchantmentLevel(IAttachmentHolder holder, Holder<Enchantment> enchantment) {
        return get(holder).getLevel(enchantment);
    }

    public static int getEnchantmentLevel(IAttachmentHolder holder, ResourceKey<Enchantment> enchantment) {
        for (Object2IntMap.Entry<Holder<Enchantment>> entry : get(holder).entrySet()) {
            if (entry.getKey().is(enchantment)) {
                return entry.getIntValue();
            }
        }
        return 0;
    }
}
