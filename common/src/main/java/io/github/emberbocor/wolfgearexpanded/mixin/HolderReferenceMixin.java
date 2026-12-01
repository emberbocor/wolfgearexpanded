package io.github.emberbocor.wolfgearexpanded.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import io.github.emberbocor.wolfgearexpanded.enchant.BoundEnchantment;
import net.minecraft.core.Holder;
import net.minecraft.world.item.enchantment.Enchantment;

/** Lets an enchantment know its registry holder (and so its tags), on the server and on the client. */
@Mixin(Holder.Reference.class)
public abstract class HolderReferenceMixin {
    @Inject(method = "bindValue", at = @At("TAIL"))
    @SuppressWarnings("unchecked")
    private void wolfgearexpanded$bindValue(Object value, CallbackInfo ci) {
        if (value instanceof Enchantment enchantment) {
            ((BoundEnchantment) (Object) enchantment).wolfgearexpanded$setHolder((Holder<Enchantment>) (Object) this);
        }
    }
}
