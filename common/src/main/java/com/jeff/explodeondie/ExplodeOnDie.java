package com.jeff.explodeondie;

import net.minecraft.world.entity.player.Player;

public final class ExplodeOnDie {
    public static final String MOD_ID = "explode_on_die";

    public static void init() {
        // Write common init code here.
    }

    public static boolean isSinglePlayer(Player player) {
        return player.level().isClientSide() && player.level().getServer() != null && player.level().getServer().isSingleplayer();
    }
}
