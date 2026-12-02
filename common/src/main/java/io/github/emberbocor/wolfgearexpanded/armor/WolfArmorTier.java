package io.github.emberbocor.wolfgearexpanded.armor;

import java.util.EnumMap;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import io.github.emberbocor.wolfgearexpanded.WolfGearExpanded;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

/** The wolf armor tiers that follow the vanilla armadillo wolf armor, in creative tab order. */
public enum WolfArmorTier {
    COPPER("copper", "copper", 11, 4, 0.0F, 0.0F, 8, ItemTags.REPAIRS_COPPER_ARMOR),
    CHAINMAIL("chainmail", "chainmail", 15, 4, 0.0F, 0.0F, 12, ItemTags.REPAIRS_CHAIN_ARMOR),
    IRON("iron", "iron", 15, 5, 0.0F, 0.0F, 9, ItemTags.REPAIRS_IRON_ARMOR),
    GOLD("gold", "golden", 7, 7, 0.0F, 0.0F, 25, ItemTags.REPAIRS_GOLD_ARMOR),
    DIAMOND("diamond", "diamond", 33, 11, 2.0F, 0.0F, 10, ItemTags.REPAIRS_DIAMOND_ARMOR),
    NETHERITE("netherite", "netherite", 37, 19, 3.0F, 0.1F, 15, ItemTags.REPAIRS_NETHERITE_ARMOR);

    private final ResourceKey<EquipmentAsset> assetId;
    private final Identifier itemId;
    private final ArmorMaterial material;

    WolfArmorTier(String assetName, String itemPrefix, int durabilityFactor, int defense, float toughness,
            float knockbackResistance, int enchantmentValue, TagKey<Item> repairItems) {
        this.assetId = ResourceKey.create(EquipmentAssets.ROOT_ID, WolfGearExpanded.id(assetName));
        this.itemId = WolfGearExpanded.id(itemPrefix + "_wolf_armor");
        Map<ArmorType, Integer> defenseByType = new EnumMap<>(ArmorType.class);
        defenseByType.put(ArmorType.BODY, defense);
        this.material = new ArmorMaterial(durabilityFactor, defenseByType, enchantmentValue, SoundEvents.ARMOR_EQUIP_WOLF, toughness,
                knockbackResistance, repairItems, this.assetId);
    }

    public Identifier itemId() {
        return this.itemId;
    }

    public ResourceKey<EquipmentAsset> assetId() {
        return this.assetId;
    }

    /** A wolf wearing this tier ignores all fire and lava damage. */
    public boolean protectsFromFire() {
        return this == NETHERITE;
    }

    @Nullable
    public static WolfArmorTier byAsset(ResourceKey<EquipmentAsset> assetId) {
        for (WolfArmorTier tier : values()) {
            if (tier.assetId.equals(assetId)) {
                return tier;
            }
        }
        return null;
    }

    Item.Properties itemProperties() {
        Item.Properties properties = new Item.Properties().setId(ResourceKey.create(Registries.ITEM, this.itemId))
                .wolfArmor(this.material).enchantable(this.material.enchantmentValue());
        return this == NETHERITE ? properties.fireResistant() : properties;
    }
}
