package io.github.emberbocor.wolfgearexpanded.armor;

import io.github.emberbocor.wolfgearexpanded.WolfGearExpanded;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.AnimalArmorItem;
import net.minecraft.world.item.ArmorMaterial;

/**
 * Wolf armor of one tier, without a dye overlay. Vanilla builds every canine armor texture from the
 * material's namespace alone ({@code <namespace>:textures/entity/wolf/wolf_armor.png}), so each tier
 * names its own texture for the vanilla wolf armor layer.
 */
public final class WolfArmorItem extends AnimalArmorItem {
    private final WolfArmorTier tier;
    private final ResourceLocation texture;

    public WolfArmorItem(WolfArmorTier tier, Holder<ArmorMaterial> material, Properties properties) {
        super(material, BodyType.CANINE, false, properties);
        this.tier = tier;
        this.texture = WolfGearExpanded.id("textures/entity/wolf/" + tier.itemId().getPath() + ".png");
    }

    public WolfArmorTier tier() {
        return this.tier;
    }

    @Override
    public ResourceLocation getTexture() {
        return this.texture;
    }
}
