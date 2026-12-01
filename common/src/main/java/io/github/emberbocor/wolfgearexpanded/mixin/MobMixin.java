package io.github.emberbocor.wolfgearexpanded.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import io.github.emberbocor.wolfgearexpanded.sword.WolfSword;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Wolf;

@Mixin(Mob.class)
public abstract class MobMixin {
    /** Wolf has no doHurtTarget of its own; after a hit, the held sword sweeps and loses durability. */
    @Inject(method = "doHurtTarget", at = @At("RETURN"))
    private void wolfgearexpanded$doHurtTarget(Entity target, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ() && (Object) this instanceof Wolf wolf) {
            WolfSword.afterHit(wolf, target);
        }
    }
}
