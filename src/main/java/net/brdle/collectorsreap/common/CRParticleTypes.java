package net.brdle.collectorsreap.common;

import net.brdle.collectorsreap.CollectorsReap;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class CRParticleTypes {
	public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, CollectorsReap.MODID);

	public static final DeferredHolder<net.minecraft.core.particles.ParticleType<?>, SimpleParticleType> ACID = PARTICLE_TYPES.register("acid", () -> new SimpleParticleType(true));
	public static final DeferredHolder<net.minecraft.core.particles.ParticleType<?>, SimpleParticleType> SHOCKWAVE = PARTICLE_TYPES.register("shockwave", () -> new SimpleParticleType(true));
	public static final DeferredHolder<net.minecraft.core.particles.ParticleType<?>, SimpleParticleType> SURGE = PARTICLE_TYPES.register("surge", () -> new SimpleParticleType(true));

	public static void create(IEventBus bus) {
		PARTICLE_TYPES.register(bus);
	}
}