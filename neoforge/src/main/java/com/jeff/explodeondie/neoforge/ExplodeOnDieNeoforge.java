package com.jeff.explodeondie.neoforge;

import com.jeff.explodeondie.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import static com.jeff.explodeondie.ExplodeOnDie.MOD_ID;

@Mod(value=MOD_ID)
public final class ExplodeOnDieNeoforge {
    public static final DeferredRegister<@NotNull EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, MOD_ID);

    private static ResourceKey<@NotNull EntityType<?>> createResourceKey(String path) {
        return ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, path));
    }
    public ExplodeOnDieNeoforge(IEventBus bus) {
        // Run our common setup.
        ENTITY_TYPES.register(bus);
        bus.addListener(this::init);
        ExplodeOnDie.init();
    }

    public static final DeferredHolder<@NotNull EntityType<?>, @NotNull EntityType<RightArm>> RIGHT_ARM =
            ENTITY_TYPES.register("right_arm", () ->
                    EntityType.Builder.of((EntityType<RightArm> type, Level level) -> new RightArm(type, level)
                            , MobCategory.AMBIENT)
                            .noSummon()
                            .sized(0.35f, 0.8f)
                            .eyeHeight(0.6f)
                            .build(createResourceKey("right_arm"))
            );

    public static final DeferredHolder<@NotNull EntityType<?>, @NotNull EntityType<LeftArm>> LEFT_ARM =
            ENTITY_TYPES.register("left_arm", () ->
                    EntityType.Builder.of((EntityType<LeftArm> type, Level level) -> new LeftArm(type, level)
                                    , MobCategory.AMBIENT)
                            .noSummon()
                            .sized(0.35f, 0.8f)
                            .eyeHeight(0.6f)
                            .build(createResourceKey("left_arm"))
            );

    public static final DeferredHolder<@NotNull EntityType<?>, @NotNull EntityType<RightLeg>> RIGHT_LEG =
            ENTITY_TYPES.register("right_leg", () ->
                    EntityType.Builder.of((EntityType<RightLeg> type, Level level) -> new RightLeg(type, level)
                                    , MobCategory.AMBIENT)
                            .noSummon()
                            .sized(0.35f, 0.8f)
                            .eyeHeight(0.6f)
                            .build(createResourceKey("right_leg"))
            );

    public static final DeferredHolder<@NotNull EntityType<?>, @NotNull EntityType<LeftLeg>> LEFT_LEG =
            ENTITY_TYPES.register("left_leg", () ->
                    EntityType.Builder.of((EntityType<LeftLeg> type, Level level) -> new LeftLeg(type, level)
                                    , MobCategory.AMBIENT)
                            .noSummon()
                            .sized(0.35f, 0.8f)
                            .eyeHeight(0.6f)
                            .build(createResourceKey("left_leg"))
            );

    public static final DeferredHolder<@NotNull EntityType<?>, @NotNull EntityType<Head>> HEAD =
            ENTITY_TYPES.register("head", () ->
                    EntityType.Builder.of((EntityType<Head> type, Level level) -> new Head(type, level)
                                    , MobCategory.AMBIENT)
                            .noSummon()
                            .sized(0.35f, 0.8f)
                            .eyeHeight(0.6f)
                            .build(createResourceKey("head"))
            );

    private void init(EntityAttributeCreationEvent event) {
        event.put(RIGHT_ARM.get(), RightArm.createLivingAttributes().build());
        event.put(LEFT_ARM.get(), LeftArm.createLivingAttributes().build());
        event.put(RIGHT_LEG.get(), RightLeg.createLivingAttributes().build());
        event.put(LEFT_LEG.get(), LeftLeg.createLivingAttributes().build());
        event.put(HEAD.get(), Head.createLivingAttributes().build());
    }
}
