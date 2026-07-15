package com.wizardg.mekanism_enchantables.mixin.enchantments;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.wizardg.mekanism_enchantables.enchant.MEMSupportedEnchantments;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Item.class)
public abstract class ItemMixin {
    @ModifyReturnValue(method = "isEnchantable", at = @At("RETURN"))
    public boolean mem$isEnchantable(boolean original, @Local(argsOnly = true) ItemStack stack) {
        return original || MEMSupportedEnchantments.hasAnySupport(stack.getItem());
    }
}
