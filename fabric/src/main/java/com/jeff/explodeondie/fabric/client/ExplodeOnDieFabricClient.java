package com.jeff.explodeondie.fabric.client;

import com.jeff.explodeondie.fabric.ExplodeOnDieFabric;
import com.jeff.explodeondie.rendering.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;

public final class ExplodeOnDieFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExplodeOnDieFabric.RIGHT_ARM, RightArmRenderer::new);
        ModelLayerRegistry.registerModelLayer(RightArmRenderer.RIGHT_ARM_LOCATION, RightArmModel::createBodyLayer);

        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExplodeOnDieFabric.LEFT_ARM, LeftArmRenderer::new);
        ModelLayerRegistry.registerModelLayer(LeftArmRenderer.LEFT_ARM_LOCATION, LeftArmModel::createBodyLayer);

        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExplodeOnDieFabric.RIGHT_LEG, RightLegRenderer::new);
        ModelLayerRegistry.registerModelLayer(RightLegRenderer.RIGHT_LEG_LOCATION, RightLegModel::createBodyLayer);

        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExplodeOnDieFabric.LEFT_LEG, LeftLegRenderer::new);
        ModelLayerRegistry.registerModelLayer(LeftLegRenderer.LEFT_LEG_LOCATION, LeftLegModel::createBodyLayer);

        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExplodeOnDieFabric.HEAD, HeadRenderer::new);
        ModelLayerRegistry.registerModelLayer(HeadRenderer.HEAD_LOCATION, HeadModel::createBodyLayer);
    }
}
