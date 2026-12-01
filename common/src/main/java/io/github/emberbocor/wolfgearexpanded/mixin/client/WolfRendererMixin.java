package io.github.emberbocor.wolfgearexpanded.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import io.github.emberbocor.wolfgearexpanded.client.WolfHeldItemLayer;
import io.github.emberbocor.wolfgearexpanded.client.WolfHeldItemState;
import net.minecraft.client.model.animal.wolf.WolfModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.WolfRenderer;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.item.ItemDisplayContext;

/**
 * Adds the mouth item layer after the vanilla armor and collar layers, the same way on every loader. Extends MobRenderer
 * because the direct superclass, AgeableMobRenderer, is deprecated.
 */
@Mixin(WolfRenderer.class)
public abstract class WolfRendererMixin extends MobRenderer<Wolf, WolfRenderState, WolfModel> {
    private WolfRendererMixin(EntityRendererProvider.Context context, WolfModel model, float shadowRadius) {
        super(context, model, shadowRadius);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void wolfgearexpanded$addHeldItemLayer(EntityRendererProvider.Context context, CallbackInfo ci) {
        this.addLayer(new WolfHeldItemLayer(this));
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/animal/wolf/Wolf;Lnet/minecraft/client/renderer/entity/state/WolfRenderState;F)V",
            at = @At("TAIL"))
    private void wolfgearexpanded$extractHeldItem(Wolf wolf, WolfRenderState state, float partialTick, CallbackInfo ci) {
        this.itemModelResolver.updateForLiving(((WolfHeldItemState) state).wolfgearexpanded$heldItem(), wolf.getMainHandItem(),
                ItemDisplayContext.GROUND, wolf);
    }
}
