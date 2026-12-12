package com.jeff.explodeondie.neoforge.client;

import com.jeff.explodeondie.ExplodeOnDie;
import com.jeff.explodeondie.neoforge.ExplodeOnDieNeoforge;
import com.jeff.explodeondie.rendering.*;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(value=ExplodeOnDie.MOD_ID, dist = Dist.CLIENT)
public class ExplodeOnDieNeoforgeClient {
    public ExplodeOnDieNeoforgeClient(IEventBus bus) {
        bus.addListener(this::registerRenderers);
        bus.addListener(this::registerModelLayers);
    }

    void registerModelLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(RightArmRenderer.RIGHT_ARM_LOCATION, RightArmModel::createBodyLayer);
        event.registerLayerDefinition(LeftArmRenderer.LEFT_ARM_LOCATION, LeftArmModel::createBodyLayer);
        event.registerLayerDefinition(RightLegRenderer.RIGHT_LEG_LOCATION, RightLegModel::createBodyLayer);
        event.registerLayerDefinition(LeftLegRenderer.LEFT_LEG_LOCATION, LeftLegModel::createBodyLayer);
        event.registerLayerDefinition(HeadRenderer.HEAD_LOCATION, HeadModel::createBodyLayer);
    }

    void registerRenderers(RegisterEvent event) {
        if (event.getRegistry().equals(BuiltInClientRegistries.ENTITY_RENDERER)) {
            EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExplodeOnDieNeoforge.RIGHT_ARM.get(), RightArmRenderer::new);
            EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExplodeOnDieNeoforge.LEFT_ARM.get(), LeftArmRenderer::new);
            EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExplodeOnDieNeoforge.RIGHT_LEG.get(), RightLegRenderer::new);
            EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExplodeOnDieNeoforge.LEFT_LEG.get(), LeftLegRenderer::new);
            EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExplodeOnDieNeoforge.HEAD.get(), HeadRenderer::new);
        }
    }
}
