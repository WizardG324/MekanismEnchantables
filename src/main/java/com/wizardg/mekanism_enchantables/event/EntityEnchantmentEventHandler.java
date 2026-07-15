package com.wizardg.mekanism_enchantables.event;

import com.wizardg.mekanism_enchantables.util.EnchantmentTagUtil;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.core.Holder;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

public class EntityEnchantmentEventHandler {
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        LivingEntity entity = event.getEntity();
        ItemEnchantments enchantments = EnchantmentTagUtil.get(entity);
        if (enchantments.isEmpty()) {
            return;
        }

        DamageSource source = event.getSource();
        float epf = 0.0f;
        for (Object2IntMap.Entry<Holder<Enchantment>> entry : enchantments.entrySet()) {
            Holder<Enchantment> enchantment = entry.getKey();
            int level = entry.getIntValue();
            if (enchantment.is(Enchantments.PROTECTION)) {
                epf += level;
            } else if (enchantment.is(Enchantments.BLAST_PROTECTION) && source.is(DamageTypeTags.IS_EXPLOSION)) {
                epf += level * 2.0f;
            } else if (enchantment.is(Enchantments.FIRE_PROTECTION) && source.is(DamageTypeTags.IS_FIRE)) {
                epf += level * 2.0f;
            } else if (enchantment.is(Enchantments.PROJECTILE_PROTECTION) && source.is(DamageTypeTags.IS_PROJECTILE)) {
                epf += level * 2.0f;
            }
        }

        if (epf > 0.0f) {
            event.setAmount(CombatRules.getDamageAfterMagicAbsorb(event.getAmount(), epf));
        }
    }
}
