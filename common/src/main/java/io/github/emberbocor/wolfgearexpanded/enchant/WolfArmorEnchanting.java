package io.github.emberbocor.wolfgearexpanded.enchant;

import org.jetbrains.annotations.Nullable;

import io.github.emberbocor.wolfgearexpanded.WolfGearExpanded;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

public final class WolfArmorEnchanting {
    /** The enchantments wolf armor accepts, at the enchanting table and the anvil. */
    public static final TagKey<Enchantment> WOLF_ARMOR = TagKey.create(Registries.ENCHANTMENT, WolfGearExpanded.id("wolf_armor"));

    private WolfArmorEnchanting() {
    }

    /** Null while the enchantment is not bound to a registry, which leaves the decision to vanilla. */
    @Nullable
    public static Boolean supportsWolfArmor(Enchantment enchantment) {
        Holder<Enchantment> holder = ((BoundEnchantment) (Object) enchantment).wolfgearexpanded$holder();
        return holder == null ? null : holder.is(WOLF_ARMOR);
    }

    /** Feet and head enchantments (Depth Strider, Frost Walker, Soul Speed, Respiration) also work from body armor. */
    public static boolean worksFromBody(Enchantment enchantment, EquipmentSlot slot) {
        return slot == EquipmentSlot.BODY && (enchantment.definition().slots().contains(EquipmentSlotGroup.FEET)
                || enchantment.definition().slots().contains(EquipmentSlotGroup.HEAD));
    }

    /**
     * The enchantment part of vanilla {@code LivingEntity#getDamageAfterMagicAbsorb}, applied to damage that wolf
     * armor absorbs, which vanilla sends to the armor's durability without any reduction.
     */
    public static float afterProtection(LivingEntity wearer, DamageSource source, float damage) {
        if (damage <= 0.0F || source.is(DamageTypeTags.BYPASSES_EFFECTS) || source.is(DamageTypeTags.BYPASSES_ENCHANTMENTS)
                || !(wearer.level() instanceof ServerLevel level)) {
            return damage;
        }
        float protection = EnchantmentHelper.getDamageProtection(level, wearer, source);
        return protection > 0.0F ? CombatRules.getDamageAfterMagicAbsorb(damage, protection) : damage;
    }
}
