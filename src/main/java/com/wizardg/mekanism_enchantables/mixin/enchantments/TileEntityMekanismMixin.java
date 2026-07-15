package com.wizardg.mekanism_enchantables.mixin.enchantments;

import com.wizardg.mekanism_enchantables.attachment.MEMAttachments;
import mekanism.common.tile.base.TileEntityMekanism;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = TileEntityMekanism.class, remap = false)
public class TileEntityMekanismMixin {
    @Inject(method = "getReducedUpdateTag", at = @At("RETURN"), remap = true)
    public void mem$writeSync(HolderLookup.Provider provider, CallbackInfoReturnable<CompoundTag> cir) {
        ItemEnchantments enchantments = ((BlockEntity) (Object) this).getData(MEMAttachments.ENCHANTMENTS.get());
        if (!enchantments.isEmpty()) {
            ItemEnchantments.CODEC
                    .encodeStart(provider.createSerializationContext(NbtOps.INSTANCE), enchantments)
                    .result()
                    .ifPresent(tag -> cir.getReturnValue().put("mem_enchantments", tag));
        }
    }

    @Inject(method = "handleUpdateTag", at = @At("TAIL"), remap = true)
    public void mem$readSync(CompoundTag tag, HolderLookup.Provider provider, CallbackInfo ci) {
        if (tag.contains("mem_enchantments")) {
            ItemEnchantments.CODEC
                    .parse(provider.createSerializationContext(NbtOps.INSTANCE), tag.get("mem_enchantments"))
                    .result()
                    .ifPresent(enchantments -> ((BlockEntity) (Object) this).setData(MEMAttachments.ENCHANTMENTS.get(), enchantments));
        }
    }
}
