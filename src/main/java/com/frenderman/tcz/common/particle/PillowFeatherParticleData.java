package com.frenderman.tcz.common.particle;

import com.frenderman.tcz.common.core.register.TCZParticles;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public class PillowFeatherParticleData implements ParticleOptions {

    public static final MapCodec<PillowFeatherParticleData> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                    Codec.DOUBLE.fieldOf("falldist").forGetter(PillowFeatherParticleData::getFallDistance)
            ).apply(instance, PillowFeatherParticleData::new)
    );

    public static final StreamCodec<ByteBuf, PillowFeatherParticleData> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.DOUBLE,
            PillowFeatherParticleData::getFallDistance,
            PillowFeatherParticleData::new
    );

    private final double fallDistance;

    public PillowFeatherParticleData(double fallDistance) {
        this.fallDistance = fallDistance;
    }

    @Override
    public ParticleType<?> getType() {
        return TCZParticles.PILLOW_FEATHER_IMPACT.get();
    }

    public double getFallDistance() {
        return this.fallDistance;
    }
}
