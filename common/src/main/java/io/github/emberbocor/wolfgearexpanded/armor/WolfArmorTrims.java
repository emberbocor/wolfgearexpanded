package io.github.emberbocor.wolfgearexpanded.armor;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import io.github.emberbocor.wolfgearexpanded.WolfGearExpanded;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.armortrim.ArmorTrim;
import net.minecraft.world.item.armortrim.TrimMaterial;

/**
 * Sprite names of trims on wolf armor tiers, in the vanilla armor trims atlas. Wolf pattern textures live at
 * wolfgearexpanded:trims/wolf/<pattern namespace>/<pattern path>, and the atlas adds one sprite per palette
 * ("_iron", "_iron_darker", ...), as vanilla does for trims/models/armor/<pattern>.
 */
public final class WolfArmorTrims {
    private static final ResourceLocation GENERIC = WolfGearExpanded.id("trims/wolf/generic");

    private WolfArmorTrims() {
    }

    /** First the wolf texture of the pattern, then the generic pattern, both in the trim material's palette. */
    public static List<ResourceLocation> spriteCandidates(ArmorTrim trim, WolfArmorTier tier) {
        String palette = paletteSuffix(trim.material(), tier.trimArmorMaterial());
        ResourceLocation asset = trim.pattern().value().assetId();
        ResourceLocation pattern = WolfGearExpanded.id("trims/wolf/" + asset.getNamespace() + "/" + asset.getPath());
        return List.of(pattern.withSuffix("_" + palette), GENERIC.withSuffix("_" + palette));
    }

    /** As vanilla ArmorTrim#getColorPaletteSuffix, with the tier's equivalent player armor material. */
    private static String paletteSuffix(Holder<TrimMaterial> material, @Nullable Holder<ArmorMaterial> armorMaterial) {
        String override = armorMaterial == null ? null : material.value().overrideArmorMaterials().get(armorMaterial);
        return override != null ? override : material.value().assetName();
    }
}
