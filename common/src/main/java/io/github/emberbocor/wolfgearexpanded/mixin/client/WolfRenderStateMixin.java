package io.github.emberbocor.wolfgearexpanded.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import io.github.emberbocor.wolfgearexpanded.client.WolfHeldItemState;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;

@Mixin(WolfRenderState.class)
public abstract class WolfRenderStateMixin implements WolfHeldItemState {
    @Unique
    private final ItemStackRenderState wolfgearexpanded$heldItem = new ItemStackRenderState();

    @Override
    public ItemStackRenderState wolfgearexpanded$heldItem() {
        return this.wolfgearexpanded$heldItem;
    }
}
