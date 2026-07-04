package com.jeff.explodeondie.neoforge.mixin;

import com.jeff.explodeondie.*;
import com.jeff.explodeondie.neoforge.ExplodeOnDieNeoforge;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class MakePlayerGoBoomOnHypixelMixin {

    @Unique
    public double xo;
    public double yo;
    public double zo;

    @Inject(at = @At("HEAD"), method = "tick")
    private void doTheThing(CallbackInfo ci) {

        Player player = (Player) (Object) this;

        if (ExplodeOnDie.isSinglePlayer(player)) return;

        //if (player.level().getServer() == null && player.level().getServer().isSingleplayer()) return;

        if (this.xo == 0 && this.yo == 0 && this.zo == 0) {
            this.xo = player.getX();
            this.yo = player.getY();
            this.zo = player.getZ();
        }

        //if (player.level() != null || (!player.level().getServer().isSingleplayer() || !player.level().getServer().getLocalIp().contains("hypixel.net"))) return;

        double dx = player.getX() - xo;
        double dy = player.getY() - yo;
        double dz = player.getZ() - zo;
        double distanceSquared = (dx * dx) + (dy * dy) + (dz * dz);

        if (distanceSquared >= 100) {
            Vec3 deathPos = new Vec3(xo, yo, zo);
            ClientLevel level = (ClientLevel) player.level();

            this.explodeOnDie(level, player, deathPos);
        }

        xo = player.getX();
        yo = player.getY();
        zo = player.getZ();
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