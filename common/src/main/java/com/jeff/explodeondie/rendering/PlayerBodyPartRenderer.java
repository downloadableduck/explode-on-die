package com.jeff.explodeondie.rendering;

import com.jeff.explodeondie.PlayerBodyPart;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.ResolvableProfile;

public abstract class PlayerBodyPartRenderer<T extends EntityModel<PlayerBodyPartRenderState>, U extends PlayerBodyPart> extends LivingEntityRenderer<U, PlayerBodyPartRenderState, T> {
    public PlayerBodyPartRenderer(EntityRendererProvider.Context context, T model) {
        super(context, model, 0f);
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
    public void extractRenderState(U player, PlayerBodyPartRenderState state, float f) {
        super.extractRenderState(player, state, f);
        state.skin = player.getPlayerSkin();//Minecraft.getInstance().playerSkinRenderCache().createLookup(ResolvableProfile.createUnresolved(player.getPlainTextName())).get().playerSkin();
    }

    @Override
    public boolean shouldShowName(U entity, double d) {
        return false;
    }
}
