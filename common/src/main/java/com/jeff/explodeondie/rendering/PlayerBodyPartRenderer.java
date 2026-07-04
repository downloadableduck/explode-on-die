package com.jeff.explodeondie.rendering;

import com.jeff.explodeondie.PlayerBodyPart;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;

public abstract class PlayerBodyPartRenderer<T extends EntityModel<PlayerBodyPartRenderState>, U extends PlayerBodyPart> extends LivingEntityRenderer<U, PlayerBodyPartRenderState, T> {
    public PlayerBodyPartRenderer(EntityRendererProvider.Context context, T model) {
        super(context, model, 0f);
        this.addLayer(new PlayerBodyPartArmorLayer<>(this, model, context.getEquipmentRenderer()));
    }

    @Override
    public Identifier getTextureLocation(PlayerBodyPartRenderState state) {
        return state.skin.body().id();
    }

    @Override
    public PlayerBodyPartRenderState createRenderState() {
        return new PlayerBodyPartRenderState();
    }

    @Override
    public void extractRenderState(U bodyPart, PlayerBodyPartRenderState state, float f) {
        super.extractRenderState(bodyPart, state, f);
        Player player = bodyPart.getPlayer();
        state.player = player;
        state.skin = bodyPart.getPlayerSkin();
        state.headEquipment = player.getItemBySlot(EquipmentSlot.HEAD);
        state.chestEquipment = player.getItemBySlot(EquipmentSlot.CHEST);
        state.legsEquipment = player.getItemBySlot(EquipmentSlot.LEGS);
        state.feetEquipment = player.getItemBySlot(EquipmentSlot.FEET);
    }

    @Override
    public boolean shouldShowName(U entity, double d) {
        return false;
    }
}
