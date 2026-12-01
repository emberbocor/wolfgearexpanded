package io.github.emberbocor.wolfgearexpanded.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import io.github.emberbocor.wolfgearexpanded.mixin.client.WolfModelAccessor;
import net.minecraft.client.model.WolfModel;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/**
 * The item in a wolf's main hand, held in its mouth like FoxHeldItemLayer does for foxes. The head and real head
 * parts carry every head pose of the wolf model (look direction, sitting, interested tilt, shaking).
 */
public final class WolfHeldItemLayer extends RenderLayer<Wolf, WolfModel<Wolf>> {
    private final ItemInHandRenderer itemInHandRenderer;

    public WolfHeldItemLayer(RenderLayerParent<Wolf, WolfModel<Wolf>> renderer, ItemInHandRenderer itemInHandRenderer) {
        super(renderer);
        this.itemInHandRenderer = itemInHandRenderer;
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, Wolf wolf, float limbSwing,
            float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        ItemStack stack = wolf.getItemBySlot(EquipmentSlot.MAINHAND);
        if (stack.isEmpty()) {
            return;
        }
        WolfModelAccessor model = (WolfModelAccessor) this.getParentModel();
        poseStack.pushPose();
        model.wolfgearexpanded$head().translateAndRotate(poseStack);
        model.wolfgearexpanded$realHead().translateAndRotate(poseStack);
        // Under the tip of the snout (x -0.5..2.5, y 0..3, z -5..-1 in the real head), as the fox offset is to its snout.
        poseStack.translate(0.06F, 0.21F, -0.31F);
        poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
        this.itemInHandRenderer.renderItem(wolf, stack, ItemDisplayContext.GROUND, false, poseStack, buffer, packedLight);
        poseStack.popPose();
    }
}
