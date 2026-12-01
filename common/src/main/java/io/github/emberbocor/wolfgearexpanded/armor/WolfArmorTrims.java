package io.github.emberbocor.wolfgearexpanded.armor;

import java.util.List;

import io.github.emberbocor.wolfgearexpanded.WolfGearExpanded;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.equipment.trim.ArmorTrim;

/**
 * Sprite names of trims on wolf armor tiers, in the vanilla armor trims atlas. Wolf pattern textures live at
 * wolfgearexpanded:trims/wolf/<pattern namespace>/<pattern path>, and the atlas adds one sprite per palette
 * ("_iron", "_iron_darker", ...), as vanilla does for trims/entity/humanoid/<pattern>.
 */
public final class WolfArmorTrims {
    private static final Identifier GENERIC = WolfGearExpanded.id("trims/wolf/generic");

    private WolfArmorTrims() {
    }

    /**
     * First the wolf texture of the pattern, then the generic pattern, both in the trim material's palette for the
     * tier's equivalent player armor (the vanilla darker rule).
     */
    public static List<Identifier> spriteCandidates(ArmorTrim trim, WolfArmorTier tier) {
        String palette = trim.material().value().assets().assetId(tier.trimArmorAsset()).suffix();
        Identifier asset = trim.pattern().value().assetId();
        Identifier pattern = WolfGearExpanded.id("trims/wolf/" + asset.getNamespace() + "/" + asset.getPath());
        return List.of(pattern.withSuffix("_" + palette), GENERIC.withSuffix("_" + palette));
    }
}
