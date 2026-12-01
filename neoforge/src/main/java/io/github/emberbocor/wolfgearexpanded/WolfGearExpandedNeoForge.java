package io.github.emberbocor.wolfgearexpanded;

import io.github.emberbocor.wolfgearexpanded.armor.WolfArmors;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(WolfGearExpanded.MODID)
public final class WolfGearExpandedNeoForge {
    public WolfGearExpandedNeoForge(IEventBus modEventBus) {
        modEventBus.addListener(WolfGearExpandedNeoForge::register);
        modEventBus.addListener(WolfGearExpandedNeoForge::buildCreativeContents);
    }

    private static void register(RegisterEvent event) {
        event.register(Registries.ARMOR_MATERIAL, helper -> WolfArmors.registerArmorMaterials(helper::register));
        event.register(Registries.ITEM, helper -> WolfArmors.registerItems(WolfArmors.registrationLookup(), helper::register));
    }

    private static void buildCreativeContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.COMBAT)) {
            WolfArmors.addCreativeItems((after, item) -> event.insertAfter(new ItemStack(after), new ItemStack(item),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS));
        }
    }
}
