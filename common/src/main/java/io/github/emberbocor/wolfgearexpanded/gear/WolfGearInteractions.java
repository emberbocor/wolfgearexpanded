package io.github.emberbocor.wolfgearexpanded.gear;

import org.jetbrains.annotations.Nullable;

import io.github.emberbocor.wolfgearexpanded.armor.WolfArmors;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/** The owner's gear interactions with a tame wolf, run on the server before the vanilla wolf interaction. */
public final class WolfGearInteractions {
    private WolfGearInteractions() {
    }

    /** Returns the result of a gear interaction, or null to leave the click to vanilla. */
    @Nullable
    public static InteractionResult interact(Wolf wolf, Player player, InteractionHand hand) {
        if (wolf.level().isClientSide() || !wolf.isTame() || !wolf.isOwnedBy(player)) {
            return null;
        }
        ItemStack stack = player.getItemInHand(hand);
        if (WolfArmors.isTierArmor(stack)) {
            return putOnArmor(wolf, player, stack);
        }
        if (hand == InteractionHand.MAIN_HAND && stack.isEmpty() && player.isSecondaryUseActive()) {
            return takeOff(wolf, player);
        }
        return null;
    }

    /** As vanilla wolf armor: an adult wolf without body armor. */
    @Nullable
    private static InteractionResult putOnArmor(Wolf wolf, Player player, ItemStack stack) {
        if (!wolf.getBodyArmorItem().isEmpty() || wolf.isBaby()) {
            return null;
        }
        wolf.setBodyArmorItem(stack.copyWithCount(1));
        stack.consume(1, player);
        return InteractionResult.SUCCESS;
    }

    /** The removed gear goes into the empty main hand. Nothing to take off leaves the click to vanilla (sit toggle). */
    @Nullable
    private static InteractionResult takeOff(Wolf wolf, Player player) {
        WolfGear gear = nextGearToTakeOff(wolf, player);
        if (gear == null) {
            return null;
        }
        player.setItemInHand(InteractionHand.MAIN_HAND, gear.takeOff(wolf));
        return InteractionResult.SUCCESS;
    }

    /** The only place that decides which piece of gear comes off first. */
    @Nullable
    private static WolfGear nextGearToTakeOff(Wolf wolf, Player player) {
        for (WolfGear gear : WolfGear.values()) {
            if (gear.canTakeOff(wolf, player)) {
                return gear;
            }
        }
        return null;
    }
}
