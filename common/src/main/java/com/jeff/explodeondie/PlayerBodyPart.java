package com.jeff.explodeondie;

import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public abstract class PlayerBodyPart extends LivingEntity {

    Player player;
    boolean hasLaunched = false;
    int hasBeenOnGroundFor = 0;
    private PlayerSkin skin = Minecraft.getInstance().playerSkinRenderCache().createLookup(ResolvableProfile.createUnresolved("downloadableduck")).get().playerSkin();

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

    public Player getPlayer() {
        return this.player;
    }

    public PlayerSkin getPlayerSkin() {
        return this.skin;
    }

    /**
     * must be set when the mob is created
     */
    public void setPlayerSkin(PlayerSkin skin) {
        this.skin = skin;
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

    /**
     * Custom method required for making the mob work on servers.
     * <p> Calls: It's super method, if the level is not client-sided.
     */
    @Override
    public void onSyncedDataUpdated(@NotNull EntityDataAccessor<?> key) {
        if (!this.level().isClientSide()) {
            super.onSyncedDataUpdated(key);
        }
    }

    /**
     * IMPORTANT: Allows the entity to exist on servers, if only in the {@code ClientLevel}.
     * Never, under any circumstances, remove this method.
     */
    @Override
    public @NotNull Packet<@NotNull ClientGamePacketListener> getAddEntityPacket(@NotNull ServerEntity serverEntity) {
        if (this.level().isClientSide()) {
            return new ClientboundAddEntityPacket(this, serverEntity);
        } else {
            return super.getAddEntityPacket(serverEntity);
        }
    }
}
