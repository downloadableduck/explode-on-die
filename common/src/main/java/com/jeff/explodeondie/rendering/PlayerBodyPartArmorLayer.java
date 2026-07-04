package com.jeff.explodeondie.rendering;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;

public class PlayerBodyPartArmorLayer<T extends EntityModel<PlayerBodyPartRenderState>> extends RenderLayer<PlayerBodyPartRenderState, T> {

    private final EntityModel<PlayerBodyPartRenderState> model;
    private final EquipmentLayerRenderer equipmentRenderer;

    public PlayerBodyPartArmorLayer(RenderLayerParent<PlayerBodyPartRenderState, T> renderer, EntityModel<PlayerBodyPartRenderState> model, EquipmentLayerRenderer equipmentLayerRenderer) {
        super(renderer);
        this.model = model;
        this.equipmentRenderer = equipmentLayerRenderer;
    }

    public void submit(final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final PlayerBodyPartRenderState state, final float yRot, final float xRot) {
        this.renderArmorPiece(poseStack, submitNodeCollector, state.chestEquipment, EquipmentSlot.CHEST, lightCoords, state);
        this.renderArmorPiece(poseStack, submitNodeCollector, state.legsEquipment, EquipmentSlot.LEGS, lightCoords, state);
        this.renderArmorPiece(poseStack, submitNodeCollector, state.feetEquipment, EquipmentSlot.FEET, lightCoords, state);
        this.renderArmorPiece(poseStack, submitNodeCollector, state.headEquipment, EquipmentSlot.HEAD, lightCoords, state);
    }

    private void renderArmorPiece(final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final ItemStack itemStack, final EquipmentSlot slot, final int lightCoords, final PlayerBodyPartRenderState state) {
        Equippable equippable = itemStack.get(DataComponents.EQUIPPABLE);
        if (equippable != null) {
            EntityModel<PlayerBodyPartRenderState> model = this.model;
            EquipmentClientInfo.LayerType layerType = EquipmentClientInfo.LayerType.HUMANOID;
            if (equippable.assetId().isPresent()) {
                this.equipmentRenderer.renderLayers(layerType, equippable.assetId().get(), model, state, itemStack, poseStack, submitNodeCollector, lightCoords, state.outlineColor);
            }
        }
    }
}
