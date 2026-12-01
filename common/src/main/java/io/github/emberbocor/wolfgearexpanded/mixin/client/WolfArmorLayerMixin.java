package io.github.emberbocor.wolfgearexpanded.mixin.client;

import java.util.Map;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.mojang.blaze3d.vertex.PoseStack;

import io.github.emberbocor.wolfgearexpanded.client.WolfArmorCracks;
import io.github.emberbocor.wolfgearexpanded.client.WolfArmorTrimSprites;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.layers.WolfArmorLayer;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Crackiness;
import net.minecraft.world.item.ItemStack;

@Mixin(WolfArmorLayer.class)
public abstract class WolfArmorLayerMixin {
    @Shadow
    @Final
    private static Map<Crackiness.Level, Identifier> ARMOR_CRACK_LOCATIONS;
    @Shadow
    @Final
    private EquipmentLayerRenderer equipmentRenderer;

    /** A trim without a wolf or generic texture is not drawn on a wolf armor tier (it stays on the item). */
    @ModifyArg(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/WolfRenderState;FF)V",
            index = 4, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/entity/layers/EquipmentLayerRenderer;renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;II)V"))
    private ItemStack wolfgearexpanded$hideUntexturedTrim(ItemStack armor) {
        return WolfArmorTrimSprites.withoutUntexturedTrim(armor);
    }

    /** The cracks are drawn after the armor layers instead of under them (WolfArmorCracks). */
    @Inject(method = "maybeRenderCracks", at = @At("HEAD"), cancellable = true)
    private void wolfgearexpanded$cracksAfterArmor(PoseStack poseStack, SubmitNodeCollector nodeCollector, int packedLight, ItemStack armor,
            Model<WolfRenderState> model, WolfRenderState state, CallbackInfo ci) {
        WolfArmorCracks.submit(poseStack, nodeCollector, packedLight, armor, model, state,
                ((EquipmentLayerRendererAccessor) this.equipmentRenderer).wolfgearexpanded$equipmentAssets(), ARMOR_CRACK_LOCATIONS);
        ci.cancel();
    }
}
