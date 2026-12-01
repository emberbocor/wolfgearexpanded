package io.github.emberbocor.wolfgearexpanded;

import net.minecraft.resources.ResourceLocation;

public final class WolfGearExpanded {
    public static final String MODID = "wolfgearexpanded";

    private WolfGearExpanded() {
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
