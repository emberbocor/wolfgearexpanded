package io.github.emberbocor.wolfgearexpanded;

import io.github.emberbocor.wolfgearexpanded.armor.WolfArmors;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTabs;

public final class WolfGearExpandedFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        WolfArmors.registerItems((id, item) -> Registry.register(BuiltInRegistries.ITEM, id, item));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register(output -> WolfArmors.addCreativeItems((after, item) -> output.insertAfter(after, item)));
    }
}
