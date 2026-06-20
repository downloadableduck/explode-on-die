package com.jeff.explodeondie.rendering;

import com.jeff.explodeondie.RightArm;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

import static com.jeff.explodeondie.ExplodeOnDie.MOD_ID;

public class RightArmRenderer extends PlayerBodyPartRenderer<RightArmModel, RightArm> {

    public static final ModelLayerLocation RIGHT_ARM_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(MOD_ID, "right_arm"), "main");

    public RightArmRenderer(EntityRendererProvider.Context context) {
        super(context, new RightArmModel(context.bakeLayer(RIGHT_ARM_LOCATION)));
    }
}
