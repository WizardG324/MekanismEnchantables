package com.wizardg.mekanism_enchantables.mixin.enchantments;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.wizardg.mekanism_enchantables.enchant.MEMSupportedEnchantments;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.neoforge.common.extensions.IItemExtension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = IItemExtension.class, remap = false)
public interface IItemExtensionMixin {

    @ModifyReturnValue(method = "supportsEnchantment", at = @At("RETURN"))
    default boolean mem$supportsEnchantment(boolean original, @Local(argsOnly = true) ItemStack stack, @Local(argsOnly = true) Holder<Enchantment> enchantment) {
        return original || MEMSupportedEnchantments.isSupported(stack.getItem(), enchantment);
    }

    @ModifyReturnValue(method = "isPrimaryItemFor", at = @At("RETURN"))
    default boolean mem$isPrimaryItemFor(boolean original, @Local(argsOnly = true) ItemStack stack, @Local(argsOnly = true) Holder<Enchantment> enchantment) {
        return original || MEMSupportedEnchantments.isSupported(stack.getItem(), enchantment);
    }

    @ModifyReturnValue(method = "getEnchantmentValue(Lnet/minecraft/world/item/ItemStack;)I", at = @At("RETURN"))
    default int mem$getEnchantmentValue(int original, @Local(argsOnly = true) ItemStack stack) {
        return original > 0 ? original : (MEMSupportedEnchantments.hasAnySupport(stack.getItem()) ? 1 : 0);
    }
}
