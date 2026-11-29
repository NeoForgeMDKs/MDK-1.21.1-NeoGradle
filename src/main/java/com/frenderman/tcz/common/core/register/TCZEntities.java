package com.frenderman.tcz.common.core.register;

import com.frenderman.tcz.common.core.TheComfortZone;
import com.frenderman.tcz.common.entity.RideableDummyEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TCZEntities {

    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, TheComfortZone.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<RideableDummyEntity>> RIDEABLE_DUMMY_ENTITY = register(
            "rideable_dummy",
            EntityType.Builder.<RideableDummyEntity>of(RideableDummyEntity::new, MobCategory.MISC)
                    .sized(0.4F, 0.1F)
                    .noSummon()
                    .setShouldReceiveVelocityUpdates(false)
    );

    private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String name, EntityType.Builder<T> builder) {
        return ENTITIES.register(name, () -> builder.build(name));
    }
}
