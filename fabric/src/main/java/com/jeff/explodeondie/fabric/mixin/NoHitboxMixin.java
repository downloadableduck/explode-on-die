package com.jeff.explodeondie.fabric.mixin;

import com.jeff.explodeondie.PlayerBodyPart;
import net.minecraft.client.renderer.debug.EntityHitboxDebugRenderer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityHitboxDebugRenderer.class)
public class NoHitboxMixin {
    @Inject(at = @At("HEAD"), method = "showHitboxes", cancellable = true)
    private void removeHitboxes(Entity entity, float partialTicks, boolean isServerEntity, CallbackInfo ci) {
        if (entity instanceof PlayerBodyPart) {
            ci.cancel();
        }
    }
}
