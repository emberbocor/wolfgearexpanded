package io.github.emberbocor.wolfgearexpanded;

import io.github.emberbocor.wolfgearexpanded.armor.WolfArmors;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;

@Mod(WolfGearExpanded.MODID)
public final class WolfGearExpandedForge {
    // Mod bus through the annotation: Forge 52.0.0 passes no loading context to the constructor,
    // and Forge 52.1 deprecates FMLJavaModLoadingContext.get() for removal.
    @Mod.EventBusSubscriber(modid = WolfGearExpanded.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static final class ModEvents {
        private ModEvents() {
        }

        @SubscribeEvent
        public static void register(RegisterEvent event) {
            event.register(Registries.ARMOR_MATERIAL, helper -> WolfArmors.registerArmorMaterials(helper::register));
            event.register(Registries.ITEM, helper -> WolfArmors.registerItems(WolfArmors.registrationLookup(), helper::register));
        }

        @SubscribeEvent
        public static void buildCreativeContents(BuildCreativeModeTabContentsEvent event) {
            if (event.getTabKey().equals(CreativeModeTabs.COMBAT)) {
                WolfArmors.addCreativeItems((after, item) -> event.getEntries().putAfter(new ItemStack(after), new ItemStack(item),
                        CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS));
            }
        }
    }
}
