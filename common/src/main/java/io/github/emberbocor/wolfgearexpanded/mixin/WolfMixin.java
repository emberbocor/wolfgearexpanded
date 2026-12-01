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
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

@Mixin(Wolf.class)
public abstract class WolfMixin {
    /** Vanilla only lets Items.WOLF_ARMOR absorb damage into its durability. */
    @Inject(method = "canArmorAbsorb", at = @At("HEAD"), cancellable = true)
    private void wolfgearexpanded$canArmorAbsorb(DamageSource source, CallbackInfoReturnable<Boolean> cir) {
        if (WolfArmors.isTierArmor(this.wolfgearexpanded$self().getBodyArmorItem())) {
            cir.setReturnValue(!source.is(DamageTypeTags.BYPASSES_WOLF_ARMOR));
        }
    }

    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    private void wolfgearexpanded$mobInteract(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        InteractionResult result = WolfGearInteractions.interact(this.wolfgearexpanded$self(), player, hand);
        if (result != null) {
            cir.setReturnValue(result);
        }
    }

    /**
     * Vanilla repairs any worn wolf armor with its repair item on a sitting wolf; the tiers are repaired in the anvil
     * only, so the repair check sees no item while a tier is worn (the click goes on as vanilla: sit toggle).
     */
    @ModifyVariable(method = "mobInteract", ordinal = 0,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;isDamaged()Z"))
    private ItemStack wolfgearexpanded$noRightClickRepair(ItemStack stack) {
        return WolfArmors.isTierArmor(this.wolfgearexpanded$self().getBodyArmorItem()) ? ItemStack.EMPTY : stack;
    }

    /** Like Fire Resistance: vanilla has already made the wolf stand up, the damage is refused before the armor. */
    @Inject(method = "hurtServer", cancellable = true, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/TamableAnimal;hurtServer(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z"))
    private void wolfgearexpanded$hurtServer(ServerLevel level, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (source.is(DamageTypeTags.IS_FIRE) && WolfArmors.protectsFromFire(this.wolfgearexpanded$self().getBodyArmorItem())) {
            cir.setReturnValue(false);
        }
    }

    /**
     * Resistance and protection enchantments reduce damage before the armor absorbs it: the first getBodyArmorItem()
     * call of actuallyHurt starts the branch that sends the damage to the armor's durability, skipping vanilla's reductions.
     */
    @ModifyVariable(method = "actuallyHurt", argsOnly = true, ordinal = 0,
            at = @At(value = "INVOKE", ordinal = 0, target = "Lnet/minecraft/world/entity/animal/wolf/Wolf;getBodyArmorItem()Lnet/minecraft/world/item/ItemStack;"))
    private float wolfgearexpanded$protectAbsorbedDamage(float damage, ServerLevel level, DamageSource source) {
        return WolfArmorEnchanting.afterProtection(this.wolfgearexpanded$self(), level, source, damage);
    }

    @Unique
    private Wolf wolfgearexpanded$self() {
        return (Wolf) (Object) this;
    }
}
