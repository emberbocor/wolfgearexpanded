package io.github.emberbocor.wolfgearexpanded.mixin;

import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import io.github.emberbocor.wolfgearexpanded.armor.WolfArmors;
import io.github.emberbocor.wolfgearexpanded.enchant.BoundEnchantment;
import io.github.emberbocor.wolfgearexpanded.enchant.WolfArmorEnchanting;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;

@Mixin(Enchantment.class)
public abstract class EnchantmentMixin implements BoundEnchantment {
    @Unique
    @Nullable
    private Holder<Enchantment> wolfgearexpanded$holder;

    @Override
    @Nullable
    public Holder<Enchantment> wolfgearexpanded$holder() {
        return this.wolfgearexpanded$holder;
    }

    @Override
    public void wolfgearexpanded$setHolder(Holder<Enchantment> holder) {
        this.wolfgearexpanded$holder = holder;
    }

    /**
     * Wolf armor takes exactly the enchantments in #wolfgearexpanded:wolf_armor. Vanilla shares supported item tags
     * between wanted and unwanted enchantments (Respiration / Aqua Affinity, Unbreaking / Mending / Curse of Vanishing).
     * The table (also through isPrimaryItem and the loader item hooks) and the anvil end up in one of these two methods.
     */
    @Inject(method = "isSupportedItem", at = @At("HEAD"), cancellable = true)
    private void wolfgearexpanded$isSupportedItem(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        this.wolfgearexpanded$supportsWolfArmor(stack, cir);
    }

    @Inject(method = "canEnchant", at = @At("HEAD"), cancellable = true)
    private void wolfgearexpanded$canEnchant(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        this.wolfgearexpanded$supportsWolfArmor(stack, cir);
    }

    @Inject(method = "matchingSlot", at = @At("HEAD"), cancellable = true)
    private void wolfgearexpanded$matchingSlot(EquipmentSlot slot, CallbackInfoReturnable<Boolean> cir) {
        if (WolfArmorEnchanting.worksFromBody((Enchantment) (Object) this, slot)) {
            cir.setReturnValue(true);
        }
    }

    @Unique
    private void wolfgearexpanded$supportsWolfArmor(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (WolfArmors.isWolfArmor(stack)) {
            Boolean supported = WolfArmorEnchanting.supportsWolfArmor((Enchantment) (Object) this);
            if (supported != null) {
                cir.setReturnValue(supported);
            }
        }
    }
}
