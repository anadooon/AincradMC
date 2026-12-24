package com.anadooon.aincrad.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class SkillSlashParticle extends SingleQuadParticle {
    protected SkillSlashParticle(ClientLevel level, double x, double y, double z,
                                 double xd, double yd, double zd, SpriteSet sprites) {
        super(level, x, y, z, xd, yd, zd, sprites.first());
        this.lifetime = 10 + this.random.nextInt(6);
        this.gravity = 0.0f;
        this.quadSize = 0.28f + this.random.nextFloat() * 0.14f;
        this.rCol = 0.22f;
        this.gCol = 0.74f;
        this.bCol = 0.97f;
        this.alpha = 0.95f;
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
            return new SkillSlashParticle(level, x, y, z, xd, yd, zd, sprites);
        }
    }
}
