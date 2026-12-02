package net.brdle.collectorsreap.data;

import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.common.entity.CREntities;
import net.brdle.collectorsreap.compat.Modid;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class CRItemTags {
	// CR
	public static final TagKey<Item> GUMMIES = cr("gummies");
	public static final TagKey<Item> MOB_FEEDABLE_GUMMIES = cr("gummies/mob_feedable");
	public static final TagKey<Item> CHIEFTAIN_CRAB_FOOD = cr("chieftain_crab_food");
	public static final TagKey<Item> DART_SHOOTERS = cr("dart_shooters");
	public static final TagKey<Item> HOT_NETHER_FRUITS = cr("hot_nether_fruits");
	public static final TagKey<Item> LUCUMA_LOGS = cr("lucuma_logs");

	// Common tags
	public static final TagKey<Item> ROE = common("roe");
	public static final TagKey<Item> FISH_ROE = common("roe/fish");
	public static final TagKey<Item> PRAWN_ROE = common("roe/prawn");
	public static final TagKey<Item> STORAGE_BLOCKS_LIME = common("storage_blocks/lime");
	public static final TagKey<Item> STORAGE_BLOCKS_POMEGRANATE = common("storage_blocks/pomegranate");
	public static final TagKey<Item> STORAGE_BLOCKS_STYGIAN_POMEGRANATE = common("storage_blocks/stygian_pomegranate");
	public static final TagKey<Item> STORAGE_BLOCKS_PINK_DRAGON_FRUIT = common("storage_blocks/pink_dragon_fruit");
	public static final TagKey<Item> STORAGE_BLOCKS_LUCUMA = common("storage_blocks/lucuma");
	public static final TagKey<Item> STORAGE_BLOCKS_GILDED_LUCUMA = common("storage_blocks/gilded_lucuma");
	public static final TagKey<Item> FRUITS = common("foods/fruit");
	public static final TagKey<Item> FRUITS_CITRUS = common("foods/fruit/citrus");
	public static final TagKey<Item> FRUITS_BANANA = common("foods/fruit/banana");
	public static final TagKey<Item> FRUITS_STRAWBERRY = common("foods/fruit/strawberry");
	public static final TagKey<Item> FRUITS_POMEGRANATE = common("foods/fruit/pomegranate");
	public static final TagKey<Item> SEEDS_POMEGRANATE = common("seeds/pomegranate");
	public static final TagKey<Item> FRUITS_LIME = common("foods/fruit/lime");
	public static final TagKey<Item> SEEDS_LIME = common("seeds/lime");
	public static final TagKey<Item> FRUITS_DRAGON_FRUIT = common("foods/fruit/dragon_fruit");
	public static final TagKey<Item> SEEDS_DRAGON_FRUIT = common("seeds/dragon_fruit");
	public static final TagKey<Item> FRUITS_LUCUMA = common("foods/fruit/lucuma");
	public static final TagKey<Item> VEGETABLES_BULLET_PEPPER = common("foods/bullet_pepper");
	public static final TagKey<Item> MUSHROOMS_PORTOBELLO = common("mushrooms/portobello");
	public static final TagKey<Item> COOKED_MUSHROOMS = common("foods/cooked_mushroom");
	public static final TagKey<Item> TORTILLA = common("tortilla");
	public static final TagKey<Item> ICE_CUBES = common("ice_cubes");
	public static final TagKey<Item> TEA_LEAVES_GREEN = common("tea_leaves/green");
	public static final TagKey<Item> TEA_LEAVES_YELLOW = common("tea_leaves/yellow");
	public static final TagKey<Item> TEA_LEAVES_BLACK = common("tea_leaves/black");
	public static final TagKey<Item> COFFEE_BEANS = common("coffee_beans");
	public static final TagKey<Item> RAW_CRAB_MEAT = common("raw_crab_meat");
	public static final TagKey<Item> COOKED_CRAB_MEAT = common("cooked_crab_meat");
	public static final TagKey<Item> CLAM = common("clam");
	public static final TagKey<Item> RAW_CLAM = common("raw_clam");
	public static final TagKey<Item> RAW_URCHIN = common("raw_urchin");
	public static final TagKey<Item> RAW_PRAWN = common("raw_prawn");
	public static final TagKey<Item> COOKED_PRAWN = common("cooked_prawn");
	public static final TagKey<Item> RAW_FISHES_PLATINUM_BASS = common("raw_fishes/platinum_bass");
	public static final TagKey<Item> COOKED_FISHES_PLATINUM_BASS = common("cooked_fishes/platinum_bass");
	public static final TagKey<Item> RAW_HOGLIN = common("raw_hoglin");
	public static final TagKey<Item> RAW_STRIDER = common("raw_strider");
	public static final TagKey<Item> COOKIES = common("foods/cookie");
	public static final TagKey<Item> CHEESE = common("foods/cheese");
	public static final TagKey<Item> CHEESE_MILD = common("cheese/mild");
	public static final TagKey<Item> CHEESE_MILD_CREAM = common("cheese/mild/cream");
	public static final TagKey<Item> CHEESE_SPICY = common("cheese/spicy");
	public static final TagKey<Item> CHEESE_SWEET = common("cheese/sweet");
	public static final TagKey<Item> CONDENSED_MILK = common("condensed_milk");
	public static final TagKey<Item> NUGGETS_COPPER = common("nuggets/copper");
	public static final TagKey<Item> JUICES = common("juices");
	public static final TagKey<Item> JUICES_LIME = common("juices/lime");
	public static final TagKey<Item> NUTS = common("nuts");
	public static final TagKey<Item> COOKED_NUTS = common("cooked_nuts");
	public static final TagKey<Item> ROPES = common("ropes");
	public static final TagKey<Item> STRAW = common("straw");

	// Diet
	public static final TagKey<Item> DIET_FRUITS = Util.it("diet", "fruits");
	public static final TagKey<Item> DIET_VEGETABLES = Util.it("diet", "vegetables");
	public static final TagKey<Item> DIET_PROTEINS = Util.it("diet", "proteins");
	public static final TagKey<Item> SPECIAL_FOOD = Util.it("diet", "special_food");

	// Neapolitan
	public static final TagKey<Item> ICE_CREAM = common("foods/ice_cream");
	public static final TagKey<Item> DRIED_VANILLA_PODS = Util.it("neapolitan", "dried_vanilla_pods");
	public static final TagKey<Item> CHOCOLATE_BAR = common("foods/chocolate_bar");
	public static final TagKey<Item> MINT_LEAVES = Util.it("neapolitan", "mint_leaves");
	public static final TagKey<Item> ROASTED_ADZUKI_BEANS = Util.it("neapolitan", "roasted_adzuki_beans");

	// Brewin and Chewin
	public static final TagKey<Item> FERMENTED_DRINKS = Util.it("brewinandchewin", "fermented_drinks");

	// Atmospheric
	public static final TagKey<Item> ALOE_LEAVES = Util.it("atmospheric", "aloe_leaves");
	public static final TagKey<Item> PASSION_FRUIT = Util.it("atmospheric", "passion_fruit");
	public static final TagKey<Item> YUCCA_FRUIT = Util.it("atmospheric", "yucca_fruit");
	public static final TagKey<Item> COCHINEAL_FOOD = Util.it("atmospheric", "cochineal_food");

	// Autumnity
	public static final TagKey<Item> SNAIL_SNACKS = Util.it("autumnity", "snail_snacks");

	// Seasonals
	public static final TagKey<Item> PUMPKIN_PUREE = Util.it("seasonals", "pumpkin_puree");

	// Serene Seasons
	public static final TagKey<Item> WINTER_CROPS = Util.it("sereneseasons", "winter_crops");
	public static final TagKey<Item> SUMMER_CROPS = Util.it("sereneseasons", "summer_crops");
	public static final TagKey<Item> AUTUMN_CROPS = Util.it("sereneseasons", "autumn_crops");
	public static final TagKey<Item> SPRING_CROPS = Util.it("sereneseasons", "spring_crops");

	// SAS
	public static final TagKey<Item> BURGER_BUN = Util.it("some_assembly_required", "burger_bun");

	// Supplementaries
	public static final TagKey<Item> FLOWER_BOX_PLANTABLE = Util.it("supplementaries", "flower_box_plantable");
	public static final TagKey<Item> SUPP_COOKIES = Util.it("supplementaries", "cookies");

	// Let Fish Love
	public static final TagKey<Item> FISH_FOOD_PLATINUM_BASS = Util.it("letfishlove",
		"fish_food/" + CollectorsReap.MODID + "/" + CREntities.PLATINUM_BASS.getId().getPath());
	public static final TagKey<Item> FISH_FOOD_TIGER_PRAWN = Util.it("letfishlove",
		"fish_food/" + CollectorsReap.MODID + "/" + CREntities.TIGER_PRAWN.getId().getPath());

	private static TagKey<Item> cr(String name) {
		return Modid.CR.it(name);
	}

	public static TagKey<Item> common(String name) {
		return Modid.LOADER.it(name);
	}
}
