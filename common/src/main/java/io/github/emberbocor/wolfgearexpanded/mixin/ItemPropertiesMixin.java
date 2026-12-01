package io.github.emberbocor.wolfgearexpanded.mixin;

import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.component.DataComponentInitializers;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;

/** The vanilla armadillo wolf armor gets the enchantability of its armor material (10), like player armor. */
@Mixin(Item.Properties.class)
public abstract class ItemPropertiesMixin {
    @Unique
    private static final Identifier WOLFGEAREXPANDED$WOLF_ARMOR = Identifier.withDefaultNamespace("wolf_armor");

    @Shadow
    @Nullable
    private ResourceKey<Item> id;
    @Unique
    private int wolfgearexpanded$enchantmentValue;

    @Shadow
    public abstract Item.Properties enchantable(int enchantmentValue);

    @Inject(method = "wolfArmor", at = @At("RETURN"))
    private void wolfgearexpanded$rememberMaterial(ArmorMaterial material, CallbackInfoReturnable<Item.Properties> cir) {
        this.wolfgearexpanded$enchantmentValue = material.enchantmentValue();
    }

    // The item id is only known when the item is built, after wolfArmor.
    @Inject(method = "finalizeInitializer", at = @At("HEAD"))
    private void wolfgearexpanded$addEnchantable(Component itemName, Identifier itemModel,
            CallbackInfoReturnable<DataComponentInitializers.Initializer<Item>> cir) {
        if (this.wolfgearexpanded$enchantmentValue > 0 && this.id != null && this.id.identifier().equals(WOLFGEAREXPANDED$WOLF_ARMOR)) {
            this.enchantable(this.wolfgearexpanded$enchantmentValue);
        }
    }
}
