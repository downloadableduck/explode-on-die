package com.jeff.explodeondie;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.Level;

public abstract class PlayerBodyPart extends LivingEntity {

    private PlayerSkin skin = Minecraft.getInstance().playerSkinRenderCache().createLookup(ResolvableProfile.createUnresolved("downloadableduck")).get().playerSkin();
    Player player;
    boolean hasLaunched = false;
    int hasBeenOnGroundFor = 0;

    public PlayerBodyPart(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    public PlayerBodyPart(EntityType<? extends LivingEntity> type, Level level, PlayerSkin skin, Player player) {
        this(type, level);
        this.skin = skin;
        this.setXRot(player.getXRot());
        this.setYRot(player.getYRot());
        this.setYHeadRot(player.getYHeadRot());
        this.yBodyRot = player.yBodyRot;
        this.yRotO = player.getYRot();
        this.xRotO = player.getXRot();
        this.player = player;
        this.hurtMarked = true;
        this.setCustomNameVisible(false);
        this.setCustomName(null);
    }

    /**must be set when the mob is created*/
    public void setPlayerSkin(PlayerSkin skin) {
        this.skin = skin;
    }

    public PlayerSkin getPlayerSkin() {
        return this.skin;
    }

    @Override
    public boolean shouldShowName() {
        return false;
    }

    @Override
    public boolean hasCustomName() {
        return false;
    }

    @Override
    public boolean isCustomNameVisible() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.onGround()) {
            this.hasBeenOnGroundFor++;
        }
        if (this.hasBeenOnGroundFor >= 30) {
            this.discard();
            this.hasBeenOnGroundFor = 0;
        }
    }
}
