package com.wizardg.mekanism_enchantables;

import com.mojang.logging.LogUtils;
import com.wizardg.mekanism_enchantables.attachment.MEMAttachments;
import com.wizardg.mekanism_enchantables.event.EntityEnchantmentEventHandler;
import com.wizardg.mekanism_enchantables.loot.MEMLootConditions;
import com.wizardg.mekanism_enchantables.loot.MEMLootModifiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(MekanismEnchantables.MODID)
public class MekanismEnchantables {
    public static final String MODID = "mekanismenchantables";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MekanismEnchantables(IEventBus modEventBus, ModContainer modContainer) {
        MEMAttachments.ATTACHMENT_TYPES.register(modEventBus);
        MEMLootModifiers.MODIFIER_SERIALIZERS.register(modEventBus);
        MEMLootConditions.CONDITION_TYPES.register(modEventBus);

        NeoForge.EVENT_BUS.addListener(EntityEnchantmentEventHandler::onIncomingDamage);
    }
}
