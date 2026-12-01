package io.github.emberbocor.wolfgearexpanded.gear;

import org.jetbrains.annotations.Nullable;

import io.github.emberbocor.wolfgearexpanded.sword.WolfSword;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * The owner's gear interactions with a tame wolf. Putting armor on is vanilla in 1.21.11 (equippable wolf armor),
 * and so is shearing armor off; the sword and the empty-hand removal are added here.
 */
public final class WolfGearInteractions {
    private WolfGearInteractions() {
    }

    /** Runs on the server before the vanilla wolf interaction; null leaves the click to vanilla. */
    @Nullable
    public static InteractionResult interact(Wolf wolf, Player player, InteractionHand hand) {
        if (wolf.level().isClientSide() || !wolf.isTame() || !wolf.isOwnedBy(player)) {
            return null;
        }
        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(Items.GOLDEN_DANDELION)) {
            return null;
        }
        if (WolfSword.isSword(stack)) {
            return giveSword(wolf, player, stack);
        }
        if (hand == InteractionHand.MAIN_HAND && stack.isEmpty() && player.isSecondaryUseActive()) {
            return takeOff(wolf, player);
        }
        return null;
    }

    /**
     * Vanilla shears (Entity#attemptToShearEquipment, owner only, not sneaking) would take the armor; the sword comes
     * off first and drops like sheared armor. Decided on both sides like the vanilla shears, so the client does not
     * predict the armor coming off. False leaves the shears to vanilla.
     */
    public static boolean shearSword(Wolf wolf, Player player, InteractionHand hand, ItemStack shears) {
        if (nextGearToTakeOff(wolf, player) != WolfGear.SWORD) {
            return false;
        }
        if (wolf.level() instanceof ServerLevel level) {
            shears.hurtAndBreak(1, player, hand.asEquipmentSlot());
            wolf.spawnAtLocation(level, WolfGear.SWORD.takeOff(wolf));
        }
        return true;
    }

    /** Like putting on armor: an adult wolf with an empty mouth. The sword always drops when the wolf dies. */
    @Nullable
    private static InteractionResult giveSword(Wolf wolf, Player player, ItemStack stack) {
        if (!wolf.getItemBySlot(EquipmentSlot.MAINHAND).isEmpty() || wolf.isBaby()) {
            return null;
        }
        wolf.setItemSlot(EquipmentSlot.MAINHAND, stack.copyWithCount(1));
        wolf.setGuaranteedDrop(EquipmentSlot.MAINHAND);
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

    /** The only place that decides which piece of gear comes off first: the sword, then the armor. */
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
