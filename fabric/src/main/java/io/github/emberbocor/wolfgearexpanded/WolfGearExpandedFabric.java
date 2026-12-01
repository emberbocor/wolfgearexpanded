package io.github.emberbocor.wolfgearexpanded;

import io.github.emberbocor.wolfgearexpanded.armor.WolfArmors;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTabs;

public final class WolfGearExpandedFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        WolfArmors.registerArmorMaterials((id, material) -> Registry.register(BuiltInRegistries.ARMOR_MATERIAL, id, material));
        WolfArmors.registerItems(BuiltInRegistries.ARMOR_MATERIAL::getHolderOrThrow,
                (id, item) -> Registry.register(BuiltInRegistries.ITEM, id, item));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT)
                .register(entries -> WolfArmors.addCreativeItems((after, item) -> entries.addAfter(after, item)));
    }
}
