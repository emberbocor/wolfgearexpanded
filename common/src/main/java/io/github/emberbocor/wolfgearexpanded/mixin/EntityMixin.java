package io.github.emberbocor.wolfgearexpanded.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import io.github.emberbocor.wolfgearexpanded.gear.WolfGearInteractions;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

@Mixin(Entity.class)
public abstract class EntityMixin {
    /** Vanilla shears take off sheareable equipment only; a wolf's sword comes off first. */
    @Inject(method = "attemptToShearEquipment", at = @At("HEAD"), cancellable = true)
    private void wolfgearexpanded$shearSwordFirst(Player player, InteractionHand hand, ItemStack shears, Mob mob,
            CallbackInfoReturnable<Boolean> cir) {
        if (mob instanceof Wolf wolf && WolfGearInteractions.shearSword(wolf, player, hand, shears)) {
            cir.setReturnValue(true);
        }
    }
}
