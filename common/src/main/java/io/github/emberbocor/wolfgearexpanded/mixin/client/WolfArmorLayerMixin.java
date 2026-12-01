package io.github.emberbocor.wolfgearexpanded.mixin.client;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.mojang.blaze3d.vertex.PoseStack;

import io.github.emberbocor.wolfgearexpanded.client.WolfArmorTrimRenderer;
import net.minecraft.client.model.WolfModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.WolfArmorLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.animal.Wolf;

@Mixin(WolfArmorLayer.class)
public abstract class WolfArmorLayerMixin {
    @Shadow
    @Final
    private WolfModel<Wolf> model;

    /** The trim of a wolf armor tier, over the armor (and dye overlay) and under the cracks. */
    @Inject(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/animal/Wolf;FFFFFF)V",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/entity/layers/WolfArmorLayer;maybeRenderCracks(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/item/ItemStack;)V"))
    private void wolfgearexpanded$renderTrim(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, Wolf wolf,
            float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch, CallbackInfo ci) {
        WolfArmorTrimRenderer.render(this.model, poseStack, bufferSource, packedLight, wolf.getBodyArmorItem());
    }

    /**
     * Enchanted wolf armor gets the glint over the whole model, trim and cracks included. The glint draws with an
     * equal depth test, so its render type must match the armor's depth: the armor uses entityCutoutNoCull (no view
     * offset, main target), so entityGlintDirect, not armorEntityGlint (view offset layering, as armorCutoutNoCull of
     * player armor).
     */
    @Inject(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/animal/Wolf;FFFFFF)V",
            at = @At(value = "INVOKE", shift = At.Shift.AFTER,
                    target = "Lnet/minecraft/client/renderer/entity/layers/WolfArmorLayer;maybeRenderCracks(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/item/ItemStack;)V"))
    private void wolfgearexpanded$renderGlint(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, Wolf wolf,
            float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch, CallbackInfo ci) {
        if (wolf.getBodyArmorItem().hasFoil()) {
            this.model.renderToBuffer(poseStack, bufferSource.getBuffer(RenderType.entityGlintDirect()), packedLight, OverlayTexture.NO_OVERLAY);
        }
    }
}
