package io.github.emberbocor.wolfgearexpanded.client;

import java.util.Map;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.EquipmentAssetManager;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Crackiness;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;

/**
 * The crack overlay of wolf armor, drawn after the armor. Vanilla 1.21.11 submits the cracks at order 0 while
 * EquipmentLayerRenderer submits the armor from order 1 on (one order per layer, glint and trim), so the armor covers
 * the cracks. Here they get the order after the last one the armor can use.
 */
public final class WolfArmorCracks {
    private WolfArmorCracks() {
    }

    public static void submit(PoseStack poseStack, SubmitNodeCollector nodeCollector, int packedLight, ItemStack armor, Model<WolfRenderState> model,
            WolfRenderState state, EquipmentAssetManager assets, Map<Crackiness.Level, Identifier> textures) {
        Crackiness.Level level = Crackiness.WOLF_ARMOR.byDamage(armor);
        Equippable equippable = armor.get(DataComponents.EQUIPPABLE);
        if (level == Crackiness.Level.NONE || equippable == null || equippable.assetId().isEmpty()) {
            return;
        }
        int layers = assets.get(equippable.assetId().get()).getLayers(EquipmentClientInfo.LayerType.WOLF_BODY).size();
        // Armor orders: 1 to layers, plus at most one glint and one trim.
        nodeCollector.order(layers + 3).submitModel(model, state, poseStack, RenderTypes.armorTranslucent(textures.get(level)), packedLight,
                OverlayTexture.NO_OVERLAY, state.outlineColor, null);
    }
}
