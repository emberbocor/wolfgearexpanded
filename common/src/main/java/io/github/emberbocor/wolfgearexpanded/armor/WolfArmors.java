package io.github.emberbocor.wolfgearexpanded.armor;

import java.util.EnumMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import org.jetbrains.annotations.Nullable;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class WolfArmors {
    private static final Map<WolfArmorTier, Item> ITEMS = new EnumMap<>(WolfArmorTier.class);
    private static final Map<Item, WolfArmorTier> TIERS = new IdentityHashMap<>();

    private WolfArmors() {
    }

    /** Creates and registers one item per tier. Call once, while the item registry accepts entries. */
    public static void registerItems(BiConsumer<Identifier, Item> registry) {
        for (WolfArmorTier tier : WolfArmorTier.values()) {
            Item item = new Item(tier.itemProperties());
            registry.accept(tier.itemId(), item);
            ITEMS.put(tier, item);
            TIERS.put(item, tier);
        }
    }

    /** Adds the tiers to a creative tab in tier order, the first one right after the vanilla wolf armor. */
    public static void addCreativeItems(BiConsumer<Item, Item> insertAfter) {
        Item previous = Items.WOLF_ARMOR;
        for (Item item : ITEMS.values()) {
            insertAfter.accept(previous, item);
            previous = item;
        }
    }

    @Nullable
    public static WolfArmorTier tier(ItemStack stack) {
        return TIERS.get(stack.getItem());
    }

    /** Any wolf armor: the vanilla armadillo wolf armor or one of the tiers. */
    public static boolean isWolfArmor(ItemStack stack) {
        return stack.is(Items.WOLF_ARMOR) || isTierArmor(stack);
    }

    public static boolean isTierArmor(ItemStack stack) {
        return tier(stack) != null;
    }

    public static boolean protectsFromFire(ItemStack stack) {
        WolfArmorTier tier = tier(stack);
        return tier != null && tier.protectsFromFire();
    }
}
