package com.jeff.explodeondie.neoforge.mixin;

import com.jeff.explodeondie.*;
import com.jeff.explodeondie.neoforge.ExplodeOnDieNeoforge;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public class ClientLevelMixin {

    @Inject(at = @At("HEAD"), method = "removeEntity")
    private void onEntityRemove(int id, Entity.RemovalReason reason, CallbackInfo ci) {
        Entity entity = Minecraft.getInstance().level.getEntity(id);
        if (entity instanceof Player player) {
            if (ExplodeOnDie.isSinglePlayer(player)) return;
            this.explodeOnDie(Minecraft.getInstance().level, player, player.position());
        }
    }
    @Unique
    private void explodeOnDie(ClientLevel level, Player player, Vec3 vec3) {
        for (int i = 0; i < 20; i++) {
            level.addParticle(ParticleTypes.EXPLOSION,
                    vec3.x() + (Math.random() - 0.5),
                    vec3.y() + Math.random(),
                    vec3.z() + (Math.random() - 0.5),
                    3, 3, 3);
        }

        PlayerSkin skin = Minecraft.getInstance().playerSkinRenderCache()
                .createLookup(ResolvableProfile.createUnresolved(player.getGameProfile().name()))
                .get().playerSkin();

        level.addEntity(new Head(ExplodeOnDieNeoforge.HEAD.get(), level, skin, player, vec3));
        level.addEntity(new RightArm(ExplodeOnDieNeoforge.RIGHT_ARM.get(), level, skin, player, vec3));
        level.addEntity(new LeftArm(ExplodeOnDieNeoforge.LEFT_ARM.get(), level, skin, player, vec3));
        level.addEntity(new RightLeg(ExplodeOnDieNeoforge.RIGHT_LEG.get(), level, skin, player, vec3));
        level.addEntity(new LeftLeg(ExplodeOnDieNeoforge.LEFT_LEG.get(), level, skin, player, vec3));
    }
}
