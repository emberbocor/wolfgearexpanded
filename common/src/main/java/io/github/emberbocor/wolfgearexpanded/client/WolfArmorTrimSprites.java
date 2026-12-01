package io.github.emberbocor.wolfgearexpanded.client;

import org.jetbrains.annotations.Nullable;

import io.github.emberbocor.wolfgearexpanded.armor.WolfArmorTier;
import io.github.emberbocor.wolfgearexpanded.armor.WolfArmorTrims;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.core.component.DataComponents;
import net.minecraft.data.AtlasIds;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.item.equipment.trim.ArmorTrim;

/** Which armor trims atlas sprite a trim on a wolf armor tier uses: the wolf pattern, else the generic pattern, else none. */
public final class WolfArmorTrimSprites {
    private WolfArmorTrimSprites() {
    }

    /** The tier drawn on this equipment layer, or null for anything vanilla draws itself. */
    @Nullable
    public static WolfArmorTier tier(EquipmentClientInfo.LayerType layerType, ResourceKey<EquipmentAsset> assetId) {
        return layerType == EquipmentClientInfo.LayerType.WOLF_BODY ? WolfArmorTier.byAsset(assetId) : null;
    }

    /** The armor to draw on the wolf: without its trim when the trim has no texture for this tier. */
    public static ItemStack withoutUntexturedTrim(ItemStack armor) {
        ArmorTrim trim = armor.get(DataComponents.TRIM);
        Equippable equippable = armor.get(DataComponents.EQUIPPABLE);
        WolfArmorTier tier = equippable == null ? null : equippable.assetId().map(WolfArmorTier::byAsset).orElse(null);
        if (trim == null || tier == null || sprite(trim, tier) != null) {
            return armor;
        }
        ItemStack copy = armor.copy();
        copy.remove(DataComponents.TRIM);
        return copy;
    }

    /** The first candidate the atlas has, or null when the trim has no texture for wolf armor. */
    @Nullable
    public static Identifier sprite(ArmorTrim trim, WolfArmorTier tier) {
        TextureAtlas atlas = Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(AtlasIds.ARMOR_TRIMS);
        for (Identifier candidate : WolfArmorTrims.spriteCandidates(trim, tier)) {
            if (atlas.getSprite(candidate) != atlas.missingSprite()) {
                return candidate;
            }
        }
        return null;
    }
}
