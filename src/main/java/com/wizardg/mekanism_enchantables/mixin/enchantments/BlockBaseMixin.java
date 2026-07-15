package com.wizardg.mekanism_enchantables.mixin.enchantments;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.wizardg.mekanism_enchantables.util.EnchantmentTagUtil;
import mekanism.common.block.prefab.BlockBase;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = BlockBase.class, remap = false)
public class BlockBaseMixin {
    @ModifyReturnValue(method = "getExplosionResistance", at = @At("RETURN"), remap = true)
    public float mem$blastResistance(float original, @Local(argsOnly = true) BlockGetter level, @Local(argsOnly = true) BlockPos pos) {
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity == null) {
            return original;
        }
        int enchantmentLevel = EnchantmentTagUtil.getEnchantmentLevel(blockEntity, Enchantments.BLAST_PROTECTION);
        return enchantmentLevel > 0 ? original + enchantmentLevel * 2.0f : original;
    }
}
