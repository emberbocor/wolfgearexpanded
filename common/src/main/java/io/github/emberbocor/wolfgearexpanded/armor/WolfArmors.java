package io.github.emberbocor.wolfgearexpanded.armor;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;

import net.minecraft.core.Holder;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class WolfArmors {
    private static final Map<WolfArmorTier, WolfArmorItem> ITEMS = new EnumMap<>(WolfArmorTier.class);

    private WolfArmors() {
    }

    /** Registers one armor material per tier. Call once, while the armor material registry accepts entries. */
    public static void registerArmorMaterials(BiConsumer<ResourceLocation, ArmorMaterial> registry) {
        for (WolfArmorTier tier : WolfArmorTier.values()) {
            registry.accept(tier.materialId(), tier.createMaterial());
        }
    }

    /** Creates and registers one item per tier. Call once, while the item registry accepts entries. */
    public static void registerItems(Function<ResourceKey<ArmorMaterial>, Holder<ArmorMaterial>> materials,
            BiConsumer<ResourceLocation, Item> registry) {
        for (WolfArmorTier tier : WolfArmorTier.values()) {
            WolfArmorItem item = new WolfArmorItem(tier, materials.apply(tier.materialKey()), tier.itemProperties());
            registry.accept(tier.itemId(), item);
            ITEMS.put(tier, item);
        }
    }

    /**
     * Material holders for loaders that register items before armor materials (NeoForge, Forge): the holder
     * is created by key now and bound when the material with that key is registered.
     */
    public static Function<ResourceKey<ArmorMaterial>, Holder<ArmorMaterial>> registrationLookup() {
        return ((WritableRegistry<ArmorMaterial>) BuiltInRegistries.ARMOR_MATERIAL).createRegistrationLookup()::getOrThrow;
    }

    /** Adds the tiers to a creative tab in tier order, the first one right after the vanilla wolf armor. */
    public static void addCreativeItems(BiConsumer<Item, Item> insertAfter) {
        Item previous = Items.WOLF_ARMOR;
        for (WolfArmorItem item : ITEMS.values()) {
            insertAfter.accept(previous, item);
            previous = item;
        }
    }

    /** Any wolf armor: the vanilla armadillo wolf armor or one of the tiers. */
    public static boolean isWolfArmor(ItemStack stack) {
        return stack.is(Items.WOLF_ARMOR) || isTierArmor(stack);
    }

    public static boolean isTierArmor(ItemStack stack) {
        return stack.getItem() instanceof WolfArmorItem;
    }

    public static boolean protectsFromFire(ItemStack stack) {
        return stack.getItem() instanceof WolfArmorItem item && item.tier().protectsFromFire();
    }
}
