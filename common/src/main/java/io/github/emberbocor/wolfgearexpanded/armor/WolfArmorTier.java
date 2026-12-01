package io.github.emberbocor.wolfgearexpanded.armor;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import org.jetbrains.annotations.Nullable;

import io.github.emberbocor.wolfgearexpanded.WolfGearExpanded;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

/** The wolf armor tiers that follow the vanilla armadillo wolf armor, in creative tab order. */
public enum WolfArmorTier {
    COPPER("copper", "copper", 11, 4, 0.0F, 0.0F, 8, () -> Ingredient.of(Items.COPPER_INGOT)),
    CHAINMAIL("chainmail", "chainmail", 15, 4, 0.0F, 0.0F, 12, () -> Ingredient.of(Items.IRON_INGOT)),
    IRON("iron", "iron", 15, 5, 0.0F, 0.0F, 9, () -> Ingredient.of(Items.IRON_INGOT)),
    GOLD("gold", "golden", 7, 7, 0.0F, 0.0F, 25, () -> Ingredient.of(Items.GOLD_INGOT)),
    DIAMOND("diamond", "diamond", 33, 11, 2.0F, 0.0F, 10, () -> Ingredient.of(Items.DIAMOND)),
    NETHERITE("netherite", "netherite", 37, 11, 3.0F, 0.1F, 15, () -> Ingredient.of(Items.NETHERITE_INGOT));

    private final ResourceLocation materialId;
    private final ResourceLocation itemId;
    private final int durabilityFactor;
    private final int defense;
    private final float toughness;
    private final float knockbackResistance;
    private final int enchantmentValue;
    private final Supplier<Ingredient> repairIngredient;

    WolfArmorTier(String materialName, String itemPrefix, int durabilityFactor, int defense, float toughness,
            float knockbackResistance, int enchantmentValue, Supplier<Ingredient> repairIngredient) {
        this.materialId = WolfGearExpanded.id(materialName);
        this.itemId = WolfGearExpanded.id(itemPrefix + "_wolf_armor");
        this.durabilityFactor = durabilityFactor;
        this.defense = defense;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.enchantmentValue = enchantmentValue;
        this.repairIngredient = repairIngredient;
    }

    public ResourceLocation materialId() {
        return this.materialId;
    }

    public ResourceKey<ArmorMaterial> materialKey() {
        return ResourceKey.create(Registries.ARMOR_MATERIAL, this.materialId);
    }

    public ResourceLocation itemId() {
        return this.itemId;
    }

    /**
     * The vanilla player armor material whose trim palette overrides this tier uses (iron trim on iron armor is
     * "iron_darker", and so on). Vanilla 1.21.1 has no copper armor material.
     */
    @Nullable
    public Holder<ArmorMaterial> trimArmorMaterial() {
        return switch (this) {
            case COPPER -> null;
            case CHAINMAIL -> ArmorMaterials.CHAIN;
            case IRON -> ArmorMaterials.IRON;
            case GOLD -> ArmorMaterials.GOLD;
            case DIAMOND -> ArmorMaterials.DIAMOND;
            case NETHERITE -> ArmorMaterials.NETHERITE;
        };
    }

    /** A wolf wearing this tier ignores all fire and lava damage. */
    public boolean protectsFromFire() {
        return this == NETHERITE;
    }

    ArmorMaterial createMaterial() {
        Map<ArmorItem.Type, Integer> defenseByType = new EnumMap<>(ArmorItem.Type.class);
        defenseByType.put(ArmorItem.Type.BODY, this.defense);
        return new ArmorMaterial(defenseByType, this.enchantmentValue, SoundEvents.ARMOR_EQUIP_WOLF, this.repairIngredient,
                List.of(new ArmorMaterial.Layer(this.materialId)), this.toughness, this.knockbackResistance);
    }

    Item.Properties itemProperties() {
        Item.Properties properties = new Item.Properties().durability(ArmorItem.Type.BODY.getDurability(this.durabilityFactor));
        return this == NETHERITE ? properties.fireResistant() : properties;
    }
}
