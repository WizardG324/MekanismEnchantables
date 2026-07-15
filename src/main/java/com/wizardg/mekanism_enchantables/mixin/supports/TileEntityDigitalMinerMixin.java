package com.wizardg.mekanism_enchantables.mixin.supports;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.wizardg.mekanism_enchantables.util.EnchantmentTagUtil;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import mekanism.api.Upgrade;
import mekanism.common.tile.machine.TileEntityDigitalMiner;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = TileEntityDigitalMiner.class, remap = false)
public class TileEntityDigitalMinerMixin {
    @Shadow
    private int delayLength;

    @Inject(method = "recalculateUpgrades", at = @At("TAIL"))
    public void mem$applyEfficiency(Upgrade upgrade, CallbackInfo ci) {
        int level = EnchantmentTagUtil.getEnchantmentLevel((BlockEntity) (Object) this, Enchantments.EFFICIENCY);
        if (level > 0) {
            delayLength = (int) (delayLength * Math.exp(-level / 4.0f));
        }
    }

    @ModifyExpressionValue(method = "getDrops", at = @At(value = "INVOKE", target = "Lmekanism/common/item/gear/ItemAtomicDisassembler;fullyChargedStack()Lnet/minecraft/world/item/ItemStack;"))
    public ItemStack mem$applyFortune(ItemStack stack) {
        BlockEntity tile = (BlockEntity) (Object) this;
        for (Object2IntMap.Entry<Holder<Enchantment>> entry : EnchantmentTagUtil.get(tile).entrySet()) {
            stack.enchant(entry.getKey(), entry.getIntValue());
        }
        return stack;
    }
}
