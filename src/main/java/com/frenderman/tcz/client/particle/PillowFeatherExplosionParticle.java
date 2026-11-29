package com.frenderman.tcz.client.particle;

import com.frenderman.tcz.common.core.register.TCZParticles;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.core.particles.SimpleParticleType;

public class PillowFeatherExplosionParticle extends NoRenderParticle {

    private int timeSinceStart;

    private final double xSpeed;
    private final double ySpeed;
    private final double zSpeed;

    private PillowFeatherExplosionParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
        super(level, x, y, z, 0.0D, 0.0D, 0.0D);
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
        this.zSpeed = zSpeed;
    }

    @Override
    public void tick() {
        for (int i = 0; i < 15; ++i) {
            double xSpeed = this.xSpeed != 0.0D ? this.zSpeed : (random.nextGaussian() * 10.0D);
            double ySpeed = this.ySpeed != 0.0D ? this.ySpeed : (random.nextGaussian() * 10.0D);
            double zSpeed = this.zSpeed != 0.0D ? this.zSpeed : (random.nextGaussian() * 10.0D);
            level.addParticle(TCZParticles.PILLOW_FEATHER.get(), x, y, z, xSpeed, ySpeed, zSpeed);
        }
        ++timeSinceStart;
        if (timeSinceStart >= 5) {
            remove();
        }
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new PillowFeatherExplosionParticle(level, x, y, z, xSpeed, ySpeed, zSpeed);
        }
    }
}
