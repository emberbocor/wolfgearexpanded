package io.github.emberbocor.wolfgearexpanded;

import net.minecraft.resources.Identifier;

public final class WolfGearExpanded {
    public static final String MODID = "wolfgearexpanded";

    private WolfGearExpanded() {
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
