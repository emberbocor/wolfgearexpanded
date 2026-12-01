package io.github.emberbocor.wolfgearexpanded.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import io.github.emberbocor.wolfgearexpanded.armor.WolfArmors;
import io.github.emberbocor.wolfgearexpanded.enchant.WolfArmorEnchanting;
import io.github.emberbocor.wolfgearexpanded.gear.WolfGearInteractions;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

@Mixin(Wolf.class)
public abstract class WolfMixin {
    /** Vanilla only counts Items.WOLF_ARMOR: rendering, damage absorption and shears all ask this. */
    @Inject(method = "hasArmor", at = @At("HEAD"), cancellable = true)
    private void wolfgearexpanded$hasArmor(CallbackInfoReturnable<Boolean> cir) {
        if (WolfArmors.isTierArmor(this.wolfgearexpanded$self().getBodyArmorItem())) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    private void wolfgearexpanded$mobInteract(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        InteractionResult result = WolfGearInteractions.interact(this.wolfgearexpanded$self(), player, hand);
        if (result != null) {
            cir.setReturnValue(result);
        }
    }

    /** Armadillo scutes only repair the armadillo armor: the scute check sees no item while a tier is worn. */
    @ModifyVariable(method = "mobInteract", ordinal = 0,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ArmorMaterial;repairIngredient()Ljava/util/function/Supplier;"))
    private ItemStack wolfgearexpanded$scuteRepair(ItemStack stack) {
        return WolfArmors.isTierArmor(this.wolfgearexpanded$self().getBodyArmorItem()) ? ItemStack.EMPTY : stack;
    }

    /**
     * Like Fire Resistance: vanilla has already made the wolf stand up, and the damage is refused before
     * it can reach the armor.
     */
    @Inject(method = "hurt", cancellable = true, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/TamableAnimal;hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
    private void wolfgearexpanded$hurt(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (source.is(DamageTypeTags.IS_FIRE) && WolfArmors.protectsFromFire(this.wolfgearexpanded$self().getBodyArmorItem())) {
            cir.setReturnValue(false);
        }
    }

    /**
     * Resistance and protection enchantments reduce damage before the armor absorbs it: the first getBodyArmorItem() call of
     * actuallyHurt starts the branch that sends the damage to the armor's durability, skipping vanilla's reductions.
     */
    @ModifyVariable(method = "actuallyHurt", argsOnly = true, ordinal = 0,
            at = @At(value = "INVOKE", ordinal = 0, target = "Lnet/minecraft/world/entity/animal/Wolf;getBodyArmorItem()Lnet/minecraft/world/item/ItemStack;"))
    private float wolfgearexpanded$protectAbsorbedDamage(float damage, DamageSource source) {
        return WolfArmorEnchanting.afterProtection(this.wolfgearexpanded$self(), source, damage);
    }

    @Unique
    private Wolf wolfgearexpanded$self() {
        return (Wolf) (Object) this;
    }
}
