package com.jeff.explodeondie.rendering;

import com.jeff.explodeondie.Head;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

import static com.jeff.explodeondie.ExplodeOnDie.MOD_ID;

public class HeadRenderer extends PlayerBodyPartRenderer<HeadModel, Head> {

    public static final ModelLayerLocation HEAD_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(MOD_ID, "head"), "main");

    public HeadRenderer(EntityRendererProvider.Context context) {
        super(context, new HeadModel(context.bakeLayer(HEAD_LOCATION)));
    }
}
