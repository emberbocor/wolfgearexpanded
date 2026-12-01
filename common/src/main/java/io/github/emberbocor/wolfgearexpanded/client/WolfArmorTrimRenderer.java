package io.github.emberbocor.wolfgearexpanded.client;

import com.mojang.blaze3d.vertex.PoseStack;

import io.github.emberbocor.wolfgearexpanded.armor.WolfArmorItem;
import io.github.emberbocor.wolfgearexpanded.armor.WolfArmorTrims;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.WolfModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.armortrim.ArmorTrim;

/** Renders the trim of a wolf armor tier from the vanilla armor trims atlas, as HumanoidArmorLayer#renderTrim does. */
public final class WolfArmorTrimRenderer {
    private WolfArmorTrimRenderer() {
    }

    public static void render(WolfModel<Wolf> model, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, ItemStack armor) {
        ArmorTrim trim = armor.get(DataComponents.TRIM);
        if (trim == null || !(armor.getItem() instanceof WolfArmorItem item)) {
            return;
        }
        TextureAtlas atlas = Minecraft.getInstance().getModelManager().getAtlas(Sheets.ARMOR_TRIMS_SHEET);
        for (ResourceLocation name : WolfArmorTrims.spriteCandidates(trim, item.tier())) {
            TextureAtlasSprite sprite = atlas.getSprite(name);
            if (!sprite.contents().name().equals(MissingTextureAtlasSprite.getLocation())) {
                // Same depth state as the armor (entityCutoutNoCull), so the cracks and the glint still match it.
                model.renderToBuffer(poseStack, sprite.wrap(bufferSource.getBuffer(RenderType.entityCutoutNoCull(Sheets.ARMOR_TRIMS_SHEET))),
                        packedLight, OverlayTexture.NO_OVERLAY);
                return;
            }
        }
    }
}
