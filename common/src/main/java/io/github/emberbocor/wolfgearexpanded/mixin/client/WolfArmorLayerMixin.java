package io.github.emberbocor.wolfgearexpanded.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import io.github.emberbocor.wolfgearexpanded.client.WolfArmorTrimTextures;
import net.minecraft.client.renderer.entity.layers.WolfArmorLayer;
import net.minecraft.world.item.ItemStack;

@Mixin(WolfArmorLayer.class)
public abstract class WolfArmorLayerMixin {
    @ModifyArg(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/WolfRenderState;FF)V",
            index = 4, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/entity/layers/EquipmentLayerRenderer;renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;II)V"))
    private ItemStack wolfgearexpanded$useWolfTrimTexture(ItemStack armor) {
        return WolfArmorTrimTextures.forRendering(armor);
    }
}
