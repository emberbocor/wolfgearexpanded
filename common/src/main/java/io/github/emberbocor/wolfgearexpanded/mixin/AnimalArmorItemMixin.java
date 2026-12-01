package io.github.emberbocor.wolfgearexpanded.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import io.github.emberbocor.wolfgearexpanded.armor.WolfArmors;
import net.minecraft.world.item.AnimalArmorItem;
import net.minecraft.world.item.ItemStack;

@Mixin(AnimalArmorItem.class)
public abstract class AnimalArmorItemMixin {
    /** Vanilla refuses every animal armor at the enchanting table. Horse armor stays refused. */
    @Inject(method = "isEnchantable", at = @At("HEAD"), cancellable = true)
    private void wolfgearexpanded$isEnchantable(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (WolfArmors.isWolfArmor(stack)) {
            cir.setReturnValue(true);
        }
    }
}
