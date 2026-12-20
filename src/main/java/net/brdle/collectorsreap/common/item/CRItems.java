package net.brdle.collectorsreap.common.item;

import java.util.Map;
import java.util.function.Supplier;
import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.common.block.CRBlocks;
import net.brdle.collectorsreap.common.entity.CREntities;
import net.brdle.collectorsreap.common.registry.CRRegistries;
import net.minecraft.world.item.component.Consumable;
import org.jetbrains.annotations.Nullable;
import net.brdle.collectorsreap.common.item.drink.CompatDrinkable;
import net.brdle.collectorsreap.common.item.drink.LimboBrewItem;
import net.brdle.collectorsreap.common.item.drink.ShakeItem;
import net.brdle.collectorsreap.common.item.drink.VernalPurgeItem;
import net.brdle.collectorsreap.common.item.food.*;
import net.brdle.collectorsreap.compat.Modid;
import net.brdle.collectorsreap.compat.abnormals.AdzukiGummyItem;
import net.brdle.collectorsreap.compat.abnormals.AloeGummyItem;
import net.brdle.collectorsreap.compat.miners_delight.CupItem;
import net.brdle.collectorsreap.compat.mynethersdelight.StygianPomegranateItem;
import net.brdle.collectorsreap.compat.sob.AsparagusAspicItem;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.DrinkableItem;
import vectorwing.farmersdelight.common.item.MushroomColonyItem;
import org.jetbrains.annotations.NotNull;
import static vectorwing.farmersdelight.common.registry.ModItems.*;

public class CRItems {

	// Sniffer Plants/Seeds
	public static final DeferredHolder<Item, Item> DAMSELFLOWER_SEEDS = registerItem("damselflower_seeds", () ->
		new BlockItem(CRBlocks.DAMSELFLOWER_CROP.get(), basicItem()));
	public static final DeferredHolder<Item, Item> MOONTEAR_SEEDS = registerItem("moontear_seeds", () ->
		new BlockItem(CRBlocks.MOONTEAR_CROP.get(), basicItem()));
	public static final DeferredHolder<Item, Item> SKULL_LILY_SEEDS = registerItem("skull_lily_seeds", () ->
		new BlockItem(CRBlocks.SKULL_LILY_CROP.get(), basicItem()));
	public static final DeferredHolder<Item, Item> BULBOUS_ROSE_SEEDS = registerItem("bulbous_rose_seeds", () ->
		new BlockItem(CRBlocks.BULBOUS_ROSE_CROP.get(), basicItem()));
	public static final DeferredHolder<Item, Item> HEARTPETALS_SEEDS = registerItem("heartpetals_seeds", () ->
		new BlockItem(CRBlocks.HEARTPETALS_CROP.get(), basicItem()));

	// Wild Crop Blocks
	public static final DeferredHolder<Item, Item> PORTOBELLO_COLONY = registerItem("portobello_colony", () ->
		new MushroomColonyItem(CRBlocks.PORTOBELLO_COLONY.get(), (CRRegistries.itemProps())));
	public static final DeferredHolder<Item, Item> PORTOBELLO = registerBlock(CRBlocks.PORTOBELLO);

	// Fruits/Veggies/Seeds
	public static final DeferredHolder<Item, Item> POMEGRANATE = registerItem("pomegranate", () ->
		new Item((CRRegistries.itemProps())));
	public static final DeferredHolder<Item, Item> POMEGRANATE_SLICE = registerFood("pomegranate_slice",
		() -> CRRegistries.itemProps().food(Nutrition.POMEGRANATE_SLICE.food(), Nutrition.POMEGRANATE_SLICE.consumable()), true, false);
	public static final DeferredHolder<Item, Item> POMEGRANATE_SEEDS = registerItem("pomegranate_seeds", () ->
		new FruitBushSeedsItem(
			CRBlocks.POMEGRANATE_BUSH.get(), (CRRegistries.itemProps()).food(Nutrition.POMEGRANATE_SEEDS.food(), Nutrition.POMEGRANATE_SEEDS.consumable())
		));
	public static final DeferredHolder<Item, Item> STYGIAN_POMEGRANATE = registerItem("stygian_pomegranate", () ->
		new StygianPomegranateItem((CRRegistries.itemProps()).food(Nutrition.STYGIAN_POMEGRANATE.food(), Nutrition.STYGIAN_POMEGRANATE.consumable())));
	public static final DeferredHolder<Item, Item> LIME = registerFood("lime",
		() -> CRRegistries.itemProps().food(Nutrition.LIME.food(), Nutrition.LIME.consumable()), true, false);
	public static final DeferredHolder<Item, Item> LIME_SLICE = registerFood("lime_slice",
		() -> CRRegistries.itemProps().food(Nutrition.LIME_SLICE.food(), Nutrition.LIME_SLICE.consumable()), true, false);
	public static final DeferredHolder<Item, Item> LIME_SEEDS = registerItem("lime_seeds", () ->
		new FruitBushSeedsItem(CRBlocks.LIME_BUSH.get(), (CRRegistries.itemProps())));
	public static final DeferredHolder<Item, Item> PINK_DRAGON_FRUIT = registerFood("pink_dragon_fruit",
		() -> CRRegistries.itemProps().food(Nutrition.PINK_DRAGON_FRUIT.food(), Nutrition.PINK_DRAGON_FRUIT.consumable()), true, false);
	public static final DeferredHolder<Item, Item> DRAGON_FRUIT_SEEDS = registerItem("dragon_fruit_seeds", () ->
		new BlockItem(CRBlocks.BUDDING_PINK_DRAGON_FRUIT_CROP.get(), basicItem()) {
			public void registerBlocks(@NotNull Map<Block, Item> blockToItemMap, @NotNull Item item) {
				super.registerBlocks(blockToItemMap, item);
				blockToItemMap.put(CRBlocks.PINK_DRAGON_FRUIT_CROP.get(), item);
			}
		});
	public static final DeferredHolder<Item, Item> LUCUMA = registerItem("lucuma", () ->
		new LucumaItem((CRRegistries.itemProps()).food(Nutrition.LUCUMA.food(), Nutrition.LUCUMA.consumable())));
	public static final DeferredHolder<Item, Item> GILDED_LUCUMA = registerItem("gilded_lucuma", () ->
		new GildedLucumaItem((CRRegistries.itemProps()).food(Nutrition.GILDED_LUCUMA.food(), Nutrition.GILDED_LUCUMA.consumable())));

	// Sliceable Blocks
	public static final DeferredHolder<Item, Item> PANETTONE = registerBlock(CRBlocks.PANETTONE);
	public static final DeferredHolder<Item, Item> PANETTONE_SLICE = registerItem("panettone_slice", () ->
		new ConsumableItem((CRRegistries.itemProps()).food(Nutrition.PANETTONE_SLICE.food(), Nutrition.PANETTONE_SLICE.consumable()), false, true));
	public static final DeferredHolder<Item, Item> PORTOBELLO_QUICHE = registerBlock(CRBlocks.PORTOBELLO_QUICHE);
	public static final DeferredHolder<Item, Item> PORTOBELLO_QUICHE_SLICE = registerFood("portobello_quiche_slice",
		Nutrition.PORTOBELLO_QUICHE_SLICE);
	public static final DeferredHolder<Item, Item> LIME_PIE = registerBlock(CRBlocks.LIME_PIE);
	public static final DeferredHolder<Item, Item> LIME_PIE_SLICE = registerItem("lime_pie_slice", () ->
		new EffectSliceItem((CRRegistries.itemProps()).food(Nutrition.LIME_PIE_SLICE.food(), Nutrition.LIME_PIE_SLICE.consumable())));

	// Cakes & Slices
	public static final DeferredHolder<Item, Item> LIME_CAKE = registerItem("lime_cake", () ->
		new BlockItem(CRBlocks.LIME_CAKE.get(), ((CRRegistries.itemProps()).stacksTo(1))));
	public static final DeferredHolder<Item, Item> LIME_CAKE_SLICE = registerItem("lime_cake_slice", () ->
		new EffectSliceItem((CRRegistries.itemProps()).food(Nutrition.LIME_CAKE_SLICE.food(), Nutrition.LIME_CAKE_SLICE.consumable())));
	public static final DeferredHolder<Item, Item> POMEGRANATE_CAKE = registerItem("pomegranate_cake", () ->
		new BlockItem(CRBlocks.POMEGRANATE_CAKE.get(), ((CRRegistries.itemProps()).stacksTo(1))));
	public static final DeferredHolder<Item, Item> POMEGRANATE_CAKE_SLICE = registerItem("pomegranate_cake_slice", () ->
		new EffectSliceItem((CRRegistries.itemProps()).food(Nutrition.POMEGRANATE_CAKE_SLICE.food(), Nutrition.POMEGRANATE_CAKE_SLICE.consumable())));
	public static final DeferredHolder<Item, Item> PINK_DRAGON_FRUIT_CAKE = registerItem("pink_dragon_fruit_cake", () ->
		new BlockItem(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), ((CRRegistries.itemProps()).stacksTo(1))));
	public static final DeferredHolder<Item, Item> PINK_DRAGON_FRUIT_CAKE_SLICE = registerItem("pink_dragon_fruit_cake_slice", () ->
		new EffectSliceItem((CRRegistries.itemProps()).food(Nutrition.PINK_DRAGON_FRUIT_CAKE_SLICE.food(), Nutrition.PINK_DRAGON_FRUIT_CAKE_SLICE.consumable())));
	public static final DeferredHolder<Item, Item> LUCUMA_CAKE = registerItem("lucuma_cake", () ->
		new BlockItem(CRBlocks.LUCUMA_CAKE.get(), ((CRRegistries.itemProps()).stacksTo(1))));
	public static final DeferredHolder<Item, Item> LUCUMA_CAKE_SLICE = registerItem("lucuma_cake_slice", () ->
		new EffectSliceItem((CRRegistries.itemProps()).food(Nutrition.LUCUMA_CAKE_SLICE.food(), Nutrition.LUCUMA_CAKE_SLICE.consumable())));

	// Ice Cream
	public static final DeferredHolder<Item, Item> LIME_ICE_CREAM = registerItem("lime_ice_cream", () ->
		new IceCreamItem((CRRegistries.itemProps()).food(Nutrition.LIME_ICE_CREAM.food(), Nutrition.LIME_ICE_CREAM.consumable())));
	public static final DeferredHolder<Item, Item> POMEGRANATE_ICE_CREAM = registerItem("pomegranate_ice_cream", () ->
		new IceCreamItem((CRRegistries.itemProps()).food(Nutrition.POMEGRANATE_ICE_CREAM.food(), Nutrition.POMEGRANATE_ICE_CREAM.consumable())));
	public static final DeferredHolder<Item, Item> PINK_DRAGON_FRUIT_ICE_CREAM = registerItem("pink_dragon_fruit_ice_cream", () ->
		new IceCreamItem((CRRegistries.itemProps()).food(Nutrition.PINK_DRAGON_FRUIT_ICE_CREAM.food(), Nutrition.PINK_DRAGON_FRUIT_ICE_CREAM.consumable())));
	public static final DeferredHolder<Item, Item> LUCUMA_ICE_CREAM = registerItem("lucuma_ice_cream", () ->
		new IceCreamItem((CRRegistries.itemProps()).food(Nutrition.LUCUMA_ICE_CREAM.food(), Nutrition.LUCUMA_ICE_CREAM.consumable())));
	public static final DeferredHolder<Item, Item> SUNNY_ICE_CREAM = registerItem("sunny_ice_cream", () ->
		new IceCreamItem((CRRegistries.itemProps()).food(
			// Give Sunny effect with Buzzier Bees
			(Modid.BB.loaded() ? Nutrition.SUNNY_ICE_CREAM_SUNNY : Nutrition.SUNNY_ICE_CREAM).food(),
			(Modid.BB.loaded() ? Nutrition.SUNNY_ICE_CREAM_SUNNY : Nutrition.SUNNY_ICE_CREAM).consumable()
		), 2F));

	// Milkshakes
	public static final DeferredHolder<Item, Item> LIME_MILKSHAKE = registerItem("lime_milkshake", () ->
		new ShakeItem(CRRegistries.itemProps().food(Nutrition.LIME_MILKSHAKE.food(), Nutrition.LIME_MILKSHAKE.shake())
			.stacksTo(16).craftRemainder(Items.GLASS_BOTTLE)));
	public static final DeferredHolder<Item, Item> POMEGRANATE_MILKSHAKE = registerItem("pomegranate_milkshake", () ->
		new ShakeItem(CRRegistries.itemProps().food(Nutrition.POMEGRANATE_MILKSHAKE.food(), Nutrition.POMEGRANATE_MILKSHAKE.shake())
			.stacksTo(16).craftRemainder(Items.GLASS_BOTTLE)));
	public static final DeferredHolder<Item, Item> PINK_DRAGON_FRUIT_MILKSHAKE = registerItem("pink_dragon_fruit_milkshake", () ->
		new ShakeItem(CRRegistries.itemProps().food(Nutrition.PINK_DRAGON_FRUIT_MILKSHAKE.food(), Nutrition.PINK_DRAGON_FRUIT_MILKSHAKE.shake())
			.stacksTo(16).craftRemainder(Items.GLASS_BOTTLE)));
	public static final DeferredHolder<Item, Item> LUCUMA_MILKSHAKE = registerItem("lucuma_milkshake", () ->
		new ShakeItem(CRRegistries.itemProps().food(Nutrition.LUCUMA_MILKSHAKE.food(), Nutrition.LUCUMA_MILKSHAKE.shake())
			.stacksTo(16).craftRemainder(Items.GLASS_BOTTLE)));

	// Smoothies/Custard/Pudding
	public static final DeferredHolder<Item, Item> POMEGRANATE_SMOOTHIE = registerItem("pomegranate_smoothie", () ->
		new CompatDrinkable((CRRegistries.itemProps()).food(Nutrition.POMEGRANATE_SMOOTHIE.food(), Nutrition.POMEGRANATE_SMOOTHIE.consumable())
			.stacksTo(16).craftRemainder(Items.GLASS_BOTTLE), true, false, Modid.N));
	public static final DeferredHolder<Item, Item> POMEGRANATE_CUSTARD = registerItem("pomegranate_custard", () ->
		new ConsumableItem(drinkItem().food(Nutrition.POMEGRANATE_CUSTARD.food(), Nutrition.POMEGRANATE_CUSTARD.consumable())
			.stacksTo(16).craftRemainder(Items.GLASS_BOTTLE), true, false));
	public static final DeferredHolder<Item, Item> LUCUMA_PUDDING = registerItem("lucuma_pudding", () ->
		new ConsumableItem(drinkItem().food(Nutrition.LUCUMA_PUDDING.food(), Nutrition.LUCUMA_PUDDING.consumable())
			.stacksTo(16).craftRemainder(Items.GLASS_BOTTLE), true, false));

	// Drinks
	public static final DeferredHolder<Item, Item> LIMEADE = registerDrink("limeade",
		() -> drinkItem().food(Nutrition.LIMEADE.food(), Nutrition.LIMEADE.drink()), true, false);
	public static final DeferredHolder<Item, Item> STRONG_LIMEADE = registerDrink("strong_limeade",
		() -> drinkItem().food(Nutrition.STRONG_LIMEADE.food(), Nutrition.STRONG_LIMEADE.drink()), true, false);
	public static final DeferredHolder<Item, Item> BERRY_LIMEADE = registerDrink("berry_limeade",
		() -> drinkItem().food(Nutrition.BERRY_LIMEADE.food(), Nutrition.BERRY_LIMEADE.drink()), true, false);
	public static final DeferredHolder<Item, Item> PINK_LIMEADE = registerDrink("pink_limeade",
		() -> drinkItem().food(Nutrition.PINK_LIMEADE.food(), Nutrition.PINK_LIMEADE.drink()), true, false);
	public static final DeferredHolder<Item, Item> MINT_LIMEADE = registerDrink("mint_limeade",
		() -> drinkItem().food(Nutrition.MINT_LIMEADE.food(), Nutrition.MINT_LIMEADE.drink()), true, false, Modid.N);
	public static final DeferredHolder<Item, Item> DRAGONS_PASSION = registerDrink("dragons_passion",
		() -> drinkItem().food(Nutrition.DRAGONS_PASSION.food(), Nutrition.DRAGONS_PASSION.drink()), true, false, Modid.AT);

	// Farmer's Respite Drinks
	public static final DeferredHolder<Item, Item> LIME_GREEN_TEA = registerDrink("lime_green_tea",
		() -> drinkItem().food(Nutrition.LIME_GREEN_TEA.food(), Nutrition.LIME_GREEN_TEA.drink()), true, false, Modid.FR);
	public static final DeferredHolder<Item, Item> POMEGRANATE_BLACK_TEA = registerDrink("pomegranate_black_tea",
		() -> drinkItem().food(Nutrition.POMEGRANATE_BLACK_TEA.food(), Nutrition.POMEGRANATE_BLACK_TEA.drink()), true, false, Modid.FR);
	public static final DeferredHolder<Item, Item> VERNAL_PURGE = registerItem("vernal_purge", () ->
		new VernalPurgeItem(drinkItem().food(Nutrition.VERNAL_PURGE.food(), Nutrition.VERNAL_PURGE.drink()), true, true, Modid.FR));
	public static final DeferredHolder<Item, Item> STRONG_VERNAL_PURGE = registerItem("strong_vernal_purge", () ->
		new VernalPurgeItem(drinkItem().food(Nutrition.STRONG_VERNAL_PURGE.food(), Nutrition.STRONG_VERNAL_PURGE.drink()), true, true, Modid.FR));
	public static final DeferredHolder<Item, Item> LIMBO_BREW = registerItem("limbo_brew", () ->
		new LimboBrewItem(drinkItem().food(Nutrition.LIMBO_BREW.food(), Nutrition.LIMBO_BREW.drink()), true, true, 600, Modid.FR));
	public static final DeferredHolder<Item, Item> LONG_LIMBO_BREW = registerItem("long_limbo_brew", () ->
		new LimboBrewItem(drinkItem(), false, true, 300, Modid.FR));
	public static final DeferredHolder<Item, Item> STRONG_LIMBO_BREW = registerItem("strong_limbo_brew", () ->
		new LimboBrewItem(drinkItem().food(Nutrition.STRONG_LIMBO_BREW.food(), Nutrition.STRONG_LIMBO_BREW.drink()), true, true, 1200, Modid.FR));
	public static final DeferredHolder<Item, Item> SWEET_RECOVERY = registerDrink("sweet_recovery",
		() -> drinkItem().food(Nutrition.SWEET_RECOVERY.food(), Nutrition.SWEET_RECOVERY.drink()), true, false, Modid.FR);
	public static final DeferredHolder<Item, Item> LONG_SWEET_RECOVERY = registerDrink("long_sweet_recovery",
		() -> drinkItem().food(Nutrition.LONG_SWEET_RECOVERY.food(), Nutrition.LONG_SWEET_RECOVERY.drink()), true, false, Modid.FR);
	public static final DeferredHolder<Item, Item> STRONG_SWEET_RECOVERY = registerDrink("strong_sweet_recovery",
		() -> drinkItem().food(Nutrition.STRONG_SWEET_RECOVERY.food(), Nutrition.STRONG_SWEET_RECOVERY.drink()), true, false, Modid.FR);

	// Brewin and Chewin Drinks
	// TODO: placeholders until Brewin' and Chewin' is on 26.1, see BrewinChewinCompat
	public static final DeferredHolder<Item, Item> DEIFIC_BLOOD = registerItem("deific_blood", () ->
		new CompatDrinkable((CRRegistries.itemProps()), false, false, Modid.BC)
	);
	public static final DeferredHolder<Item, Item> HERMITS_SOUR = registerItem("hermits_sour", () ->
		new CompatDrinkable((CRRegistries.itemProps()), false, false, Modid.BC)
	);
	public static final DeferredHolder<Item, Item> ROSE_MOON = registerItem("rose_moon", () ->
		new CompatDrinkable((CRRegistries.itemProps()), false, false, Modid.BC)
	);
	public static final DeferredHolder<Item, Item> REANIMATORS_GARDEN = registerItem("reanimators_garden", () ->
		new CompatDrinkable((CRRegistries.itemProps()), false, false, Modid.BC)
	);
	public static final DeferredHolder<Item, Item> HEAVENS_CREAM = registerItem("heavens_cream", () ->
		new CompatDrinkable((CRRegistries.itemProps()), false, false, Modid.BC)
	);

	// Soups/Stews & Cups
	public static final DeferredHolder<Item, Item> PORTOBELLO_RICE_SOUP = registerFood("portobello_rice_soup",
		() -> bowlFoodItem(Nutrition.PORTOBELLO_RICE_SOUP.food(), Nutrition.PORTOBELLO_RICE_SOUP.consumable()), true, false);
	public static final DeferredHolder<Item, Item> PORTOBELLO_RICE_SOUP_CUP = registerItem("portobello_rice_soup_cup", () ->
		new CupItem((CRRegistries.itemProps()).food(Nutrition.PORTOBELLO_RICE_SOUP_CUP.food(), Nutrition.PORTOBELLO_RICE_SOUP_CUP.consumable()), true, false));
	public static final DeferredHolder<Item, Item> DRAGON_STEW = registerFood("dragon_stew",
		() -> bowlFoodItem(Nutrition.DRAGON_STEW.food(), Nutrition.DRAGON_STEW.consumable()), true, false);
	public static final DeferredHolder<Item, Item> DRAGON_STEW_CUP = registerItem("dragon_stew_cup", () ->
		new CupItem((CRRegistries.itemProps()).food(Nutrition.DRAGON_STEW_CUP.food(), Nutrition.DRAGON_STEW_CUP.consumable()), true, false));
	public static final DeferredHolder<Item, Item> LUCUMA_GAZPACHO = registerFood("lucuma_gazpacho",
		() -> bowlFoodItem(Nutrition.LUCUMA_GAZPACHO.food(), Nutrition.LUCUMA_GAZPACHO.consumable()), true, false);
	public static final DeferredHolder<Item, Item> LUCUMA_GAZPACHO_CUP = registerItem("lucuma_gazpacho_cup", () ->
		new CupItem((CRRegistries.itemProps()).food(Nutrition.LUCUMA_GAZPACHO_CUP.food(), Nutrition.LUCUMA_GAZPACHO_CUP.consumable()), true, false));
	public static final DeferredHolder<Item, Item> CLAM_MEATBALL_STEW = registerFood("clam_meatball_stew",
		() -> bowlFoodItem(Nutrition.CLAM_MEATBALL_STEW.food(), Nutrition.CLAM_MEATBALL_STEW.consumable()), true, false);
	public static final DeferredHolder<Item, Item> CLAM_MEATBALL_STEW_CUP = registerItem("clam_meatball_stew_cup", () ->
		new CupItem((CRRegistries.itemProps()).food(Nutrition.CLAM_MEATBALL_STEW_CUP.food(), Nutrition.CLAM_MEATBALL_STEW_CUP.consumable()), true, false));
	public static final DeferredHolder<Item, Item> PRAWN_STEW = registerFood("prawn_stew",
		() -> bowlFoodItem(Nutrition.PRAWN_STEW.food(), Nutrition.PRAWN_STEW.consumable()), true, false);
	public static final DeferredHolder<Item, Item> PRAWN_STEW_CUP = registerItem("prawn_stew_cup", () ->
		new CupItem((CRRegistries.itemProps()).food(Nutrition.PRAWN_STEW_CUP.food(), Nutrition.PRAWN_STEW_CUP.consumable()), true, false));
	public static final DeferredHolder<Item, Item> PLATINUM_BASS_STEW = registerFood("platinum_bass_stew",
		() -> bowlFoodItem(Nutrition.PLATINUM_BASS_STEW.food(), Nutrition.PLATINUM_BASS_STEW.consumable()), true, false);
	public static final DeferredHolder<Item, Item> PLATINUM_BASS_STEW_CUP = registerItem("platinum_bass_stew_cup", () ->
		new CupItem((CRRegistries.itemProps()).food(Nutrition.PLATINUM_BASS_STEW_CUP.food(), Nutrition.PLATINUM_BASS_STEW_CUP.consumable()), true, false));

	// Tools
	public static final DeferredHolder<Item, Item> STRAW_BRUSH = registerItem("straw_brush", () ->
		new StrawBrushItem((CRRegistries.itemProps()).durability(8)));
	public static final DeferredHolder<Item, Item> URCHIN_DART = registerItem("urchin_dart", () -> new UrchinDartItem((CRRegistries.itemProps())));
	public static final DeferredHolder<Item, Item> LUCUMA_BOAT = registerItem("lucuma_boat", () ->
		new BoatItem(CREntities.LUCUMA_BOAT.get(), CRRegistries.itemProps().stacksTo(1)));
	public static final DeferredHolder<Item, Item> LUCUMA_CHEST_BOAT = registerItem("lucuma_chest_boat", () ->
		new BoatItem(CREntities.LUCUMA_CHEST_BOAT.get(), CRRegistries.itemProps().stacksTo(1)));
	// TODO: placeholders until Boatload is on 26.1, see CRBoatTypes
	public static final DeferredHolder<Item, Item> LUCUMA_FURNACE_BOAT = registerItem("lucuma_furnace_boat", () ->
		new CompatItem(CRRegistries.itemProps(), Modid.BL));
	public static final DeferredHolder<Item, Item> LARGE_LUCUMA_BOAT = registerItem("large_lucuma_boat", () ->
		new CompatItem(CRRegistries.itemProps(), Modid.BL));

	// Portobello
	public static final DeferredHolder<Item, Item> BAKED_PORTOBELLO_CAP = registerFood("baked_portobello_cap",
		Nutrition.BAKED_PORTOBELLO_CAP);
	public static final DeferredHolder<Item, Item> STUFFED_PORTOBELLO_CAP = registerFood("stuffed_portobello_cap",
		Nutrition.STUFFED_PORTOBELLO_CAP);
	public static final DeferredHolder<Item, Item> PORTOBELLO_BURGER = registerFood("portobello_burger",
		Nutrition.PORTOBELLO_BURGER);
	public static final DeferredHolder<Item, Item> PORTOBELLO_WRAP = registerFood("portobello_wrap",
		Nutrition.PORTOBELLO_WRAP);
	public static final DeferredHolder<Item, Item> PORTOBELLO_RISOTTO = registerFood("portobello_risotto",
		() -> bowlFoodItem(Nutrition.PORTOBELLO_RISOTTO.food(), Nutrition.PORTOBELLO_RISOTTO.consumable()), true, false);
	public static final DeferredHolder<Item, Item> PORTOBELLO_PASTA = registerFood("portobello_pasta",
		() -> bowlFoodItem(Nutrition.PORTOBELLO_PASTA.food(), Nutrition.PORTOBELLO_PASTA.consumable()), true, false);

	// Pomegranate
	public static final DeferredHolder<Item, Item> CRIMSON_CARROT_ROAST = registerFood("crimson_carrot_roast",
		() -> bowlFoodItem(Nutrition.CRIMSON_CARROT_ROAST.food(), Nutrition.CRIMSON_CARROT_ROAST.consumable()), true, false);
	public static final DeferredHolder<Item, Item> POMEGRANATE_MUTTON = registerFood("pomegranate_mutton",
		() -> bowlFoodItem(Nutrition.POMEGRANATE_MUTTON.food(), Nutrition.POMEGRANATE_MUTTON.consumable()), true, false);
	public static final DeferredHolder<Item, Item> POMEGRANATE_PORK = registerFood("pomegranate_pork",
		() -> bowlFoodItem(Nutrition.POMEGRANATE_PORK.food(), Nutrition.POMEGRANATE_PORK.consumable()), true, false);
	public static final DeferredHolder<Item, Item> POMEGRANATE_CHICKEN = registerFood("pomegranate_chicken",
		() -> bowlFoodItem(Nutrition.POMEGRANATE_CHICKEN.food(), Nutrition.POMEGRANATE_CHICKEN.consumable()), true, false);
	public static final DeferredHolder<Item, Item> DELUXE_SALAD = registerFood("deluxe_salad",
		() -> bowlFoodItem(Nutrition.DELUXE_SALAD.food(), Nutrition.DELUXE_SALAD.consumable()), true, false);

	// Pink Dragon Fruit
	public static final DeferredHolder<Item, Item> DRIED_PINK_DRAGON_FRUIT = registerFood("dried_pink_dragon_fruit",
		() -> CRRegistries.itemProps().food(Nutrition.DRIED_PINK_DRAGON_FRUIT.food(), Nutrition.DRIED_PINK_DRAGON_FRUIT.consumable()), true, false);
	public static final DeferredHolder<Item, Item> TROPICAL_SHAVED_ICE = registerItem("tropical_shaved_ice", () ->
		new CompatConsumable(bowlFoodItem(Nutrition.TROPICAL_SHAVED_ICE.food(), Nutrition.TROPICAL_SHAVED_ICE.consumable()),
			true, false, Modid.N));
	public static final DeferredHolder<Item, Item> PINK_NOODLES = registerFood("pink_noodles",
		() -> bowlFoodItem(Nutrition.PINK_NOODLES.food(), Nutrition.PINK_NOODLES.consumable()), true, false);

	// Lucuma
	public static final DeferredHolder<Item, Item> LUCUMA_BREAD = registerItem("lucuma_bread", () ->
		new ConsumableItem((CRRegistries.itemProps()).food(Nutrition.LUCUMA_BREAD.food(), Nutrition.LUCUMA_BREAD.consumable()), true, false));

	// Lime
	public static final DeferredHolder<Item, Item> CANDIED_LIME = registerFood("candied_lime",
		() -> CRRegistries.itemProps().food(Nutrition.CANDIED_LIME.food(), Nutrition.CANDIED_LIME.consumable()), true, false);
	public static final DeferredHolder<Item, Item> LIME_COOKIE = registerFood("lime_cookie",
		() -> (CRRegistries.itemProps()).food(Nutrition.LIME_COOKIE.food(), Nutrition.LIME_COOKIE.consumable()), true, false);
	public static final DeferredHolder<Item, Item> LIME_POPSICLE = registerFood("lime_popsicle",
		() -> (CRRegistries.itemProps()).food(Nutrition.LIME_POPSICLE.food(), Nutrition.LIME_POPSICLE.consumable()).craftRemainder(Items.STICK), true, false);
	public static final DeferredHolder<Item, Item> HONEY_LIME_CHICKEN = registerFood("honey_lime_chicken",
		() -> bowlFoodItem(Nutrition.HONEY_LIME_CHICKEN.food(), Nutrition.HONEY_LIME_CHICKEN.consumable()), true, false);
	public static final DeferredHolder<Item, Item> MEDITERRANEAN_SALMON = registerFood("mediterranean_salmon",
		() -> bowlFoodItem(Nutrition.MEDITERRANEAN_SALMON.food(), Nutrition.MEDITERRANEAN_SALMON.consumable()), true, false);
	public static final DeferredHolder<Item, Item> SALMON_TARTARE = registerFood("salmon_tartare",
		() -> bowlFoodItem(Nutrition.SALMON_TARTARE.food(), Nutrition.SALMON_TARTARE.consumable()), true, false);
	public static final DeferredHolder<Item, Item> POTATO_FRITTERS = registerFood("potato_fritters",
		() -> (CRRegistries.itemProps()).food(Nutrition.POTATO_FRITTERS.food(), Nutrition.POTATO_FRITTERS.consumable()), true, false);
	public static final DeferredHolder<Item, Item> COD_CEVICHE = registerFood("cod_ceviche",
		() -> bowlFoodItem(Nutrition.COD_CEVICHE.food(), Nutrition.COD_CEVICHE.consumable()), true, false);

	// Cream Cheese
	public static final DeferredHolder<Item, Item> CREAM_CHEESE = registerFood("cream_cheese",
		() -> bowlFoodItem(Nutrition.CREAM_CHEESE.food(), Nutrition.CREAM_CHEESE.consumable()), true, false);
	public static final DeferredHolder<Item, Item> PRAWN_SPREAD = registerFood("prawn_spread",
		() -> bowlFoodItem(Nutrition.PRAWN_SPREAD.food(), Nutrition.PRAWN_SPREAD.consumable()), true, false);
	public static final DeferredHolder<Item, Item> CARBONARA_PASTA = registerFood("carbonara_pasta",
		() -> bowlFoodItem(Nutrition.CARBONARA_PASTA.food(), Nutrition.CARBONARA_PASTA.consumable()), true, false);
	public static final DeferredHolder<Item, Item> STUFFED_PASTA_SHELLS = registerFood("stuffed_pasta_shells",
		() -> bowlFoodItem(Nutrition.STUFFED_PASTA_SHELLS.food(), Nutrition.STUFFED_PASTA_SHELLS.consumable()), true, false);
	public static final DeferredHolder<Item, Item> CANNOLI = registerFood("cannoli",
		() -> (CRRegistries.itemProps()).food(Nutrition.CANNOLI.food(), Nutrition.CANNOLI.consumable()), true, false);
	public static final DeferredHolder<Item, Item> LUCUMA_CANNOLI = registerFood("lucuma_cannoli",
		() -> (CRRegistries.itemProps()).food(Nutrition.LUCUMA_CANNOLI.food(), Nutrition.LUCUMA_CANNOLI.consumable()), true, false);
	public static final DeferredHolder<Item, Item> COFFEE_CANNOLI = registerItem("coffee_cannoli", () ->
		new CompatConsumable((CRRegistries.itemProps()).food(Nutrition.COFFEE_CANNOLI.food(), Nutrition.COFFEE_CANNOLI.consumable()),
			true, false, Modid.FR));
	public static final DeferredHolder<Item, Item> CHOCOLATE_CANNOLI = registerItem("chocolate_cannoli", () ->
		new CompatConsumable((CRRegistries.itemProps()).food(Nutrition.CHOCOLATE_CANNOLI.food(), Nutrition.CHOCOLATE_CANNOLI.consumable()),
			true, false, Modid.N));
	public static final DeferredHolder<Item, Item> MINT_CANNOLI = registerItem("mint_cannoli", () ->
		new CompatConsumable((CRRegistries.itemProps()).food(Nutrition.MINT_CANNOLI.food(), Nutrition.MINT_CANNOLI.consumable()),
			true, false, Modid.N));
	public static final DeferredHolder<Item, Item> STRAWBERRY_CANNOLI = registerItem("strawberry_cannoli", () ->
		new CompatConsumable((CRRegistries.itemProps()).food(Nutrition.STRAWBERRY_CANNOLI.food(), Nutrition.STRAWBERRY_CANNOLI.consumable()),
			true, false, 1F, Modid.N));
	public static final DeferredHolder<Item, Item> VANILLA_CANNOLI = registerItem("vanilla_cannoli", () ->
		new CompatConsumable((CRRegistries.itemProps()).food(Nutrition.VANILLA_CANNOLI.food(), Nutrition.VANILLA_CANNOLI.consumable()),
			true, false, Modid.N));

	// Clam
	public static final DeferredHolder<Item, Item> CLAM = registerItem("clam", () -> new Item((CRRegistries.itemProps())));
	public static final DeferredHolder<Item, Item> CLAM_MEAT = registerFood("clam_meat", Nutrition.CLAM_MEAT);
	public static final DeferredHolder<Item, Item> CLAM_ROLL = registerFood("clam_roll", Nutrition.CLAM_ROLL);
	public static final DeferredHolder<Item, Item> SEA_WRAP = registerFood("sea_wrap",
		() -> (CRRegistries.itemProps()).food(Nutrition.SEA_WRAP.food(), Nutrition.SEA_WRAP.consumable()), true, false);
	public static final DeferredHolder<Item, Item> CLAM_PASTA = registerFood("clam_pasta",
		() -> bowlFoodItem(Nutrition.CLAM_PASTA.food(), Nutrition.CLAM_PASTA.consumable()), true, false);
	public static final DeferredHolder<Item, Item> CLAM_CHOWDER = registerFood("clam_chowder",
		() -> (CRRegistries.itemProps()).food(Nutrition.CLAM_CHOWDER.food(), Nutrition.CLAM_CHOWDER.consumable()).stacksTo(16), true, false);

	// Lunar Pearl
	public static final DeferredHolder<Item, Item> LUNAR_PEARL = registerItem("lunar_pearl", () ->
		new LunarPearlItem(CRRegistries.itemProps().trimMaterial(net.brdle.collectorsreap.data.pack.CRTrimMaterials.PEARL)));
	public static final DeferredHolder<Item, Item> SHIMMERING_PEARL = registerItem("shimmering_pearl", () ->
		new ShimmeringPearlItem((CRRegistries.itemProps()).stacksTo(16)));
	public static final DeferredHolder<Item, Item> PEARLY_CLAW = registerItem("pearly_claw", () ->
		new PearlyClawItem((CRRegistries.itemProps().rarity(Rarity.UNCOMMON).stacksTo(1))));
	public static final DeferredHolder<Item, Item> SHIMMERING_APPLE = registerItem("shimmering_apple", () ->
		new ShimmeringAppleItem((CRRegistries.itemProps().rarity(Rarity.RARE).food(Nutrition.SHIMMERING_APPLE.food(), Nutrition.SHIMMERING_APPLE.consumable()))));

	// Tiger Prawn
	public static final DeferredHolder<Item, Item> TIGER_PRAWN = registerFood("tiger_prawn",
		() -> (CRRegistries.itemProps()).food(Nutrition.TIGER_PRAWN.food(), Nutrition.TIGER_PRAWN.consumable()), true, false);
	public static final DeferredHolder<Item, Item> COOKED_TIGER_PRAWN = registerFood("cooked_tiger_prawn", Nutrition.COOKED_TIGER_PRAWN);
	public static final DeferredHolder<Item, Item> SALMON_WRAPPED_PRAWN = registerFood("salmon_wrapped_prawn",
		() -> bowlFoodItem(Nutrition.SALMON_WRAPPED_PRAWN.food(), Nutrition.SALMON_WRAPPED_PRAWN.consumable()), false, false);
	public static final DeferredHolder<Item, Item> PRAWN_ROLL = registerFood("prawn_roll", Nutrition.PRAWN_ROLL);
	public static final DeferredHolder<Item, Item> PRAWN_PO_BOY = registerFood("prawn_po_boy", Nutrition.PRAWN_PO_BOY);
	public static final DeferredHolder<Item, Item> PRAWN_CEVICHE = registerFood("prawn_ceviche",
		() -> bowlFoodItem(Nutrition.PRAWN_CEVICHE.food(), Nutrition.PRAWN_CEVICHE.consumable()), true, false);
	public static final DeferredHolder<Item, Item> PRAWN_NOODLES = registerFood("prawn_noodles",
		() -> bowlFoodItem(Nutrition.PRAWN_NOODLES.food(), Nutrition.PRAWN_NOODLES.consumable()), true, false);

	// Platinum Bass
	public static final DeferredHolder<Item, Item> PLATINUM_BASS = registerFood("platinum_bass", Nutrition.PLATINUM_BASS);
	public static final DeferredHolder<Item, Item> COOKED_PLATINUM_BASS = registerFood("cooked_platinum_bass", Nutrition.COOKED_PLATINUM_BASS);
	public static final DeferredHolder<Item, Item> PLATINUM_BASS_HEAD = registerFood("platinum_bass_head", Nutrition.PLATINUM_BASS_HEAD);
	public static final DeferredHolder<Item, Item> COOKED_PLATINUM_BASS_HEAD = registerFood("cooked_platinum_bass_head", Nutrition.COOKED_PLATINUM_BASS_HEAD);
	public static final DeferredHolder<Item, Item> PLATINUM_BASS_SLICE = registerFood("platinum_bass_slice", Nutrition.PLATINUM_BASS_SLICE);
	public static final DeferredHolder<Item, Item> COOKED_PLATINUM_BASS_SLICE = registerFood("cooked_platinum_bass_slice", Nutrition.COOKED_PLATINUM_BASS_SLICE);
	public static final DeferredHolder<Item, Item> FISH_MIX = registerFood("fish_mix",
		() -> bowlFoodItem(Nutrition.FISH_MIX.food(), Nutrition.FISH_MIX.consumable()), false, false);

	// Chieftain Crab
	public static final DeferredHolder<Item, Item> CHIEFTAIN_CRAB = registerItem("chieftain_crab", () -> new Item((CRRegistries.itemProps()).stacksTo(1).craftRemainder(Items.BOWL)));
	public static final DeferredHolder<Item, Item> CHIEFTAIN_CLAW = registerFood("chieftain_claw", Nutrition.CHIEFTAIN_CLAW);
	public static final DeferredHolder<Item, Item> CHIEFTAIN_LEG = registerFood("chieftain_leg", Nutrition.CHIEFTAIN_LEG);
	public static final DeferredHolder<Item, Item> CHIEFTAIN_CRAB_MEAT = registerFood("chieftain_crab_meat", Nutrition.CHIEFTAIN_CRAB_MEAT);
	public static final DeferredHolder<Item, Item> CRAB_MISO = registerFood("crab_miso",
		() -> bowlFoodItem(Nutrition.CRAB_MISO.food(), Nutrition.CRAB_MISO.consumable()), false, false);
	public static final DeferredHolder<Item, Item> CRAB_NOODLES = registerFood("crab_noodles",
		() -> bowlFoodItem(Nutrition.CRAB_NOODLES.food(), Nutrition.CRAB_NOODLES.consumable()), true, false);
	public static final DeferredHolder<Item, Item> CRAB_LASAGNA = registerFood("crab_lasagna",
		() -> bowlFoodItem(Nutrition.CRAB_LASAGNA.food(), Nutrition.CRAB_LASAGNA.consumable()), true, false);
	public static final DeferredHolder<Item, Item> BUTTERED_LEGS = registerFood("buttered_legs",
		() -> bowlFoodItem(Nutrition.BUTTERED_LEGS.food(), Nutrition.BUTTERED_LEGS.consumable()), false, false);
	public static final DeferredHolder<Item, Item> BIG_RICE_BALL = registerFood("big_rice_ball", Nutrition.BIG_RICE_BALL);
	public static final DeferredHolder<Item, Item> LAND_AND_SEA_BURGER = registerFood("land_and_sea_burger",
		() -> CRRegistries.itemProps().food(Nutrition.LAND_AND_SEA_BURGER.food(), Nutrition.LAND_AND_SEA_BURGER.consumable()), true, false);

	// Urchin
	public static final DeferredHolder<Item, Item> URCHIN = registerItem("urchin", () -> new Item((CRRegistries.itemProps())));
	public static final DeferredHolder<Item, Item> UNI = registerFood("uni", Nutrition.UNI);
	public static final DeferredHolder<Item, Item> UNI_ROLL = registerFood("uni_roll", Nutrition.UNI_ROLL);
	public static final DeferredHolder<Item, Item> URCHIN_TEST = registerItem("urchin_test", () -> new Item((CRRegistries.itemProps())));
	public static final DeferredHolder<Item, Item> URCHIN_NEEDLE = registerItem("urchin_needle", () -> new Item((CRRegistries.itemProps())));

	// Other Compat
	public static final DeferredHolder<Item, Item> GLAZED_STRIDER = registerItem("glazed_strider", () ->
		new CompatConsumable(bowlFoodItem(Nutrition.GLAZED_STRIDER.food(), Nutrition.GLAZED_STRIDER.consumable()),
			true, false, Modid.MND, Modid.ND));
	public static final DeferredHolder<Item, Item> SPICY_GRENADINE_JELLY = registerItem("spicy_grenadine_jelly", () ->
		new CompatConsumable(bowlFoodItem(Nutrition.SPICY_GRENADINE_JELLY.food(), Nutrition.SPICY_GRENADINE_JELLY.consumable()),
			true, false, Modid.MND, Modid.ND));
	public static final DeferredHolder<Item, Item> BULLET_PEPPER_POPPER = registerItem("bullet_pepper_popper", () ->
		new CompatConsumable((CRRegistries.itemProps()).food(
			Nutrition.BULLET_PEPPER_POPPER.food(), Nutrition.BULLET_PEPPER_POPPER.consumable()), true, false, Modid.MND));
	public static final DeferredHolder<Item, Item> STRAWBERRY_JAM_BUN = registerItem("strawberry_jam_bun", () ->
		new CompatConsumable((CRRegistries.itemProps()).food(
			Nutrition.STRAWBERRY_JAM_BUN.food(), Nutrition.STRAWBERRY_JAM_BUN.consumable()), true, false, Modid.N));
	public static final DeferredHolder<Item, Item> POMEGRANATE_BEAN_SALAD = registerItem("pomegranate_bean_salad", () ->
		new CompatConsumable(bowlFoodItem(Nutrition.POMEGRANATE_BEAN_SALAD.food(), Nutrition.POMEGRANATE_BEAN_SALAD.consumable()),
			true, false, Modid.N));
	public static final DeferredHolder<Item, Item> CHOCOLATE_ARILS = registerItem("chocolate_arils", () ->
		new CompatConsumable((CRRegistries.itemProps()).food(
			Nutrition.CHOCOLATE_ARILS.food(), Nutrition.CHOCOLATE_ARILS.consumable()), true, false, Modid.N));

	// Vanilla/FD/CR Gummies
	public static final DeferredHolder<Item, Item> LIME_GUMMY = registerGummy("lime", Nutrition.LIME_GUMMY);
	public static final DeferredHolder<Item, Item> POMEGRANATE_GUMMY = registerGummy("pomegranate", Nutrition.POMEGRANATE_GUMMY);
	public static final DeferredHolder<Item, Item> PINK_DRAGON_FRUIT_GUMMY = registerGummy("pink_dragon_fruit", Nutrition.PINK_DRAGON_FRUIT_GUMMY);
	public static final DeferredHolder<Item, Item> LUCUMA_GUMMY = registerGummy("lucuma", Nutrition.LUCUMA_GUMMY);
	public static final DeferredHolder<Item, Item> MELON_GUMMY = registerGummy("melon", Nutrition.MELON_GUMMY);

	// Vanilla/Cosmopolitan Gummies
	public static final DeferredHolder<Item, Item> APPLE_GUMMY = registerGummy("apple", Nutrition.APPLE_GUMMY);
	public static final DeferredHolder<Item, Item> GLOW_BERRY_GUMMY = registerGummy("glow_berry", Nutrition.GLOW_BERRY_GUMMY);
	public static final DeferredHolder<Item, Item> CARROT_GUMMY = registerGummy("carrot", Nutrition.CARROT_GUMMY);

	// Farmer's Respite/Respiteful Gummies
	public static final DeferredHolder<Item, Item> GREEN_TEA_GUMMY = registerGummy("green_tea", Nutrition.GREEN_TEA_GUMMY, Modid.FR);
	public static final DeferredHolder<Item, Item> YELLOW_TEA_GUMMY = registerGummy("yellow_tea", Nutrition.YELLOW_TEA_GUMMY, Modid.FR);
	public static final DeferredHolder<Item, Item> BLACK_TEA_GUMMY = registerGummy("black_tea", Nutrition.BLACK_TEA_GUMMY, Modid.FR);
	public static final DeferredHolder<Item, Item> COFFEE_GUMMY = registerGummy("coffee", Nutrition.COFFEE_GUMMY, Modid.FR);

	// My Nether's Delight Gummies
	public static final DeferredHolder<Item, Item> BULLET_PEPPER_GUMMY = registerGummy("bullet_pepper", Nutrition.BULLET_PEPPER_GUMMY, Modid.MND);

	// Neapolitan Gummies
	public static final DeferredHolder<Item, Item> STRAWBERRY_GUMMY = registerGummy("strawberry", Nutrition.STRAWBERRY_GUMMY, Modid.N);
	public static final DeferredHolder<Item, Item> BANANA_GUMMY = registerGummy("banana", Nutrition.BANANA_GUMMY, Modid.N);
	public static final DeferredHolder<Item, Item> VANILLA_GUMMY = registerGummy("vanilla", Nutrition.VANILLA_GUMMY, Modid.N);
	public static final DeferredHolder<Item, Item> MINT_GUMMY = registerGummy("mint", Nutrition.MINT_GUMMY, Modid.N);
	public static final DeferredHolder<Item, Item> ADZUKI_GUMMY = registerItem("adzuki_gummy", () ->
		new AdzukiGummyItem((CRRegistries.itemProps()).food(Nutrition.ADZUKI_GUMMY.food(), Nutrition.ADZUKI_GUMMY.consumable())));
	public static final DeferredHolder<Item, Item> CHOCOLATE_GUMMY = registerGummy("chocolate", Nutrition.CHOCOLATE_GUMMY, Modid.N);

	// Atmospheric Gummies
	public static final DeferredHolder<Item, Item> PASSION_FRUIT_GUMMY = registerGummy("passion_fruit", Nutrition.PASSION_FRUIT_GUMMY, Modid.AT);
	public static final DeferredHolder<Item, Item> YUCCA_GUMMY = registerGummy("yucca", Nutrition.YUCCA_GUMMY, Modid.AT);
	public static final DeferredHolder<Item, Item> ALOE_GUMMY = registerItem("aloe_gummy", () ->
		new AloeGummyItem((CRRegistries.itemProps()).food(Nutrition.ALOE_GUMMY.food(), Nutrition.ALOE_GUMMY.consumable()), Modid.AT));

	// Windswept Gummies
	public static final DeferredHolder<Item, Item> WILD_BERRY_GUMMY = registerGummy("wild_berry", Nutrition.WILD_BERRY_GUMMY, Modid.WS);

	// Seasonals Gummies
	public static final DeferredHolder<Item, Item> PUMPKIN_GUMMY = registerGummy("pumpkin", Nutrition.PUMPKIN_GUMMY, Modid.SEAS);
	public static final DeferredHolder<Item, Item> SWEET_BERRY_GUMMY = registerGummy("sweet_berry", Nutrition.SWEET_BERRY_GUMMY, Modid.SEAS);
	public static final DeferredHolder<Item, Item> BEETROOT_GUMMY = registerGummy("beetroot", Nutrition.BEETROOT_GUMMY, Modid.SEAS);

	// Smidgeon o' Bliss Gummies
	public static final DeferredHolder<Item, Item> PRICKLY_PEAR_GUMMY = registerGummy("prickly_pear", Nutrition.PRICKLY_PEAR_GUMMY, Modid.SOB);
	public static final DeferredHolder<Item, Item> PEANUT_GUMMY = registerGummy("peanut", Nutrition.PEANUT_GUMMY, Modid.SOB);
	public static final DeferredHolder<Item, Item> ASPARAGUS_ASPIC = registerItem("asparagus_aspic", () ->
		new AsparagusAspicItem((CRRegistries.itemProps()).food(Nutrition.ASPARAGUS_ASPIC.food(), Nutrition.ASPARAGUS_ASPIC.consumable()), Modid.SOB));

	// Nirvana Gummies
	public static final DeferredHolder<Item, Item> HEMP_GUMMY = registerItem("hemp_gummy", () ->
		Modid.NIRV.loaded() ?
		new GummyItem((CRRegistries.itemProps()).food(Nutrition.HEMP_GUMMY.food(), Nutrition.HEMP_GUMMY.consumable()), Modid.NIRV) :
		new GummyItem((CRRegistries.itemProps()).food(Nutrition.HEMP_GUMMY.food(), Nutrition.HEMP_GUMMY.consumable()), Modid.NIRV));

	// Spawn Eggs
	public static final DeferredHolder<Item, Item> TIGER_PRAWN_SPAWN_EGG = registerItem("tiger_prawn_spawn_egg", () -> new SpawnEggItem(CRRegistries.itemProps().spawnEgg(CREntities.TIGER_PRAWN.get())));
	public static final DeferredHolder<Item, Item> PLATINUM_BASS_SPAWN_EGG = registerItem("platinum_bass_spawn_egg", () -> new SpawnEggItem(CRRegistries.itemProps().spawnEgg(CREntities.PLATINUM_BASS.get())));
	public static final DeferredHolder<Item, Item> CHIEFTAIN_CRAB_SPAWN_EGG = registerItem("chieftain_crab_spawn_egg", () -> new SpawnEggItem(CRRegistries.itemProps().spawnEgg(CREntities.CHIEFTAIN_CRAB.get())));
	public static final DeferredHolder<Item, Item> URCHIN_SPAWN_EGG = registerItem("urchin_spawn_egg", () -> new SpawnEggItem(CRRegistries.itemProps().spawnEgg(CREntities.URCHIN.get())));
	public static final DeferredHolder<Item, Item> CLAM_SPAWN_EGG = registerItem("clam_spawn_egg", () -> new SpawnEggItem(CRRegistries.itemProps().spawnEgg(CREntities.CLAM.get())));
	public static final DeferredHolder<Item, Item> TIGER_PRAWN_BUCKET = registerItem("tiger_prawn_bucket", () ->
		new MobBucketItem(CREntities.TIGER_PRAWN.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_TADPOLE, (CRRegistries.itemProps()).stacksTo(1).craftRemainder(Items.BUCKET)));
	public static final DeferredHolder<Item, Item> PLATINUM_BASS_BUCKET = registerItem("platinum_bass_bucket", () ->
		new MobBucketItem(CREntities.PLATINUM_BASS.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, (CRRegistries.itemProps()).stacksTo(1).craftRemainder(Items.BUCKET)));
	public static final DeferredHolder<Item, Item> CHIEFTAIN_CRAB_BUCKET = registerItem("chieftain_crab_bucket", () ->
		new MobBucketItem(CREntities.CHIEFTAIN_CRAB.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_AXOLOTL, (CRRegistries.itemProps()).stacksTo(1).craftRemainder(Items.BUCKET)));
	public static final DeferredHolder<Item, Item> URCHIN_BUCKET = registerItem("urchin_bucket", () ->
		new MobBucketItem(CREntities.URCHIN.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_TADPOLE, (CRRegistries.itemProps()).stacksTo(1).craftRemainder(Items.BUCKET)));
	public static final DeferredHolder<Item, Item> CLAM_BUCKET = registerItem("clam_bucket", () ->
		new MobBucketItem(CREntities.CLAM.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_TADPOLE, (CRRegistries.itemProps()).stacksTo(1).craftRemainder(Items.BUCKET)));

	// Let Fish Love
	public static final DeferredHolder<Item, Item> TIGER_PRAWN_ROE = registerItem("tiger_prawn_roe", () ->
		Modid.LFL.loaded() ?
		new Item(CRRegistries.itemProps()) :
		new CompatItem(CRRegistries.itemProps(), Modid.LFL)
	);
	public static final DeferredHolder<Item, Item> PLATINUM_BASS_ROE = registerItem("platinum_bass_roe", () ->
		Modid.LFL.loaded() ?
		new Item(CRRegistries.itemProps()) :
		new CompatItem(CRRegistries.itemProps(), Modid.LFL)
	);

	public static DeferredHolder<Item, Item> registerBlock(DeferredHolder<Block, ? extends Block> block) {
		return registerBlock(Util.name(block), block);
	}

	public static DeferredHolder<Item, Item> registerBlock(String name, DeferredHolder<Block, ? extends Block> block) {
		return registerItem(name, () -> new BlockItem(block.get(), CRRegistries.itemProps().useBlockDescriptionPrefix()));
	}

	public static DeferredHolder<Item, Item> registerGummy(String name, Nutrition.Food food, Modid... modid) {
		return registerItem(name + "_gummy", () ->
			new GummyItem((CRRegistries.itemProps()).food(food.food(), food.consumable()), modid));
	}

	public static DeferredHolder<Item, Item> registerFood(String name, Nutrition.Food food) {
		return registerItem(name, () -> new ConsumableItem((CRRegistries.itemProps().food(food.food(), food.consumable()))));
	}

	public static DeferredHolder<Item, Item> registerFood(String name, Supplier<Item.Properties> properties, boolean hasFoodEffectTooltip, boolean hasCustomTooltip) {
		return registerItem(name, () -> new ConsumableItem(
			CRRegistries.withId(properties.get()),
			hasFoodEffectTooltip,
			hasCustomTooltip
		));
	}

	public static DeferredHolder<Item, Item> registerDrink(String name, Supplier<Item.Properties> properties, boolean hasFoodEffectTooltip, boolean hasCustomTooltip) {
		return registerItem(name, () -> new DrinkableItem(
			CRRegistries.withId(properties.get())
				.stacksTo(16)
				.craftRemainder(Items.GLASS_BOTTLE),
			hasFoodEffectTooltip,
			hasCustomTooltip
		));
	}

	public static DeferredHolder<Item, Item> registerDrink(String name, Supplier<Item.Properties> properties, boolean hasFoodEffectTooltip, boolean hasCustomTooltip, Modid... modid) {
		return registerItem(name, () -> new CompatDrinkable(
			CRRegistries.withId(properties.get())
				.stacksTo(16)
				.craftRemainder(Items.GLASS_BOTTLE),
			hasFoodEffectTooltip,
			hasCustomTooltip,
			modid
		));
	}

	public static DeferredHolder<Item, Item> registerItem(String name, Supplier<Item> item) {
		return CRRegistries.item(name, item);
	}

	public static Item.Properties basicItem() {
		return CRRegistries.withIdIfRegistering(vectorwing.farmersdelight.common.registry.ModItems.basicItem());
	}

	public static Item.Properties bowlFoodItem(FoodProperties food) {
		return CRRegistries.withIdIfRegistering(vectorwing.farmersdelight.common.registry.ModItems.bowlFoodItem(food));
	}

	public static Item.Properties bowlFoodItem(FoodProperties food, @Nullable Consumable consumable) {
		return CRRegistries.withIdIfRegistering(vectorwing.farmersdelight.common.registry.ModItems.bowlFoodItem(food, consumable));
	}

	public static Item.Properties drinkItem() {
		return CRRegistries.withIdIfRegistering(vectorwing.farmersdelight.common.registry.ModItems.drinkItem());
	}

	public static Item.Properties drinkItem(@Nullable Consumable consumable) {
		return CRRegistries.withIdIfRegistering(vectorwing.farmersdelight.common.registry.ModItems.drinkItem(consumable));
	}
}