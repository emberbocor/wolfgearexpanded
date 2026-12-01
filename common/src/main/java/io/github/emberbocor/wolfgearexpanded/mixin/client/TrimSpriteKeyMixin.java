package io.github.emberbocor.wolfgearexpanded.mixin.client;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import io.github.emberbocor.wolfgearexpanded.armor.WolfArmorTier;
import io.github.emberbocor.wolfgearexpanded.client.WolfArmorTrimSprites;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.trim.ArmorTrim;

/** A trim on a wolf armor tier uses the wolf (or generic) pattern instead of trims/entity/wolf_body. */
@Mixin(targets = "net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer$TrimSpriteKey")
public abstract class TrimSpriteKeyMixin {
    @Shadow
    @Final
    private ArmorTrim trim;
    @Shadow
    @Final
    private EquipmentClientInfo.LayerType layerType;
    @Shadow
    @Final
    private ResourceKey<EquipmentAsset> equipmentAssetId;

    @Inject(method = "spriteId", at = @At("HEAD"), cancellable = true)
    private void wolfgearexpanded$wolfSprite(CallbackInfoReturnable<Identifier> cir) {
        WolfArmorTier tier = WolfArmorTrimSprites.tier(this.layerType, this.equipmentAssetId);
        if (tier != null) {
            Identifier sprite = WolfArmorTrimSprites.sprite(this.trim, tier);
            if (sprite != null) {
                cir.setReturnValue(sprite);
            }
        }
    }
}
