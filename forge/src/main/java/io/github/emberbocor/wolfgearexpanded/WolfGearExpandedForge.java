package io.github.emberbocor.wolfgearexpanded;

import io.github.emberbocor.wolfgearexpanded.armor.WolfArmors;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegisterEvent;

@Mod(WolfGearExpanded.MODID)
public final class WolfGearExpandedForge {
    public WolfGearExpandedForge(FMLJavaModLoadingContext context) {
        RegisterEvent.getBus(context.getModBusGroup()).addListener(WolfGearExpandedForge::register);
        BuildCreativeModeTabContentsEvent.BUS.addListener(WolfGearExpandedForge::buildCreativeContents);
    }

    private static void register(RegisterEvent event) {
        event.register(Registries.ITEM, helper -> WolfArmors.registerItems(helper::register));
    }

    private static void buildCreativeContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.COMBAT)) {
            WolfArmors.addCreativeItems((after, item) -> event.getEntries().putAfter(new ItemStack(after), new ItemStack(item),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS));
        }
    }
}
