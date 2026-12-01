package io.github.emberbocor.wolfgearexpanded.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.client.model.WolfModel;
import net.minecraft.client.model.geom.ModelPart;

@Mixin(WolfModel.class)
public interface WolfModelAccessor {
    @Accessor("head")
    ModelPart wolfgearexpanded$head();

    @Accessor("realHead")
    ModelPart wolfgearexpanded$realHead();
}
