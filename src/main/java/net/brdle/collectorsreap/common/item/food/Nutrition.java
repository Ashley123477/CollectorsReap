package net.brdle.collectorsreap.common.item.food;

import net.brdle.collectorsreap.common.effect.CREffects;
import net.brdle.collectorsreap.common.effect.SurgeEffect;
import net.brdle.collectorsreap.common.registry.CRRegistries;
import net.brdle.collectorsreap.compat.CompatEffects;
import net.brdle.collectorsreap.compat.Modid;
import net.brdle.collectorsreap.compat.abnormals.BuzzierBeesCompat;
import net.brdle.collectorsreap.compat.abnormals.NeapolitanCompat;
import net.brdle.collectorsreap.compat.mynethersdelight.MNDCompat;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import vectorwing.farmersdelight.common.registry.ModEffects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;

public class Nutrition {
	public static final Food LUCUMA = Food.builder()
		.nutrition(2).saturationModifier(0.1F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 1200, 0), 1F).build();
	public static final Food GILDED_LUCUMA = Food.builder()
		.nutrition(4).saturationModifier(1.25F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 3600, 3), 1F).build();
	public static final Food LUCUMA_BREAD = Food.builder()
		.nutrition(7).saturationModifier(0.45F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 1600, 0), 1F).build();
	public static final Food LUCUMA_PUDDING = Food.builder()
		.nutrition(8).saturationModifier(0.65F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 1200, 1), 1F).build();
	public static final Food LUCUMA_GAZPACHO = Food.builder()
		.nutrition(8).saturationModifier(0.7F)
		.effect(() -> new MobEffectInstance(ModEffects.COMFORT, 6000, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 2400, 0), 1F).build();
	public static final Food LUCUMA_GAZPACHO_CUP = Food.builder()
		.nutrition(4).saturationModifier(0.35F)
		.effect(() -> new MobEffectInstance(ModEffects.COMFORT, 3000, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 1200, 0), 1F).build();
	public static final Food PINK_DRAGON_FRUIT = Food.builder()
		.nutrition(3).saturationModifier(0.2F)
		.effect(() -> new MobEffectInstance(
			CREffects.SURGE,
			400,
			0,
			false,
			false,
			true
		), 1F).build();
	public static final Food DRIED_PINK_DRAGON_FRUIT = Food.builder()
		.nutrition(6).saturationModifier(0.4F)
		.effect(() -> new MobEffectInstance(
			CREffects.SURGE,
			800,
			0,
			false,
			false,
			true
		), 1F).build();
	public static final Food PINK_NOODLES = Food.builder()
		.nutrition(12).saturationModifier(0.9F)
		.effect(() -> new MobEffectInstance(
			CREffects.SURGE,
			800,
			0,
			false,
			false,
			true
		), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food DRAGON_STEW = Food.builder()
		.nutrition(8).saturationModifier(1.1F)
		.effect(() -> new MobEffectInstance(
			CREffects.SURGE,
			800,
			0,
			false,
			false,
			true
		), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food DRAGON_STEW_CUP = Food.builder()
		.nutrition(4).saturationModifier(0.55F)
		.effect(() -> new MobEffectInstance(
			CREffects.SURGE,
			400,
			0,
			false,
			false,
			true
		), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 1800, 0), 1F).build();
	public static final Food TROPICAL_SHAVED_ICE = Food.builder()
		.nutrition(15).saturationModifier(0.6F)
		.effect(() -> new MobEffectInstance(MobEffects.SLOWNESS, 300, 4, false, true, true), 1F)
		.effect(() -> new MobEffectInstance(
			CREffects.SURGE,
			800,
			0,
			false,
			false,
			true
		), 1F).build();
	public static final Food PANETTONE_SLICE = Food.builder()
		.nutrition(8).saturationModifier(0.75F)
		.fast()
		.build();
	public static final Food LIME = Food.builder()
		.nutrition(2).saturationModifier(0.2F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 200, 0), 1F).build();
	public static final Food LIME_SLICE = Food.builder()
		.nutrition(1).saturationModifier(0.2F).fast()
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 100, 0), 1F).build();
	public static final Food LIME_PIE_SLICE = Food.builder()
		.nutrition(3).saturationModifier(0.2F)
		.fast()
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 300, 1), 1F).build();
	public static final Food LIME_POPSICLE = Food.builder()
		.nutrition(3).saturationModifier(0.2F)
		.fast()
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 600, 0), 1F).build();
	public static final Food LIME_COOKIE = Food.builder()
		.nutrition(3).saturationModifier(0.2F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 100, 0), 1F).build();
	public static final Food HONEY_LIME_CHICKEN = Food.builder()
		.nutrition(14).saturationModifier(0.75F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 1200, 0), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food MEDITERRANEAN_SALMON = Food.builder()
		.nutrition(14).saturationModifier(0.75F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food SALMON_TARTARE = Food.builder()
		.nutrition(7).saturationModifier(0.65F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 600, 0), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food POTATO_FRITTERS = Food.builder()
		.nutrition(7).saturationModifier(1F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 600, 0), 1F).build();
	public static final Food CANDIED_LIME = Food.builder()
		.nutrition(3).saturationModifier(1.1F).fast()
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 400, 0), 1F).build();
	public static final Food COD_CEVICHE = Food.builder()
		.nutrition(9).saturationModifier(0.7F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food POMEGRANATE_SLICE = Food.builder()
		.nutrition(4).saturationModifier(0.5F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 200, 0), 1F).build();
	public static final Food STYGIAN_POMEGRANATE = Food.builder()
		.nutrition(10).saturationModifier(0.4F).alwaysEdible()
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 400, 4), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 400, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.RESISTANCE, 400, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.WEAKNESS, 180, 1), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.SLOWNESS, 180, 1), 1F).build();
	public static final Food POMEGRANATE_SEEDS = Food.builder()
		.nutrition(2).saturationModifier(0.5F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 100, 0), 1F).build();
	public static final Food BAKED_PORTOBELLO_CAP = Food.builder()
		.nutrition(6).saturationModifier(0.75F).build();
	public static final Food STUFFED_PORTOBELLO_CAP = Food.builder()
		.nutrition(10).saturationModifier(0.8F).build();
	public static final Food PORTOBELLO_RICE_SOUP = Food.builder()
		.nutrition(14).saturationModifier(0.8F)
		.effect(() -> new MobEffectInstance(ModEffects.COMFORT, 3600, 0), 1F).build();
	public static final Food PORTOBELLO_RICE_SOUP_CUP = Food.builder()
		.nutrition(7).saturationModifier(0.4F)
		.effect(() -> new MobEffectInstance(ModEffects.COMFORT, 1800, 0), 1F).build();
	public static final Food PORTOBELLO_RISOTTO = Food.builder()
		.nutrition(12).saturationModifier(0.85F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food PORTOBELLO_PASTA = Food.builder()
		.nutrition(13).saturationModifier(0.8F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food PORTOBELLO_WRAP = Food.builder()
		.nutrition(10).saturationModifier(0.8F).build();
	public static final Food PORTOBELLO_QUICHE_SLICE = Food.builder()
		.nutrition(4).saturationModifier(0.4F).build();
	public static final Food PORTOBELLO_BURGER = Food.builder().nutrition(12).saturationModifier(0.8F)
		.effect(() -> new MobEffectInstance(MobEffects.STRENGTH, 600, 0), 1F).build();
	public static final Food CRIMSON_CARROT_ROAST = Food.builder()
		.nutrition(6).saturationModifier(0.5F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 400, 0), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food POMEGRANATE_MUTTON = Food.builder()
		.nutrition(14).saturationModifier(0.75F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 1200, 0), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food POMEGRANATE_PORK = Food.builder()
		.nutrition(16).saturationModifier(0.8F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 1200, 0), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food POMEGRANATE_CHICKEN = Food.builder()
		.nutrition(14).saturationModifier(0.75F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 1200, 0), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food POMEGRANATE_CUSTARD = Food.builder()
		.nutrition(8).saturationModifier(0.65F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 400, 0), 1F).build();
	public static final Food GLAZED_STRIDER = Food.builder()
		.nutrition(10).saturationModifier(0.8F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 1200, 0), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food SPICY_GRENADINE_JELLY = Food.builder()
		.nutrition(7).saturationModifier(1.2F)
		.effect(() -> new MobEffectInstance(MNDCompat.getBeneficialPungent(), 1200, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1200, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 1200, 0), 1F).build();
	public static final Food POMEGRANATE_SMOOTHIE = Food.builder()
		.nutrition(3).saturationModifier(0.2F)
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 600, 0), 1F)
		.effect(() -> new MobEffectInstance(NeapolitanCompat.getAgility(), 600, 0), 1F).build();
	public static final Food LIMEADE = Food.builder()
		.alwaysEdible()
		.nutrition(3).saturationModifier(0.2F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 1200, 0), 1F).build();
	public static final Food STRONG_LIMEADE = Food.builder()
		.alwaysEdible()
		.nutrition(3).saturationModifier(0.2F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 1200, 1), 1F).build();
	public static final Food BERRY_LIMEADE = Food.builder()
		.alwaysEdible()
		.nutrition(5).saturationModifier(0.2F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 1200, 0), 1F).build();
	public static final Food PINK_LIMEADE = Food.builder()
		.alwaysEdible()
		.nutrition(5).saturationModifier(1F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 1200, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 1200, 0), 1F).build();
	public static final Food MINT_LIMEADE = Food.builder()
		.alwaysEdible()
		.nutrition(6).saturationModifier(0.35F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 1200, 0), 1F)
		.effect(() -> new MobEffectInstance(NeapolitanCompat.getBerserking(), 1200, 0), 1F).build();
	public static final Food DRAGONS_PASSION = Food.builder()
		.alwaysEdible()
		.nutrition(5).saturationModifier(1F)
		.effect(() -> new MobEffectInstance(
			CREffects.SURGE,
			800,
			0,
			false,
			false,
			true
		), 1F)
		.effect(() -> new MobEffectInstance(CompatEffects.getSpitting(), 800, 1), 1F).build();
	public static final Food LIME_GREEN_TEA = Food.builder()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(CompatEffects.getVitality(), 3600, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 1200, 0), 1F).build();
	public static final Food POMEGRANATE_BLACK_TEA = Food.builder()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(CompatEffects.getMaturity(), 600, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 1200, 0), 1F).build();
	public static final Food VERNAL_PURGE = Food.builder()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 400, 0), 1F).build();
	public static final Food STRONG_VERNAL_PURGE = Food.builder()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 200, 1), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 200, 0), 1F).build();
	public static final Food LIMBO_BREW = Food.builder()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(MobEffects.HUNGER, 600, 0), 1F).build();
	public static final Food STRONG_LIMBO_BREW = Food.builder()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(MobEffects.HUNGER, 600, 1), 1F).build();
	public static final Food SWEET_RECOVERY = Food.builder()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 1), 1F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 600, 2), 1F).build();
	public static final Food LONG_SWEET_RECOVERY = Food.builder()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 1200, 1), 1F).build();
	public static final Food STRONG_SWEET_RECOVERY = Food.builder()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 2), 1F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 300, 3), 1F).build();
	public static final Food DELUXE_SALAD = Food.builder()
		.nutrition(10).saturationModifier(0.75F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 600, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 600, 0), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 600, 0), 1F).build();
	public static final Food CREAM_CHEESE = Food.builder()
		.nutrition(4).saturationModifier(0.5F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 400, 1), 1F).build();
	public static final Food PRAWN_SPREAD = Food.builder()
		.nutrition(9).saturationModifier(0.85F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 400, 1), 1F).build();
	public static final Food CARBONARA_PASTA = Food.builder()
		.nutrition(14).saturationModifier(0.8F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 400, 1), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 6000, 0), 1F).build();
	public static final Food STUFFED_PASTA_SHELLS = Food.builder()
		.nutrition(12).saturationModifier(0.9F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 400, 1), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food BULLET_PEPPER_POPPER = Food.builder()
		.nutrition(8).saturationModifier(0.75F)
		.effect(() -> new MobEffectInstance(MNDCompat.getBeneficialPungent(), 400, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 400, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 400, 1), 1F).build();
	public static final Food CANNOLI = Food.builder()
		.nutrition(8).saturationModifier(1.25F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 600, 1), 1F).build();
	public static final Food LUCUMA_CANNOLI = Food.builder()
		.nutrition(8).saturationModifier(1.25F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 600, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 600, 1), 1F).build();
	public static final Food COFFEE_CANNOLI = Food.builder()
		.nutrition(8).saturationModifier(1.25F)
		.effect(() -> new MobEffectInstance(CompatEffects.getCaffeinated(), 400, 2), 1F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 600, 1), 1F).build();
	public static final Food CHOCOLATE_CANNOLI = Food.builder()
		.nutrition(8).saturationModifier(1.25F)
		.effect(() -> new MobEffectInstance(NeapolitanCompat.getSugarRush(), 600, 1), 1F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 600, 1), 1F).build();
	public static final Food MINT_CANNOLI = Food.builder()
		.nutrition(8).saturationModifier(1.25F)
		.effect(() -> new MobEffectInstance(NeapolitanCompat.getBerserking(), 400, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 600, 1), 1F).build();
	public static final Food STRAWBERRY_CANNOLI = Food.builder()
		.nutrition(8).saturationModifier(1.25F)
		.effect(() -> new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 600, 1), 1F).build();
	public static final Food VANILLA_CANNOLI = Food.builder()
		.nutrition(8).saturationModifier(1.25F)
		.effect(() -> new MobEffectInstance(NeapolitanCompat.getVanillaScent(), 200, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 600, 1), 1F).build();
	public static final Food STRAWBERRY_JAM_BUN = Food.builder()
		.nutrition(8).saturationModifier(0.55F)
		.effect(() -> new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 600, 0), 1F).build();
	public static final Food POMEGRANATE_BEAN_SALAD = Food.builder()
		.nutrition(8).saturationModifier(0.35F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 400, 0), 1F)
		.effect(() -> new MobEffectInstance(NeapolitanCompat.getHarmony(), 400, 0), 1F).build();
	public static final Food CHOCOLATE_ARILS = Food.builder()
		.nutrition(4).saturationModifier(0.25F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 200, 1), 1F)
		.effect(() -> new MobEffectInstance(NeapolitanCompat.getSugarRush(), 200, 1), 1F).build();
	public static final Food LIME_CAKE_SLICE = Food.builder()
		.nutrition(2).saturationModifier(0.1F)
		.fast()
		.effect(() -> new MobEffectInstance(MobEffects.SPEED, 400, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 300, 0), 1F)
		.build();
	public static final Food POMEGRANATE_CAKE_SLICE = Food.builder()
		.nutrition(2).saturationModifier(0.1F)
		.fast()
		.effect(() -> new MobEffectInstance(MobEffects.SPEED, 400, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 300, 0), 1F)
		.build();
	public static final Food PINK_DRAGON_FRUIT_CAKE_SLICE = Food.builder()
		.nutrition(2).saturationModifier(0.1F)
		.fast()
		.effect(() -> new MobEffectInstance(MobEffects.SPEED, 400, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.SURGE, 300, 0), 1F)
		.build();
	public static final Food LUCUMA_CAKE_SLICE = Food.builder()
		.nutrition(2).saturationModifier(0.1F)
		.fast()
		.effect(() -> new MobEffectInstance(MobEffects.SPEED, 400, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 300, 0), 1F)
		.build();
	public static final Food LIME_ICE_CREAM = Food.builder()
		.nutrition(6).saturationModifier(0.3F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 1200, 1), 1F)
		.build();
	public static final Food POMEGRANATE_ICE_CREAM = Food.builder()
		.nutrition(6).saturationModifier(0.3F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 1600, 1), 1F)
		.build();
	public static final Food PINK_DRAGON_FRUIT_ICE_CREAM = Food.builder()
		.nutrition(6).saturationModifier(0.3F)
		.effect(() -> new MobEffectInstance(CREffects.SURGE, 1600, 0, false, false, true), 1F)
		.build();
	public static final Food LUCUMA_ICE_CREAM = Food.builder()
		.nutrition(6).saturationModifier(0.3F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 1600, 2), 1F)
		.build();
	public static final Food SUNNY_ICE_CREAM = Food.builder()
		.nutrition(12).saturationModifier(0.3F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 1600, 1), 1F)
		.effect(() -> new MobEffectInstance(NeapolitanCompat.getVanillaScent(), 200, 0), 1F)
		.build();
	public static final Food SUNNY_ICE_CREAM_SUNNY = Food.builder()
		.nutrition(12).saturationModifier(0.3F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 1600, 1), 1F)
		.effect(() -> new MobEffectInstance(BuzzierBeesCompat.getSunny(), 1600, 0), 1F)
		.effect(() -> new MobEffectInstance(NeapolitanCompat.getVanillaScent(), 200, 0), 1F)
		.build();
	public static final Food LIME_MILKSHAKE = Food.builder()
		.alwaysEdible()
		.nutrition(2).saturationModifier(1.5F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 600, 1), 1F)
		.build();
	public static final Food POMEGRANATE_MILKSHAKE = Food.builder()
		.alwaysEdible()
		.nutrition(2).saturationModifier(1.5F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 800, 1), 1F)
		.build();
	public static final Food PINK_DRAGON_FRUIT_MILKSHAKE = Food.builder()
		.alwaysEdible()
		.nutrition(2).saturationModifier(1.5F)
		.effect(() -> new MobEffectInstance(CREffects.SURGE, 800, 0, false, false, true), 1F)
		.build();
	public static final Food LUCUMA_MILKSHAKE = Food.builder()
		.alwaysEdible()
		.nutrition(2).saturationModifier(1.5F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 1600, 0), 1F)
		.build();
	public static final Food DEIFIC_BLOOD = Food.builder()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(CompatEffects.getTipsy(), 2400, 2), 1F)
		.effect(() -> new MobEffectInstance(CompatEffects.getIntoxication(), 1800, 1), 1F)
		.effect(() -> new MobEffectInstance(CompatEffects.getRaging(), 2400, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.STRENGTH, 1800, 0), 1F)
		.effect(() -> new MobEffectInstance(CREffects.VOLATILITY, 2400, 4), 1F)
		.build();
	public static final Food HERMITS_SOUR = Food.builder()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(CompatEffects.getTipsy(), 2400, 1), 1F)
		.effect(() -> new MobEffectInstance(CompatEffects.getIntoxication(), 1800, 0), 1F)
		.effect(() -> new MobEffectInstance(CompatEffects.getSweetHeart(), 2400, 1), 1F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 2400, 4), 1F)
		.build();
	public static final Food ROSE_MOON = Food.builder()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(CompatEffects.getTipsy(), 3600, 2), 1F)
		.effect(() -> new MobEffectInstance(CompatEffects.getIntoxication(), 3000, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, 1800, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.CONDUIT_POWER, 1800, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 1800, 0), 1F)
		.build();
	public static final Food REANIMATORS_GARDEN = Food.builder()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(CompatEffects.getTipsy(), 3600, 2), 1F)
		.effect(() -> new MobEffectInstance(CompatEffects.getIntoxication(), 2400, 0), 1F)
		.effect(() -> new MobEffectInstance(CompatEffects.getSweetHeart(), 2400, 4), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 2400, 3), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.SPEED, 2400, 2), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.HASTE, 2400, 2), 1F)
		.build();
	public static final Food HEAVENS_CREAM = Food.builder()
		.alwaysEdible()
		.effect(() -> new MobEffectInstance(CompatEffects.getTipsy(), 3600, 2), 1F)
		.effect(() -> new MobEffectInstance(CompatEffects.getIntoxication(), 2400, 0), 1F)
		.effect(() -> new MobEffectInstance(CompatEffects.getSweetHeart(), 2400, 2), 1F)
		.effect(() -> new MobEffectInstance(CREffects.REBOUND, 2400, 4), 1F)
		.build();

	public static final Food TIGER_PRAWN = Food.builder()
		.nutrition(2).saturationModifier(0.1F)
		.effect(() -> new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.75F).build();
	public static final Food COOKED_TIGER_PRAWN = Food.builder()
		.nutrition(5).saturationModifier(0.6F).build();
	public static final Food PRAWN_ROLL = Food.builder()
		.nutrition(7).saturationModifier(0.6F).build();
	public static final Food SALMON_WRAPPED_PRAWN = Food.builder()
		.nutrition(9).saturationModifier(0.9F).build();
	public static final Food PRAWN_PO_BOY = Food.builder()
		.nutrition(10).saturationModifier(0.85F).build();
	public static final Food PRAWN_STEW = Food.builder()
		.nutrition(10).saturationModifier(0.8F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food PRAWN_STEW_CUP = Food.builder()
		.nutrition(5).saturationModifier(0.4F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 1800, 0), 1F).build();
	public static final Food PRAWN_CEVICHE = Food.builder()
		.nutrition(9).saturationModifier(0.85F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food PRAWN_NOODLES = Food.builder()
		.nutrition(12).saturationModifier(0.9F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food UNI = Food.builder()
		.nutrition(5).saturationModifier(0.6F).build();
	public static final Food UNI_ROLL = Food.builder()
		.nutrition(7).saturationModifier(0.6F).build();
	public static final Food PLATINUM_BASS = Food.builder()
		.nutrition(3).saturationModifier(0.1F).build();
	public static final Food COOKED_PLATINUM_BASS = Food.builder()
		.nutrition(8).saturationModifier(0.85F).build();
	public static final Food PLATINUM_BASS_HEAD = Food.builder()
		.nutrition(2).saturationModifier(0.1F).build();
	public static final Food COOKED_PLATINUM_BASS_HEAD = Food.builder()
		.nutrition(4).saturationModifier(0.85F).build();
	public static final Food PLATINUM_BASS_SLICE = Food.builder()
		.nutrition(2).saturationModifier(0.1F).build();
	public static final Food COOKED_PLATINUM_BASS_SLICE = Food.builder()
		.nutrition(4).saturationModifier(0.85F).build();
	public static final Food PLATINUM_BASS_STEW = Food.builder()
		.nutrition(10).saturationModifier(1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food PLATINUM_BASS_STEW_CUP = Food.builder()
		.nutrition(5).saturationModifier(0.5F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 1800, 0), 1F).build();
	public static final Food FISH_MIX = Food.builder()
		.nutrition(8).saturationModifier(0.85F).build();
	public static final Food CHIEFTAIN_CLAW = Food.builder()
		.nutrition(5).saturationModifier(0.5F).build();
	public static final Food CHIEFTAIN_LEG = Food.builder()
		.nutrition(3).saturationModifier(0.75F).build();
	public static final Food CHIEFTAIN_CRAB_MEAT = Food.builder()
		.nutrition(2).saturationModifier(0.5F).build();
	public static final Food CRAB_MISO = Food.builder()
		.nutrition(9).saturationModifier(1F).build();
	public static final Food CRAB_NOODLES = Food.builder()
		.nutrition(13).saturationModifier(0.75F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food CRAB_LASAGNA = Food.builder()
		.nutrition(10).saturationModifier(0.85F)
		.effect(() -> new MobEffectInstance(CREffects.CORROSION, 400, 1), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 6000, 0), 1F).build();
	public static final Food BUTTERED_LEGS = Food.builder()
		.nutrition(10).saturationModifier(0.9F).build();
	public static final Food BIG_RICE_BALL = Food.builder()
		.nutrition(9).saturationModifier(0.9F).build();
	public static final Food LAND_AND_SEA_BURGER = Food.builder()
		.nutrition(12).saturationModifier(0.8F)
		.effect(() -> new MobEffectInstance(ModEffects.COMFORT, 3600, 0), 1F)
		.effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 200, 0), 1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 6000, 0), 1F).build();
	public static final Food CLAM_MEAT = Food.builder()
		.nutrition(3).saturationModifier(0.3F).build();
	public static final Food CLAM_ROLL = Food.builder()
		.nutrition(7).saturationModifier(0.5F).build();
	public static final Food CLAM_CHOWDER = Food.builder()
		.nutrition(8).saturationModifier(0.85F)
		.effect(() -> new MobEffectInstance(ModEffects.COMFORT, 3600, 0), 1F).build();
	public static final Food CLAM_PASTA = Food.builder()
		.nutrition(11).saturationModifier(0.85F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food CLAM_MEATBALL_STEW = Food.builder()
		.nutrition(10).saturationModifier(0.8F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 3600, 0), 1F).build();
	public static final Food CLAM_MEATBALL_STEW_CUP = Food.builder()
		.nutrition(5).saturationModifier(0.4F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 1800, 0), 1F).build();
	public static final Food SEA_WRAP = Food.builder()
		.nutrition(14).saturationModifier(1F)
		.effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT, 6000, 0), 1F).build();
	public static final Food SHIMMERING_APPLE = Food.builder()
		.alwaysEdible()
		.nutrition(8).saturationModifier(1.25F).build();

	// Gummies
	public static final Food STRAWBERRY_GUMMY = GUMMY(() ->
		new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 2));
	public static final Food LIME_GUMMY = GUMMY(() ->
		new MobEffectInstance(CREffects.CORROSION, 200, 2));
	public static final Food POMEGRANATE_GUMMY = GUMMY(() ->
		new MobEffectInstance(CREffects.VOLATILITY, 200, 2));
	public static final Food PINK_DRAGON_FRUIT_GUMMY = GUMMY(List.of(() ->
		new MobEffectInstance(CREffects.SURGE, 600, SurgeEffect.MAX_SURGE), () ->
		new MobEffectInstance(MobEffects.STRENGTH, 600, 0)));
	public static final Food LUCUMA_GUMMY = GUMMY(() ->
		new MobEffectInstance(CREffects.REBOUND, 600, 2));
	public static final Food MELON_GUMMY = GUMMY(List.of(() ->
		new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 0), () ->
		new MobEffectInstance(MobEffects.ABSORPTION, 200, 0)));
	public static final Food APPLE_GUMMY = GUMMY(() ->
		new MobEffectInstance(
			CompatEffects.getExuberant(),
			Modid.COS.loaded() ? 800 : 1800,
			Modid.COS.loaded() ? 3 : 0
		));
	public static final Food GLOW_BERRY_GUMMY = GUMMY(() ->
		new MobEffectInstance(
			CompatEffects.getTracer(),
			600,
			Modid.COS.loaded() ? 2 : 0
		));
	public static final Food CARROT_GUMMY = GUMMY(() ->
		new MobEffectInstance(MobEffects.NIGHT_VISION, 1200, 0));
	public static final Food BANANA_GUMMY = GUMMY(List.of(() ->
		new MobEffectInstance(NeapolitanCompat.getAgility(), 200, 0), () ->
		new MobEffectInstance(MobEffects.JUMP_BOOST, 200, 2)));
	public static final Food VANILLA_GUMMY = GUMMY(() ->
		new MobEffectInstance(NeapolitanCompat.getVanillaScent(), 400, 0));
	public static final Food CHOCOLATE_GUMMY = GUMMY(() ->
		new MobEffectInstance(NeapolitanCompat.getSugarRush(), 200, 4));
	public static final Food MINT_GUMMY = GUMMY(List.of(() ->
		new MobEffectInstance(NeapolitanCompat.getBerserking(), 800, 0), () ->
		new MobEffectInstance(MobEffects.STRENGTH, 800, 0)));
	public static final Food ADZUKI_GUMMY = GUMMY(() ->
		new MobEffectInstance(NeapolitanCompat.getHarmony(), 40, 2));
	public static final Food BULLET_PEPPER_GUMMY = GUMMY(List.of(() ->
		new MobEffectInstance(MNDCompat.getBeneficialPungent(), 600, 3), () ->
		new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 600, 0)));
	public static final Food WILD_BERRY_GUMMY = GUMMY(() ->
		new MobEffectInstance(CompatEffects.getFrostResistance(), 100, 2));
	public static final Food PUMPKIN_GUMMY = GUMMY(List.of(() ->
		new MobEffectInstance(CompatEffects.getStuffed(), 600, 0), () ->
		new MobEffectInstance(MobEffects.SATURATION, 200, 0)));
	public static final Food SWEET_BERRY_GUMMY = GUMMY(() ->
		new MobEffectInstance(CompatEffects.getThornResistance(), 1200, 0));
	public static final Food BEETROOT_GUMMY = GUMMY(() ->
		new MobEffectInstance(CompatEffects.getRooted(), 1200, 0));
	public static final Food ALOE_GUMMY = GUMMY(() ->
		new MobEffectInstance(CompatEffects.getRelief(), 200, 3));
	public static final Food PASSION_FRUIT_GUMMY = GUMMY(() ->
		new MobEffectInstance(CompatEffects.getSpitting(), 40, 3));
	public static final Food YUCCA_GUMMY = GUMMY(() ->
		new MobEffectInstance(CompatEffects.getPersistence(), 200, 3));
	public static final Food GREEN_TEA_GUMMY = GUMMY(() ->
		new MobEffectInstance(CompatEffects.getVitality(), 200, 2));
	public static final Food YELLOW_TEA_GUMMY = GUMMY(() ->
		new MobEffectInstance(CompatEffects.getTenacity(), 200, 2));
	public static final Food BLACK_TEA_GUMMY = GUMMY(() ->
		new MobEffectInstance(CompatEffects.getMaturity(), 200, 2));
	public static final Food COFFEE_GUMMY = GUMMY(() ->
		new MobEffectInstance(CompatEffects.getCaffeinated(), 400, 2));
	public static final Food PRICKLY_PEAR_GUMMY = GUMMY(List.of(() ->
		new MobEffectInstance(CompatEffects.getSpite(), 1800, 0), () ->
		new MobEffectInstance(MobEffects.REGENERATION, 400, 0)));
	public static final Food PEANUT_GUMMY = GUMMY(() ->
		new MobEffectInstance(CompatEffects.getToughness(), 400, 1));
	public static final Food ASPARAGUS_ASPIC = GUMMY(() ->
		new MobEffectInstance(CompatEffects.getReach(), 200, 3));
	public static final Food HEMP_GUMMY = GUMMY(() ->
		new MobEffectInstance(CompatEffects.getPeace(), 1200, 4));

	private static Food.Builder GUMMY() {
		return Food.builder()
			.alwaysEdible()
			.nutrition(2)
			.saturationModifier(0F);
	}

	private static Food GUMMY(@NotNull List<Supplier<MobEffectInstance>> effects) {
		final Food.Builder builder = GUMMY();
		effects.forEach(effect -> builder.effect(effect, 1F));
		return builder.build();
	}

	private static Food GUMMY(@NotNull Supplier<MobEffectInstance> effect) {
		return GUMMY(Collections.singletonList(effect));
	}

	// Effects stay as suppliers because other mods' effects may not be registered yet
	public static final class Food {
		private final FoodProperties food;
		private final boolean fast;
		private final List<Supplier<MobEffectInstance>> effects;
		private final List<Float> chances;

		private Food(FoodProperties food, boolean fast, List<Supplier<MobEffectInstance>> effects, List<Float> chances) {
			this.food = food;
			this.fast = fast;
			this.effects = List.copyOf(effects);
			this.chances = List.copyOf(chances);
		}

		public static Builder builder() {
			return new Builder();
		}

		public FoodProperties food() {
			CRRegistries.markFood();
			return this.food;
		}

		public Consumable consumable() {
			return this.build(Consumables.defaultFood());
		}

		public Consumable drink() {
			return this.build(Consumables.defaultDrink());
		}

		// Milkshakes
		public Consumable shake() {
			return this.build(Consumables.defaultDrink().consumeSeconds(2.0F).sound(net.minecraft.sounds.SoundEvents.HONEY_DRINK));
		}

		private Consumable build(Consumable.Builder builder) {
			if (this.fast) {
				builder.consumeSeconds(0.8F);
			}
			for (int i = 0; i < this.effects.size(); i++) {
				builder.onConsume(new ApplyStatusEffectsConsumeEffect(this.effects.get(i).get(), this.chances.get(i)));
			}
			return builder.build();
		}

		public static final class Builder {
			private final FoodProperties.Builder food = new FoodProperties.Builder();
			private boolean fast = false;
			private final List<Supplier<MobEffectInstance>> effects = new ArrayList<>();
			private final List<Float> chances = new ArrayList<>();

			public Builder nutrition(int nutrition) {
				this.food.nutrition(nutrition);
				return this;
			}

			public Builder saturationModifier(float saturationModifier) {
				this.food.saturationModifier(saturationModifier);
				return this;
			}

			public Builder alwaysEdible() {
				this.food.alwaysEdible();
				return this;
			}

			public Builder fast() {
				this.fast = true;
				return this;
			}

			public Builder effect(Supplier<MobEffectInstance> effect, float chance) {
				this.effects.add(effect);
				this.chances.add(chance);
				return this;
			}

			public Food build() {
				return new Food(this.food.build(), this.fast, this.effects, this.chances);
			}
		}
	}
}