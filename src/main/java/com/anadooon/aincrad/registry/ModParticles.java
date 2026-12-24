package com.anadooon.aincrad.registry;

import com.anadooon.aincrad.AincradMod;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(Registries.PARTICLE_TYPE, AincradMod.MOD_ID);

    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> DEATH_SHARDS =
            PARTICLE_TYPES.register("death_shards", () -> new SimpleParticleType(false));

    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> SKILL_SLASH =
            PARTICLE_TYPES.register("skill_slash", () -> new SimpleParticleType(false));

    private ModParticles() {
    }
}
