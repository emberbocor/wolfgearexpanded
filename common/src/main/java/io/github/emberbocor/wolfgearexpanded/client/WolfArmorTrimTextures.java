package io.github.emberbocor.wolfgearexpanded.client;

import io.github.emberbocor.wolfgearexpanded.WolfGearExpanded;
import io.github.emberbocor.wolfgearexpanded.armor.WolfArmorTier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.client.resources.palette.Palette;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.item.equipment.trim.ArmorTrim;
import net.minecraft.world.item.equipment.trim.TrimPattern;

/** Selects the wolf pattern used by the vanilla paletted equipment renderer. */
public final class WolfArmorTrimTextures {
    private static final Identifier GENERIC = WolfGearExpanded.id("generic");

    private WolfArmorTrimTextures() {
    }

    /** Only the renderer's copy gets a wolf pattern asset. The stored trim and tooltip keep the original pattern. */
    public static ItemStack forRendering(ItemStack armor) {
        ArmorTrim trim = armor.get(DataComponents.TRIM);
        Equippable equippable = armor.get(DataComponents.EQUIPPABLE);
        WolfArmorTier tier = equippable == null ? null : equippable.assetId().map(WolfArmorTier::byAsset).orElse(null);
        if (trim == null || tier == null) {
            return armor;
        }

        ResourceManager resources = Minecraft.getInstance().getResourceManager();
        ItemStack renderedArmor = armor.copy();
        if (resources.getResource(Palette.ID_CONVERTER.idToFile(trim.material().value().paletteId())).isEmpty()) {
            renderedArmor.remove(DataComponents.TRIM);
            return renderedArmor;
        }

        TrimPattern pattern = trim.pattern().value();
        Identifier assetId = pattern.assetId();
        Identifier wolfPattern = WolfGearExpanded.id(assetId.getNamespace() + "/" + assetId.getPath());
        if (!hasTexture(resources, wolfPattern)) {
            if (!hasTexture(resources, GENERIC)) {
                renderedArmor.remove(DataComponents.TRIM);
                return renderedArmor;
            }
            wolfPattern = GENERIC;
        }
        TrimPattern renderedPattern = new TrimPattern(wolfPattern, pattern.description(), pattern.decal());
        renderedArmor.set(DataComponents.TRIM, new ArmorTrim(trim.material(), Holder.direct(renderedPattern)));
        return renderedArmor;
    }

    private static boolean hasTexture(ResourceManager resources, Identifier asset) {
        Identifier texture = asset.withPath(path -> "textures/" + EquipmentClientInfo.LayerType.WOLF_BODY.trimAssetPrefix() + "/" + path + ".png");
        return resources.getResource(texture).isPresent();
    }
}
