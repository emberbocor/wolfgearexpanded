package io.github.emberbocor.wolfgearexpanded.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import io.github.emberbocor.wolfgearexpanded.mixin.client.WolfModelAccessor;
import net.minecraft.client.model.animal.wolf.WolfModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;

/**
 * The item in a wolf's main hand, held crosswise in its mouth (submitted as FoxHeldItemLayer does). The head and real head
 * parts carry every head pose of the wolf model (look direction, sitting, interested tilt, shaking).
 */
public final class WolfHeldItemLayer extends RenderLayer<WolfRenderState, WolfModel> {
    public WolfHeldItemLayer(RenderLayerParent<WolfRenderState, WolfModel> renderer) {
        super(renderer);
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector nodeCollector, int packedLight, WolfRenderState state, float yRot,
            float xRot) {
        ItemStackRenderState heldItem = ((WolfHeldItemState) state).wolfgearexpanded$heldItem();
        if (state.isBaby || heldItem.isEmpty()) {
            return;
        }
        WolfModelAccessor model = (WolfModelAccessor) this.getParentModel();
        ModelPart head = model.wolfgearexpanded$head();
        poseStack.pushPose();
        head.translateAndRotate(poseStack);
        head.getChild("real_head").translateAndRotate(poseStack);
        // Model space: -x is the wolf's right, +y down, -z forward. Turning the item 135 degrees around Z lays the
        // diagonal sword sprite along x, blade to the wolf's right; turning it 90 degrees around X then lays it flat, so
        // the edges face forward and back. The grip (about 6.4 sprite pixels from the middle, 0.2 blocks at ground
        // scale) sits in the mouth line of the snout (x -0.5..2.5, y 0..3, z -5..-1 in the real head; the dark mouth row
        // is y 2..3) at (1, 2, -3) pixels; the extra (0.088, 0, 0.088) undoes the ground display offset (0, 2/16) after
        // both turns.
        poseStack.translate(-0.049F, 0.125F, -0.0995F);
        poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(135.0F));
        heldItem.submit(poseStack, nodeCollector, packedLight, OverlayTexture.NO_OVERLAY, state.outlineColor);
        poseStack.popPose();
    }
}
