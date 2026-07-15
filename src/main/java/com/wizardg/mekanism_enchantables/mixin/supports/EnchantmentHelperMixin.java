package com.wizardg.mekanism_enchantables.mixin.supports;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.wizardg.mekanism_enchantables.util.EnchantmentTagUtil;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import mekanism.common.entity.EntityRobit;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.ItemStack;
import mekanism.common.registries.MekanismItems;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;

@Mixin(EnchantmentHelper.class)
public class EnchantmentHelperMixin {

    @ModifyReturnValue(method = "getEnchantmentLevel(Lnet/minecraft/core/Holder;Lnet/minecraft/world/entity/LivingEntity;)I", at = @At("RETURN"))
    private static int modifyEnchantmentLevel(int original, @Local(argsOnly = true) Holder<Enchantment> enchantment, @Local(argsOnly = true) LivingEntity livingEntity) {
        int enchantmentLevel = EnchantmentTagUtil.getEnchantmentLevel(livingEntity, enchantment);
        return Math.max(original, enchantmentLevel);
    }

    @Inject(method = "runIterationOnEquipment(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/enchantment/EnchantmentHelper$EnchantmentInSlotVisitor;)V", at = @At("TAIL"))
    private static void mem$runIterationOnEquipment(LivingEntity entity, EnchantmentHelper.EnchantmentInSlotVisitor visitor, CallbackInfo ci) {
        if (entity instanceof EntityRobit) {
            ItemEnchantments enchantments = EnchantmentTagUtil.get(entity);
            if (enchantments != null && !enchantments.isEmpty()) {
                ItemStack stack = new ItemStack(MekanismItems.ROBIT.asItem());
                for (Entry<Holder<Enchantment>> entry : enchantments.entrySet()) {
                    stack.enchant(entry.getKey(), entry.getIntValue());
                }
                for (EquipmentSlot equipmentslot : EquipmentSlot.values()) {
                    EnchantedItemInUse enchantediteminuse = new EnchantedItemInUse(stack, equipmentslot, entity);
                    for (Entry<Holder<Enchantment>> entry : enchantments.entrySet()) {
                        Holder<Enchantment> holder = entry.getKey();
                        if (holder.value().matchingSlot(equipmentslot)) {
                            visitor.accept(holder, entry.getIntValue(), enchantediteminuse);
                        }
                    }
                }
            }
        }
    }
}
