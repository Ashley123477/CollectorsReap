package net.brdle.collectorsreap.compat.abnormals;

import net.brdle.collectorsreap.compat.Modid;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;

public class NeapolitanCompat {
	public static SoundEvent getIceCreamEatSound() {
		// TODO: NeapolitanUtils.ICE_CREAM_EAT once Neapolitan is on 26.1
		return SoundEvents.GENERIC_EAT.value();
	}

	public static net.minecraft.core.Holder<MobEffect> getAgility() {
		return Modid.N.effect("agility", MobEffects.NAUSEA);
	}

	public static net.minecraft.core.Holder<MobEffect> getVanillaScent() {
		return Modid.N.effect("vanilla_scent", MobEffects.NAUSEA);
	}

	public static net.minecraft.core.Holder<MobEffect> getSugarRush() {
		return Modid.N.effect("sugar_rush", MobEffects.SPEED);
	}

	public static net.minecraft.core.Holder<MobEffect> getBerserking() {
		return Modid.N.effect("berserking", MobEffects.NAUSEA);
	}

	public static net.minecraft.core.Holder<MobEffect> getHarmony() {
		return Modid.N.effect("harmony", MobEffects.NAUSEA);
	}
}