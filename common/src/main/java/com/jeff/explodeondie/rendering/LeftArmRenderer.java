package com.jeff.explodeondie.rendering;

import com.jeff.explodeondie.LeftArm;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

import static com.jeff.explodeondie.ExplodeOnDie.MOD_ID;

public class LeftArmRenderer extends PlayerBodyPartRenderer<LeftArmModel, LeftArm> {

    public static final ModelLayerLocation LEFT_ARM_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath(MOD_ID, "left_arm"), "main");

    public LeftArmRenderer(EntityRendererProvider.Context context) {
        super(context, new LeftArmModel(context.bakeLayer(LEFT_ARM_LOCATION)));
    }
}
