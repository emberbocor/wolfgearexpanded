package io.github.emberbocor.wolfgearexpanded.gear;

import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.equipment.Equippable;

/** A piece of gear an owner can take off a wolf, in the order it comes off. */
public enum WolfGear {
    SWORD {
        @Override
        boolean canTakeOff(Wolf wolf, Player player) {
            return !wolf.getItemBySlot(EquipmentSlot.MAINHAND).isEmpty();
        }

        @Override
        ItemStack takeOff(Wolf wolf) {
            wolf.playSound(SoundEvents.ARMOR_UNEQUIP_WOLF);
            ItemStack sword = wolf.getItemBySlot(EquipmentSlot.MAINHAND);
            wolf.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
            return sword;
        }
    },
    BODY_ARMOR {
        @Override
        boolean canTakeOff(Wolf wolf, Player player) {
            // Same rule as vanilla shears (Mob#attemptToShearEquipment).
            ItemStack armor = wolf.getBodyArmorItem();
            Equippable equippable = armor.get(DataComponents.EQUIPPABLE);
            return equippable != null && equippable.canBeSheared()
                    && (!EnchantmentHelper.has(armor, EnchantmentEffectComponents.PREVENT_ARMOR_CHANGE) || player.isCreative());
        }

        @Override
        ItemStack takeOff(Wolf wolf) {
            ItemStack armor = wolf.getBodyArmorItem();
            Equippable equippable = armor.get(DataComponents.EQUIPPABLE);
            if (equippable != null) {
                wolf.playSound(equippable.shearingSound().value());
            }
            wolf.setItemSlot(EquipmentSlot.BODY, ItemStack.EMPTY);
            return armor;
        }
    };

    abstract boolean canTakeOff(Wolf wolf, Player player);

    abstract ItemStack takeOff(Wolf wolf);
}
