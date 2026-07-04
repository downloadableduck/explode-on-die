package com.jeff.explodeondie.neoforge.mixin;

import com.jeff.explodeondie.*;
import com.jeff.explodeondie.neoforge.ExplodeOnDieNeoforge;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.ResolvableProfile;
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

            //level.explode(player, player, player.position().getX(), player, player.position().getY(), player, player.position().getZ(), 15F, Level.ExplosionInteraction.MOB);
            //level.addParticle(ParticleTypes.LARGE_SMOKE, player, player.position().getZ(), player, player.position().getY(), player, player.position().getZ(), 1, 5, 5);

            RightArm rightArm = new RightArm(ExplodeOnDieNeoforge.RIGHT_ARM.get(), level, Minecraft.getInstance().playerSkinRenderCache().createLookup(ResolvableProfile.createUnresolved(((Player) (Object) this).getPlainTextName())).get().playerSkin(), player, player.position());
            LeftArm leftArm = new LeftArm(ExplodeOnDieNeoforge.LEFT_ARM.get(), level, Minecraft.getInstance().playerSkinRenderCache().createLookup(ResolvableProfile.createUnresolved(((Player) (Object) this).getPlainTextName())).get().playerSkin(), player, player.position());
            RightLeg rightLeg = new RightLeg(ExplodeOnDieNeoforge.RIGHT_LEG.get(), level, Minecraft.getInstance().playerSkinRenderCache().createLookup(ResolvableProfile.createUnresolved(((Player) (Object) this).getPlainTextName())).get().playerSkin(), player, player.position());
            LeftLeg leftLeg = new LeftLeg(ExplodeOnDieNeoforge.LEFT_LEG.get(), level, Minecraft.getInstance().playerSkinRenderCache().createLookup(ResolvableProfile.createUnresolved(((Player) (Object) this).getPlainTextName())).get().playerSkin(), player, player.position());
            Head head = new Head(ExplodeOnDieNeoforge.HEAD.get(), level, Minecraft.getInstance().playerSkinRenderCache().createLookup(ResolvableProfile.createUnresolved(((Player) (Object) this).getPlainTextName())).get().playerSkin(), player, player.position());

            level.addEntity(rightArm);
            level.addEntity(leftArm);
            level.addEntity(rightLeg);
            level.addEntity(leftLeg);
            level.addEntity(head);
        }

        if (ticksPassed % 20 == 0) {
            hasSpawnedEntities = false;
        }
    }
}