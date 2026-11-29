package com.frenderman.tcz.common.core.register;

import com.frenderman.tcz.common.core.TheComfortZone;
import com.frenderman.tcz.common.particle.PillowFeatherParticleData;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class TCZParticles {

    public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(Registries.PARTICLE_TYPE, TheComfortZone.MODID);

    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> PILLOW_FEATHER = registerBasic("pillow_feather", true);
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> PILLOW_FEATHER_POOF = registerBasic("pillow_feather_poof", true);
    public static final DeferredHolder<ParticleType<?>, ParticleType<PillowFeatherParticleData>> PILLOW_FEATHER_IMPACT = register("pillow_feather_impact", ParticleTypes.PillowFeatherParticleType::new);

    private static DeferredHolder<ParticleType<?>, SimpleParticleType> registerBasic(String name, boolean alwaysShow) {
        return PARTICLES.register(name, () -> new SimpleParticleType(alwaysShow));
    }

    private static <T extends ParticleOptions> DeferredHolder<ParticleType<?>, ParticleType<T>> register(String name, Supplier<ParticleType<T>> particleTypeSupplier) {
        return PARTICLES.register(name, particleTypeSupplier);
    }

    /**
     * Inner class containing our custom
     * particle types.
     */
    public static class ParticleTypes {

        public static class PillowFeatherParticleType extends ParticleType<PillowFeatherParticleData> {

            public PillowFeatherParticleType() {
                super(false);
            }

            @Override
            public MapCodec<PillowFeatherParticleData> codec() {
                return PillowFeatherParticleData.CODEC;
            }

            @Override
            public StreamCodec<? super RegistryFriendlyByteBuf, PillowFeatherParticleData> streamCodec() {
                return PillowFeatherParticleData.STREAM_CODEC;
            }
        }
    }
}
