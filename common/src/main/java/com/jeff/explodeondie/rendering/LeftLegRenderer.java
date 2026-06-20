package com.jeff.explodeondie.rendering;

import com.jeff.explodeondie.LeftLeg;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

import static com.jeff.explodeondie.ExplodeOnDie.MOD_ID;

public class LeftLegRenderer extends PlayerBodyPartRenderer<LeftLegModel, LeftLeg> {

    public static final ModelLayerLocation LEFT_LEG_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(MOD_ID, "left_leg"), "main");

    public LeftLegRenderer(EntityRendererProvider.Context context) {
        super(context, new LeftLegModel(context.bakeLayer(LEFT_LEG_LOCATION)));
    }
}
