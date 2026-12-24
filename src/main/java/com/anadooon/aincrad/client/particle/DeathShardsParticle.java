package com.anadooon.aincrad.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class DeathShardsParticle extends SingleQuadParticle {
    protected DeathShardsParticle(ClientLevel level, double x, double y, double z,
                                  double xd, double yd, double zd, SpriteSet sprites) {
        super(level, x, y, z, xd, yd, zd, sprites.first());
        this.lifetime = 25 + this.random.nextInt(15);
        this.gravity = -0.02f;
        this.quadSize = 0.12f + this.random.nextFloat() * 0.08f;
        boolean white = this.random.nextBoolean();
        this.rCol = white ? 0.95f : 0.22f;
        this.gCol = white ? 0.97f : 0.74f;
        this.bCol = white ? 1.0f : 0.97f;
        this.alpha = 0.9f;
    }

    @Override
    public void tick() {
        super.tick();
        this.alpha = Math.max(0.0f, 1.0f - (float) this.age / (float) this.lifetime);
    }

    @Override
    protected Layer getLayer() {
        return Layer.TRANSLUCENT;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level,
                                       double x, double y, double z,
                                       double xd, double yd, double zd, RandomSource random) {
            return new DeathShardsParticle(level, x, y, z, xd, yd, zd, sprites);
        }
    }
}
