package net.brdle.collectorsreap.common.effect;

import net.brdle.collectorsreap.CollectorsReap;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class CREffects {
	public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, CollectorsReap.MODID);

	public static final DeferredHolder<net.minecraft.world.effect.MobEffect, MobEffect> CORROSION = EFFECTS.register("corrosion",
		CorrosionEffect::new);
	public static final DeferredHolder<net.minecraft.world.effect.MobEffect, MobEffect> VOLATILITY = EFFECTS.register("volatility",
		VolatilityEffect::new);
	public static final DeferredHolder<net.minecraft.world.effect.MobEffect, MobEffect> SURGE = EFFECTS.register("surge",
		SurgeEffect::new);
	public static final DeferredHolder<net.minecraft.world.effect.MobEffect, MobEffect> REBOUND = EFFECTS.register("rebound",
		ReboundEffect::new);

	public static void create(IEventBus bus) {
		EFFECTS.register(bus);
	}
}