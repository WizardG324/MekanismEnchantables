package com.wizardg.mekanism_enchantables.mixin.enchantments;

import com.wizardg.mekanism_enchantables.attachment.MEMAttachments;
import mekanism.common.block.BlockMekanism;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = BlockMekanism.class, remap = false)
public class BlockMekanismMixin {
    @Inject(method = "setPlacedBy", at = @At("TAIL"), remap = true)
    public void mem$copyEnchantments(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack, CallbackInfo ci) {
        ItemEnchantments enchantments = stack.getEnchantments();
        if (enchantments.isEmpty()) {
            return;
        }
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity != null) {
            blockEntity.setData(MEMAttachments.ENCHANTMENTS.get(), enchantments);
            blockEntity.setChanged();
        }
    }
}
