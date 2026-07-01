package com.jeff.explodeondie.fabric;

import com.jeff.explodeondie.*;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import static com.jeff.explodeondie.ExplodeOnDie.MOD_ID;

public final class ExplodeOnDieFabric implements ModInitializer {

    private static final ResourceKey<@NotNull EntityType<?>> RIGHT_ARM_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "right_arm"));
    public static final EntityType<@NotNull RightArm> RIGHT_ARM = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(MOD_ID, "right_arm"),
            EntityType.Builder.of((EntityType<RightArm> type, Level level) -> new RightArm(type, level), MobCategory.AMBIENT)
                    .noSummon()
                    .sized(0.35f, 0.8f)
                    .eyeHeight(0.6f)
                    .build(RIGHT_ARM_KEY)
    );

    private static final ResourceKey<@NotNull EntityType<?>> LEFT_ARM_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "left_arm"));
    public static final EntityType<@NotNull LeftArm> LEFT_ARM = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(MOD_ID, "left_arm"),
            EntityType.Builder.of((EntityType<LeftArm> type, Level level) -> new LeftArm(type, level), MobCategory.AMBIENT)
                    .noSummon()
                    .sized(0.35f, 0.8f)
                    .eyeHeight(0.6f)
                    .build(LEFT_ARM_KEY)
    );

    private static final ResourceKey<@NotNull EntityType<?>> RIGHT_LEG_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "right_leg"));
    public static final EntityType<@NotNull RightLeg> RIGHT_LEG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(MOD_ID, "right_leg"),
            EntityType.Builder.of((EntityType<RightLeg> type, Level level) -> new RightLeg(type, level), MobCategory.AMBIENT)
                    .noSummon()
                    .sized(0.35f, 0.8f)
                    .eyeHeight(0.6f)
                    .build(RIGHT_LEG_KEY)
    );

    private static final ResourceKey<@NotNull EntityType<?>> LEFT_LEG_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "left_leg"));
    public static final EntityType<@NotNull LeftLeg> LEFT_LEG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(MOD_ID, "left_leg"),
            EntityType.Builder.of((EntityType<LeftLeg> type, Level level) -> new LeftLeg(type, level), MobCategory.AMBIENT)
                    .noSummon()
                    .sized(0.35f, 0.8f)
                    .eyeHeight(0.6f)
                    .build(LEFT_LEG_KEY)
    );

    private static final ResourceKey<@NotNull EntityType<?>> HEAD_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "head"));
    public static final EntityType<@NotNull Head> HEAD = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(MOD_ID, "head"),
            EntityType.Builder.of((EntityType<Head> type, Level level) -> new Head(type, level), MobCategory.AMBIENT)
                    .noSummon()
                    .sized(0.5f, 0.5f)
                    .eyeHeight(0.5f)
                    .build(HEAD_KEY)
    );



    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(RIGHT_ARM, RightArm.createLivingAttributes().build());
        FabricDefaultAttributeRegistry.register(LEFT_ARM, LeftArm.createLivingAttributes().build());
        FabricDefaultAttributeRegistry.register(RIGHT_LEG, RightLeg.createLivingAttributes().build());
        FabricDefaultAttributeRegistry.register(LEFT_LEG, LeftLeg.createLivingAttributes().build());
        FabricDefaultAttributeRegistry.register(HEAD, Head.createLivingAttributes().build());
        // This code runs as soon as Minecraft is in a mod-load-ready state.

        ClientCommandRegistrationCallback.EVENT.register(((commandDispatcher, commandBuildContext) -> commandDispatcher.register(LiteralArgumentBuilder.<FabricClientCommandSource>literal("test-explodeondie").executes((_) -> {
            Vec3 pos = Minecraft.getInstance().player.position();
            ClientLevel level = Minecraft.getInstance().level;
            Player player = Minecraft.getInstance().player;
            PlayerSkin skinLookup = Minecraft.getInstance().playerSkinRenderCache()
                    .createLookup(ResolvableProfile.createUnresolved(player.getGameProfile().name()))
                    .get().playerSkin();

            // Your custom limb entities
            level.addEntity(new RightArm(ExplodeOnDieFabric.RIGHT_ARM, level, skinLookup, player, pos));
            level.addEntity(new LeftArm(ExplodeOnDieFabric.LEFT_ARM, level, skinLookup, player, pos));
            level.addEntity(new RightLeg(ExplodeOnDieFabric.RIGHT_LEG, level, skinLookup, player, pos));
            level.addEntity(new LeftLeg(ExplodeOnDieFabric.LEFT_LEG, level, skinLookup, player, pos));
            level.addEntity(new Head(ExplodeOnDieFabric.HEAD, level, skinLookup, player, pos));
            return 1;
        }))));
        // However, some things (like resources) may still be uninitialized
    }
}
