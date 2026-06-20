package com.jeff.explodeondie.rendering;

import com.jeff.explodeondie.RightLeg;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

import static com.jeff.explodeondie.ExplodeOnDie.MOD_ID;

public class RightLegRenderer extends PlayerBodyPartRenderer<RightLegModel, RightLeg> {

    public static final ModelLayerLocation RIGHT_LEG_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(MOD_ID, "right_leg"), "main");

    public RightLegRenderer(EntityRendererProvider.Context context) {
        super(context, new RightLegModel(context.bakeLayer(RIGHT_LEG_LOCATION)));
    }
}
