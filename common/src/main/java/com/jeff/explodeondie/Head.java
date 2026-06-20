package com.jeff.explodeondie;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class Head extends PlayerBodyPart {

    private boolean hasLaunched = false;

    public Head(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    public Head(EntityType<? extends LivingEntity> type, Level level, PlayerSkin skin, Player player) {
        super(type, level, skin, player);
        Vec3 vec3 = player.position();
        this.setPos(vec3.x - 0.25, vec3.y + 1.5, vec3.z - 0.25);
        Vec3 deltaMovement = player.getDeltaMovement();
        this.setDeltaMovement(deltaMovement.x + 1, deltaMovement.y + 1, deltaMovement.z + 1);
        this.setId(2147483646);
    }

    @Override
    public HumanoidArm getMainArm() {
        return HumanoidArm.LEFT;
    }

    @Override
    public void tick() {
        super.tick();

        if (!hasLaunched) {
            double launchX = (Math.random() - 0.5) * 0.5;
            double launchY = 0.8;
            double launchZ = (Math.random() - 0.5) * 0.5;

            this.setDeltaMovement(launchX, launchY, launchZ);
            hasLaunched = true;
        }

        Vec3 movement = this.getDeltaMovement();
        this.move(MoverType.SELF, movement);

        double gravity = 0.06;
        double drag = 0.98;

        double x = movement.x * drag;
        double y = (movement.y - gravity) * drag;
        double z = movement.z * drag;

        this.setDeltaMovement(x, y, z);

        if (this.onGround()) {
            this.discard();
        }
    }
}
