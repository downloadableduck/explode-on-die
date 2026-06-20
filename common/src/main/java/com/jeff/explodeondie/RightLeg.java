package com.jeff.explodeondie;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class RightLeg extends PlayerBodyPart {
    public RightLeg(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    public RightLeg(EntityType<? extends LivingEntity> type, Level level, PlayerSkin skin, Player player) {
        super(type, level, skin, player);
        Vec3 vec3 = player.position();
        this.setPos(vec3.x - (0.1 / 16), vec3.y, vec3.z - 0.125);
        this.setId(2147483642);
    }

    @Override
    public HumanoidArm getMainArm() {
        return HumanoidArm.RIGHT;
    }

    @Override
    public void tick() {
        super.tick();

        if (!hasLaunched) {
            double launchX = 0.4 - (Math.random() * 0.3);
            double launchY = 0.6 + (Math.random() * 0.3);
            double launchZ = -0.4 + (Math.random() * 0.4);

            this.setDeltaMovement(launchX, launchY, launchZ);
            hasLaunched = true;
        }

        Vec3 movement = this.getDeltaMovement();
        this.move(MoverType.SELF, movement);

        double gravity = 0.06;
        double drag = 0.98;

        double newX = movement.x * drag;
        double newY = (movement.y - gravity) * drag;
        double newZ = movement.z * drag;

        this.setDeltaMovement(newX, newY, newZ);

        if (this.onGround()) {
            this.discard();
        }
    }
}
