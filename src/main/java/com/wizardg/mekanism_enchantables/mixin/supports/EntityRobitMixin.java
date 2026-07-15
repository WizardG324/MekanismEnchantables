package com.wizardg.mekanism_enchantables.mixin.supports;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.wizardg.mekanism_enchantables.util.EnchantmentTagUtil;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import mekanism.common.entity.EntityRobit;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.neoforge.attachment.IAttachmentHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = EntityRobit.class, remap = false)
public abstract class EntityRobitMixin {
    @ModifyReturnValue(method = "getItemVariant", at = @At("RETURN"))
    public ItemStack mem$restoreEnchantments(ItemStack stack) {

        for (Object2IntMap.Entry<Holder<Enchantment>> entry : EnchantmentTagUtil.get((IAttachmentHolder) this).entrySet()) {
            stack.enchant(entry.getKey(), entry.getIntValue());
        }
        return stack;
    }
}
