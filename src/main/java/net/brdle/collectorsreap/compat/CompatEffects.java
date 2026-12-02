package net.brdle.collectorsreap.compat;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import vectorwing.farmersdelight.common.registry.ModEffects;

public class CompatEffects {
	public static net.minecraft.core.Holder<MobEffect> getCaffeinated() {
		return Modid.FR.effect("caffeinated", MobEffects.CONFUSION);
	}

	public static net.minecraft.core.Holder<MobEffect> getSpitting() {
		return Modid.AT.effect("spitting", MobEffects.CONFUSION);
	}

	public static net.minecraft.core.Holder<MobEffect> getPersistence() {
		return Modid.AT.effect("persistence", MobEffects.CONFUSION);
	}

	public static net.minecraft.core.Holder<MobEffect> getRelief() {
		return Modid.AT.effect("relief", MobEffects.CONFUSION);
	}

	public static net.minecraft.core.Holder<MobEffect> getStuffed() {
		return Modid.SEAS.effect("stuffed", MobEffects.CONFUSION);
	}

	public static net.minecraft.core.Holder<MobEffect> getThornResistance() {
		return Modid.SEAS.effect("thorn_resistance", MobEffects.FIRE_RESISTANCE);
	}

	public static net.minecraft.core.Holder<MobEffect> getRooted() {
		return Modid.SEAS.effect("rooted", MobEffects.DAMAGE_RESISTANCE);
	}

	public static net.minecraft.core.Holder<MobEffect> getVitality() {
		return Modid.RF.effect("vitality", MobEffects.DIG_SPEED);
	}

	public static net.minecraft.core.Holder<MobEffect> getTenacity() {
		return Modid.RF.effect("tenacity", MobEffects.DAMAGE_RESISTANCE);
	}

	public static net.minecraft.core.Holder<MobEffect> getMaturity() {
		return Modid.RF.effect("maturity", getCaffeinated());
	}

	public static net.minecraft.core.Holder<MobEffect> getTipsy() {
		return Modid.BC.effect("tipsy", getCaffeinated());
	}

	public static net.minecraft.core.Holder<MobEffect> getIntoxication() {
		return Modid.BC.effect("intoxication", getCaffeinated());
	}

	public static net.minecraft.core.Holder<MobEffect> getRaging() {
		return Modid.BC.effect("raging", getCaffeinated());
	}

	public static net.minecraft.core.Holder<MobEffect> getSweetHeart() {
		return Modid.BC.effect("sweet_heart", getCaffeinated());
	}

	public static net.minecraft.core.Holder<MobEffect> getTracer() {
		return Modid.COS.effect("tracer", MobEffects.GLOWING);
	}

	public static net.minecraft.core.Holder<MobEffect> getExuberant() {
		return Modid.COS.effect("exuberant", ModEffects.COMFORT);
	}

	public static net.minecraft.core.Holder<MobEffect> getCarotene() {
		return Modid.COS.effect("carotene", MobEffects.NIGHT_VISION);
	}

	public static net.minecraft.core.Holder<MobEffect> getSpite() {
		return Modid.SOB.effect("spite", MobEffects.FIRE_RESISTANCE);
	}

	public static net.minecraft.core.Holder<MobEffect> getToughness() {
		return Modid.SOB.effect("toughness", MobEffects.DAMAGE_RESISTANCE);
	}

	public static net.minecraft.core.Holder<MobEffect> getReach() {
		return Modid.SOB.effect("reach", MobEffects.DAMAGE_BOOST);
	}

	public static net.minecraft.core.Holder<MobEffect> getPeace() {
		return Modid.NIRV.effect("peace", MobEffects.GLOWING);
	}

	public static net.minecraft.core.Holder<MobEffect> getFrostResistance() {
		return Modid.WS.effect("frost_resistance", MobEffects.FIRE_RESISTANCE);
	}
}