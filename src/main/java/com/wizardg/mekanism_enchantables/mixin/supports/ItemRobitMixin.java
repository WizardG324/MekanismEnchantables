package com.wizardg.mekanism_enchantables.mixin.supports;

import com.llamalad7.mixinextras.sugar.Local;
import com.wizardg.mekanism_enchantables.attachment.MEMAttachments;
import mekanism.common.entity.EntityRobit;
import mekanism.common.item.ItemRobit;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.context.UseOnContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ItemRobit.class, remap = false)
public class ItemRobitMixin {
    @Inject(method = "useOn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addFreshEntity(Lnet/minecraft/world/entity/Entity;)Z"), remap = true)
    public void mem$attachEnchantments(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir, @Local EntityRobit robit) {
        ItemEnchantments enchantments = context.getItemInHand().getEnchantments();
        if (!enchantments.isEmpty()) {
            robit.setData(MEMAttachments.ENCHANTMENTS.get(), enchantments);
        }
    }
}
