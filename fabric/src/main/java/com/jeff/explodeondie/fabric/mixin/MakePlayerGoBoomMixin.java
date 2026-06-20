package com.jeff.explodeondie.fabric.mixin;

import com.jeff.explodeondie.*;
import com.jeff.explodeondie.fabric.ExplodeOnDieFabric;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class MakePlayerGoBoomMixin {

    @Unique
    private boolean hasSpawnedEntities = false;

    @Unique
    private int ticksPassed = 0;

    @Inject(at = @At("HEAD"), method = "tick")
    private void addRightArm(CallbackInfo ci) {
        ClientLevel level = Minecraft.getInstance().level;
        Player player = (Player) (Object) this;

        ticksPassed++;

        if (player.isDeadOrDying() && (player.deathTime == 0) && !hasSpawnedEntities) {

            hasSpawnedEntities = true;

            level.explode(player, player.getX(), player.getY(), player.getZ(), 15F, Level.ExplosionInteraction.MOB);
            level.addParticle(ParticleTypes.LARGE_SMOKE, player.getZ(), player.getY(), player.getZ(), 1, 5, 5);

            Minecraft.getInstance().execute(() -> {
                RightArm rightArm = new RightArm(ExplodeOnDieFabric.RIGHT_ARM, level, Minecraft.getInstance().playerSkinRenderCache().createLookup(ResolvableProfile.createUnresolved(((Player) (Object) this).getPlainTextName())).get().playerSkin(), player);
                LeftArm leftArm = new LeftArm(ExplodeOnDieFabric.LEFT_ARM, level, Minecraft.getInstance().playerSkinRenderCache().createLookup(ResolvableProfile.createUnresolved(((Player) (Object) this).getPlainTextName())).get().playerSkin(), player);
                RightLeg rightLeg = new RightLeg(ExplodeOnDieFabric.RIGHT_LEG, level, Minecraft.getInstance().playerSkinRenderCache().createLookup(ResolvableProfile.createUnresolved(((Player) (Object) this).getPlainTextName())).get().playerSkin(), player);
                LeftLeg leftLeg = new LeftLeg(ExplodeOnDieFabric.LEFT_LEG, level, Minecraft.getInstance().playerSkinRenderCache().createLookup(ResolvableProfile.createUnresolved(((Player) (Object) this).getPlainTextName())).get().playerSkin(), player);
                Head head = new Head(ExplodeOnDieFabric.HEAD, level, Minecraft.getInstance().playerSkinRenderCache().createLookup(ResolvableProfile.createUnresolved(((Player) (Object) this).getPlainTextName())).get().playerSkin(), player);

                level.addEntity(rightArm);
                level.addEntity(leftArm);
                level.addEntity(rightLeg);
                level.addEntity(leftLeg);
                level.addEntity(head);
            });
        }

        if (ticksPassed % 20 == 0) {
            hasSpawnedEntities = false;
        }
    }
}
