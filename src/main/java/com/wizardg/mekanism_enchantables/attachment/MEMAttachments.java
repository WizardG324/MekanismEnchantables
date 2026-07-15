package com.wizardg.mekanism_enchantables.attachment;

import com.wizardg.mekanism_enchantables.MekanismEnchantables;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class MEMAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MekanismEnchantables.MODID);

    public static final Supplier<AttachmentType<ItemEnchantments>> ENCHANTMENTS =
            ATTACHMENT_TYPES.register("enchantments", () ->
                    AttachmentType.builder(() -> ItemEnchantments.EMPTY)
                            .serialize(ItemEnchantments.CODEC)
                            .build());
}
