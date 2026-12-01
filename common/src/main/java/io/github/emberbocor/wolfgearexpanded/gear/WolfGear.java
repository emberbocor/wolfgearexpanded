package io.github.emberbocor.wolfgearexpanded.gear;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

/** A piece of gear an owner can take off a wolf with an empty hand. */
public enum WolfGear {
    BODY_ARMOR {
        @Override
        boolean canTakeOff(Wolf wolf, Player player) {
            // Same rule as vanilla shears.
            return wolf.hasArmor() && (!EnchantmentHelper.has(wolf.getBodyArmorItem(), EnchantmentEffectComponents.PREVENT_ARMOR_CHANGE)
                    || player.isCreative());
        }

        @Override
        ItemStack takeOff(Wolf wolf) {
            wolf.playSound(SoundEvents.ARMOR_UNEQUIP_WOLF);
            ItemStack armor = wolf.getBodyArmorItem();
            wolf.setBodyArmorItem(ItemStack.EMPTY);
            return armor;
        }
    };

    abstract boolean canTakeOff(Wolf wolf, Player player);

    abstract ItemStack takeOff(Wolf wolf);
}
