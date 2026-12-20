package net.brdle.collectorsreap.data.gen;

import net.brdle.collectorsreap.common.registry.CRRegistries;
import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.common.block.CRBlocks;
import net.brdle.collectorsreap.common.item.CRItems;
import net.brdle.collectorsreap.compat.Modid;
import net.brdle.collectorsreap.data.CRItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagEntry;
import net.neoforged.neoforge.common.data.BlockTagCopyingItemTagProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.common.tag.ModTags;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;

public class CRItemTagProvider extends BlockTagCopyingItemTagProvider {
	// Blueprint, Woodworks, Boatload
	private static final TagKey<Item> FURNACE_BOATS = tag("boatload", "furnace_boats");
	private static final TagKey<Item> LARGE_BOATS = tag("boatload", "large_boats");
	private static final TagKey<Item> LEAF_PILES = tag("woodworks", "leaf_piles");
	private static final TagKey<Item> WOODEN_BOARDS = tag("woodworks", "wooden_boards");
	private static final TagKey<Item> WOODEN_BEEHIVES = tag("blueprint", "wooden_beehives");
	private static final TagKey<Item> WOODEN_LADDERS = tag("blueprint", "wooden_ladders");
	private static final TagKey<Item> WOODEN_BOOKSHELVES = tag("blueprint", "wooden_bookshelves");
	private static final TagKey<Item> WOODEN_CHISELED_BOOKSHELVES = tag("blueprint", "wooden_chiseled_bookshelves");
	private static final TagKey<Item> WOODEN_CHESTS = tag("blueprint", "wooden_chests");
	private static final TagKey<Item> WOODEN_TRAPPED_CHESTS = tag("blueprint", "wooden_trapped_chests");

	public CRItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, CompletableFuture<TagsProvider.TagLookup<Block>> blockTagProvider) {
		super(output, provider, blockTagProvider, CollectorsReap.MODID);
	}

	private static TagKey<Item> tag(String namespace, String path) {
		return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(namespace, path));
	}

	@Override
	protected void addTags(HolderLookup.@NotNull Provider provider) {
		CRRegistries.ITEMS.getEntries().forEach(entry -> {
			if (CRRegistries.isFood(entry.getKey())) {
				this.tag(Tags.Items.FOODS).add(entry.get());
				net.minecraft.world.item.ItemStackTemplate template = entry.get().getCraftingRemainder();
				Item remainder = template == null ? null : template.item().value();
				if (remainder == Items.BOWL || remainder == Modid.MD.item("copper_cup", Items.BOWL)) {
					this.tag(ModTags.Items.MEALS).add(entry.get());
				}
			}
		});
		this.addPreparedFoodTags();
		this.tag(Tags.Items.FOODS).addTag(CRItemTags.FRUITS);
		this.tag(Tags.Items.FOODS_CANDY).addTag(CRItemTags.GUMMIES).add(CRItems.CANDIED_LIME.get(), CRItems.CHOCOLATE_ARILS.get());
		this.tag(Tags.Items.FOODS).addTag(CRItemTags.FERMENTED_DRINKS);
		this.tag(Tags.Items.FOODS_FRUIT).add(CRItems.LIME_SLICE.get(), CRItems.STYGIAN_POMEGRANATE.get(), CRItems.GILDED_LUCUMA.get(), CRItems.DRIED_PINK_DRAGON_FRUIT.get());
		this.tag(Tags.Items.FOODS_GOLDEN).add(CRItems.GILDED_LUCUMA.get());
		this.tag(Tags.Items.FOODS_BREAD).add(CRItems.LUCUMA_BREAD.get());
		this.tag(Tags.Items.FOODS_RAW_MEAT).addTag(CRItemTags.RAW_CLAM).addTag(CRItemTags.RAW_PRAWN).addTag(CRItemTags.RAW_URCHIN).add(TagEntry.optionalTag(CRItemTags.RAW_CRAB_MEAT.location()));
		this.tag(Tags.Items.FOODS_COOKED_MEAT).addTag(CRItemTags.COOKED_PRAWN).addTag(CRItemTags.COOKED_CRAB_MEAT);
		this.tag(Tags.Items.FOODS_RAW_FISH).add(CRItems.PLATINUM_BASS_HEAD.get());
		this.tag(Tags.Items.FOODS_COOKED_FISH).add(CRItems.COOKED_PLATINUM_BASS_HEAD.get());
		this.tag(Tags.Items.FOODS_EDIBLE_WHEN_PLACED).add(CRItems.LIME_PIE.get(), CRItems.PORTOBELLO_QUICHE.get(), CRItems.PANETTONE.get(), CRItems.LIME_CAKE.get(), CRItems.POMEGRANATE_CAKE.get(), CRItems.PINK_DRAGON_FRUIT_CAKE.get(), CRItems.LUCUMA_CAKE.get());
		this.tag(Tags.Items.FOODS_PIE).add(CRItems.LIME_PIE_SLICE.get(), CRItems.PORTOBELLO_QUICHE_SLICE.get());
		this.tag(Tags.Items.FOODS_SOUP).add(CRItems.PORTOBELLO_RICE_SOUP.get(), CRItems.DRAGON_STEW.get(), CRItems.LUCUMA_GAZPACHO.get(), CRItems.CLAM_CHOWDER.get(), CRItems.CLAM_MEATBALL_STEW.get());
		this.tag(Tags.Items.DRINKS).addTag(ModTags.Items.DRINKS).addTag(CRItemTags.common("drinks/milkshake"));
		this.tag(Tags.Items.DRINKS_JUICE).addTag(CRItemTags.JUICES).add(CRItems.BERRY_LIMEADE.get(), CRItems.PINK_LIMEADE.get(), CRItems.MINT_LIMEADE.get(), CRItems.DRAGONS_PASSION.get());
		this.tag(CRItemTags.common("drinks/milkshake")).add(CRItems.LIME_MILKSHAKE.get(), CRItems.POMEGRANATE_MILKSHAKE.get(), CRItems.PINK_DRAGON_FRUIT_MILKSHAKE.get(), CRItems.LUCUMA_MILKSHAKE.get());
		// Neapolitan uses flat fruit tags, Delightful uses subtypes
		this.tag(CRItemTags.FRUITS_BANANA).add(TagEntry.optionalTag(Util.rl("c:foods/banana")));
		this.tag(CRItemTags.FRUITS_STRAWBERRY).add(TagEntry.optionalTag(Util.rl("c:foods/strawberry")));
		// Collector's Reap
		this.tag(CRItemTags.LUCUMA_LOGS)
			.add(CRBlocks.LUCUMA_LOG.get().asItem())
			.add(CRBlocks.LUCUMA_WOOD.get().asItem())
			.add(CRBlocks.STRIPPED_LUCUMA_LOG.get().asItem())
			.add(CRBlocks.STRIPPED_LUCUMA_WOOD.get().asItem());
		this.tag(CRItemTags.DART_SHOOTERS)
			.add(Items.BAMBOO)
			.add(TagEntry.optionalElement(Modid.MND.rl("powder_cannon")));
		this.tag(CRItemTags.MOB_FEEDABLE_GUMMIES)
			.add(CRItems.HEMP_GUMMY.get());
		this.tag(CRItemTags.GUMMIES)
			.addTag(CRItemTags.MOB_FEEDABLE_GUMMIES)
			.add(CRItems.LIME_GUMMY.get())
			.add(CRItems.POMEGRANATE_GUMMY.get())
			.add(CRItems.PINK_DRAGON_FRUIT_GUMMY.get())
			.add(CRItems.LUCUMA_GUMMY.get())
			.add(CRItems.MELON_GUMMY.get())
			.add(CRItems.APPLE_GUMMY.get())
			.add(CRItems.GLOW_BERRY_GUMMY.get())
			.add(CRItems.CARROT_GUMMY.get())
			.add(CRItems.BANANA_GUMMY.get())
			.add(CRItems.VANILLA_GUMMY.get())
			.add(CRItems.CHOCOLATE_GUMMY.get())
			.add(CRItems.STRAWBERRY_GUMMY.get())
			.add(CRItems.MINT_GUMMY.get())
			.add(CRItems.ADZUKI_GUMMY.get())
			.add(CRItems.PUMPKIN_GUMMY.get())
			.add(CRItems.SWEET_BERRY_GUMMY.get())
			.add(CRItems.BEETROOT_GUMMY.get())
			.add(CRItems.ALOE_GUMMY.get())
			.add(CRItems.WILD_BERRY_GUMMY.get())
			.add(CRItems.PASSION_FRUIT_GUMMY.get())
			.add(CRItems.YUCCA_GUMMY.get())
			.add(CRItems.GREEN_TEA_GUMMY.get())
			.add(CRItems.YELLOW_TEA_GUMMY.get())
			.add(CRItems.BLACK_TEA_GUMMY.get())
			.add(CRItems.COFFEE_GUMMY.get())
			.add(CRItems.BULLET_PEPPER_GUMMY.get())
			.add(CRItems.PRICKLY_PEAR_GUMMY.get())
			.add(CRItems.PEANUT_GUMMY.get())
			.add(CRItems.ASPARAGUS_ASPIC.get());
		this.tag(CRItemTags.CHIEFTAIN_CRAB_FOOD)
			.addTag(CRItemTags.CLAM)
			.addTag(CRItemTags.RAW_CLAM);

		// Minecraft
		this.tag(ItemTags.LOGS_THAT_BURN).addTag(CRItemTags.LUCUMA_LOGS);
		this.tag(ItemTags.PLANKS).add(CRBlocks.LUCUMA_PLANKS.get().asItem());
		this.tag(ItemTags.WOODEN_STAIRS).add(CRBlocks.LUCUMA_STAIRS.get().asItem());
		this.tag(ItemTags.WOODEN_SLABS).add(CRBlocks.LUCUMA_SLAB.get().asItem());
		this.tag(ItemTags.WOODEN_FENCES).add(CRBlocks.LUCUMA_FENCE.get().asItem());
		this.tag(ItemTags.FENCE_GATES).add(CRBlocks.LUCUMA_FENCE_GATE.get().asItem());
		this.tag(ItemTags.WOODEN_DOORS).add(CRBlocks.LUCUMA_DOOR.get().asItem());
		this.tag(ItemTags.WOODEN_TRAPDOORS).add(CRBlocks.LUCUMA_TRAPDOOR.get().asItem());
		this.tag(ItemTags.WOODEN_PRESSURE_PLATES).add(CRBlocks.LUCUMA_PRESSURE_PLATE.get().asItem());
		this.tag(ItemTags.WOODEN_BUTTONS).add(CRBlocks.LUCUMA_BUTTON.get().asItem());
		this.tag(ItemTags.SIGNS).add(CRBlocks.LUCUMA_SIGN.get().asItem());
		this.tag(ItemTags.HANGING_SIGNS).add(CRBlocks.LUCUMA_HANGING_SIGN.get().asItem());
		this.tag(ItemTags.BOATS).add(CRItems.LUCUMA_BOAT.get());
		this.tag(ItemTags.CHEST_BOATS).add(CRItems.LUCUMA_CHEST_BOAT.get());
		this.tag(ItemTags.SAPLINGS).add(CRBlocks.LUCUMA_SAPLING.get().asItem());
		this.tag(ItemTags.LEAVES).add(CRBlocks.LUCUMA_LEAVES.get().asItem());

		this.tag(ItemTags.SMALL_FLOWERS)
			.add(CRBlocks.DRAGON_BUSH.get().asItem())
			.add(CRBlocks.DAMSELFLOWER.get().asItem())
			.add(CRBlocks.MOONTEAR.get().asItem())
			.add(CRBlocks.SKULL_LILY.get().asItem());
		this.tag(ItemTags.FLOWERS)
			.add(CRBlocks.BULBOUS_ROSE.get().asItem())
			.add(CRBlocks.HEARTPETALS.get().asItem());
		this.tag(ItemTags.TRIM_MATERIALS).add(CRItems.LUNAR_PEARL.get());
		this.tag(ItemTags.WALLS)
			.add(CRBlocks.URCHIN_TEST_BRICK_WALL.get().asItem())
			.add(CRBlocks.URCHIN_TEST_TILE_WALL.get().asItem());
		this.tag(ItemTags.SLABS)
			.add(CRBlocks.URCHIN_TEST_BRICK_SLAB.get().asItem())
			.add(CRBlocks.URCHIN_TEST_TILE_SLAB.get().asItem());
		this.tag(ItemTags.STAIRS)
			.add(CRBlocks.URCHIN_TEST_BRICK_STAIRS.get().asItem())
			.add(CRBlocks.URCHIN_TEST_TILE_STAIRS.get().asItem());
		this.tag(ItemTags.PIGLIN_LOVED).add(CRItems.GILDED_LUCUMA.get());

		// Fish
		this.tag(ItemTags.FISHES).add(CRItems.PLATINUM_BASS.get());
		this.tag(net.neoforged.neoforge.common.Tags.Items.FOODS_RAW_FISH).addTag(CRItemTags.RAW_FISHES_PLATINUM_BASS);
		this.tag(net.neoforged.neoforge.common.Tags.Items.FOODS_COOKED_FISH).addTag(CRItemTags.COOKED_FISHES_PLATINUM_BASS);
		this.tag(CRItemTags.FISH_ROE)
			.add(CRItems.PLATINUM_BASS_ROE.get())
			.add(TagEntry.optionalElement(Modid.LFL.rl("tropical_fish_roe")))
			.add(TagEntry.optionalElement(Modid.LFL.rl("salmon_roe")))
			.add(TagEntry.optionalElement(Modid.LFL.rl("pufferfish_roe")))
			.add(TagEntry.optionalElement(Modid.LFL.rl("cod_roe")))
			.add(TagEntry.optionalElement(Modid.LMFL.rl("lanternfish_roe")))
			.add(TagEntry.optionalElement(Modid.LMFL.rl("catfish_roe")))
			.add(TagEntry.optionalElement(Modid.LMFL.rl("bass_roe")))
			.add(TagEntry.optionalElement(Modid.LMFL.rl("pike_roe")))
			.add(TagEntry.optionalElement(Modid.LMFL.rl("lionfish_roe")))
			.add(TagEntry.optionalElement(Modid.LMFL.rl("perch_roe")));
		this.tag(CRItemTags.PRAWN_ROE)
			.add(CRItems.TIGER_PRAWN_ROE.get());
		this.tag(CRItemTags.ROE)
			.addTag(CRItemTags.FISH_ROE)
			.addTag(CRItemTags.PRAWN_ROE);

		// Blueprint
		this.tag(FURNACE_BOATS).add(CRItems.LUCUMA_FURNACE_BOAT.get());
		this.tag(LARGE_BOATS).add(CRItems.LARGE_LUCUMA_BOAT.get());
		this.tag(LEAF_PILES).add(CRBlocks.LUCUMA_LEAF_PILE.get().asItem());
		this.tag(WOODEN_BEEHIVES).add(CRBlocks.LUCUMA_BEEHIVE.get().asItem());
		this.tag(WOODEN_LADDERS).add(CRBlocks.LUCUMA_LADDER.get().asItem());
		this.tag(WOODEN_BOOKSHELVES).add(CRBlocks.LUCUMA_BOOKSHELF.get().asItem());
		this.tag(WOODEN_CHISELED_BOOKSHELVES).add(CRBlocks.CHISELED_LUCUMA_BOOKSHELF.get().asItem());
		this.tag(WOODEN_BOARDS).add(CRBlocks.LUCUMA_BOARDS.get().asItem());
		this.tag(WOODEN_CHESTS).add(CRBlocks.LUCUMA_CHEST.get().asItem());
		this.tag(WOODEN_TRAPPED_CHESTS).add(CRBlocks.TRAPPED_LUCUMA_CHEST.get().asItem());

		// Stardew Fishing
		this.tag(Modid.SF.it("starts_minigame"))
			.add(CRItems.TIGER_PRAWN.get());

		// Farmer's Delight
		this.tag(ModTags.Items.CABINETS_WOODEN).add(CRBlocks.LUCUMA_CABINET.get().asItem());
		this.tag(ModTags.Items.WILD_CROPS)
			.add(CRBlocks.DRAGON_BUSH.get().asItem());
		this.tag(ModTags.Items.DRINKS)
			.addTag(CRItemTags.JUICES)
			.addTag(CRItemTags.FERMENTED_DRINKS)
			.add(CRItems.DRAGONS_PASSION.get())
			.add(CRItems.BERRY_LIMEADE.get())
			.add(CRItems.PINK_LIMEADE.get())
			.add(CRItems.MINT_LIMEADE.get())
			.add(CRItems.LIME_GREEN_TEA.get())
			.add(CRItems.POMEGRANATE_BLACK_TEA.get())
			.add(CRItems.VERNAL_PURGE.get())
			.add(CRItems.STRONG_VERNAL_PURGE.get())
			.add(CRItems.LIMBO_BREW.get())
			.add(CRItems.LONG_LIMBO_BREW.get())
			.add(CRItems.STRONG_LIMBO_BREW.get())
			.add(CRItems.SWEET_RECOVERY.get())
			.add(CRItems.LONG_SWEET_RECOVERY.get())
			.add(CRItems.STRONG_SWEET_RECOVERY.get())
			.add(CRItems.POMEGRANATE_SMOOTHIE.get());

		// Brewin and Chewin
		this.tag(CRItemTags.FERMENTED_DRINKS)
			.add(CRItems.DEIFIC_BLOOD.get())
			.add(CRItems.HERMITS_SOUR.get())
			.add(CRItems.ROSE_MOON.get())
			.add(CRItems.REANIMATORS_GARDEN.get())
			.add(CRItems.HEAVENS_CREAM.get());

		// Neapolitan
		this.addSelf(CRItemTags.DRIED_VANILLA_PODS);
		this.tag(CRItemTags.CHOCOLATE_BAR).add(TagEntry.optionalElement(Modid.N.rl("chocolate_bar")));
		this.addSelf(CRItemTags.MINT_LEAVES);
		this.addSelf(CRItemTags.ROASTED_ADZUKI_BEANS);
		this.tag(CRItemTags.ICE_CREAM)
			.add(CRItems.LIME_ICE_CREAM.get())
			.add(CRItems.POMEGRANATE_ICE_CREAM.get())
			.add(CRItems.PINK_DRAGON_FRUIT_ICE_CREAM.get())
			.add(CRItems.LUCUMA_ICE_CREAM.get())
			.add(CRItems.SUNNY_ICE_CREAM.get());

		// Common tags
		this.tag(Tags.Items.FENCE_GATES_WOODEN).add(CRBlocks.LUCUMA_FENCE_GATE.get().asItem());
		this.tag(CRItemTags.STORAGE_BLOCKS_LIME).add(CRBlocks.LIME_CRATE.get().asItem());
		this.tag(CRItemTags.STORAGE_BLOCKS_POMEGRANATE).add(CRBlocks.POMEGRANATE_CRATE.get().asItem());
		this.tag(CRItemTags.STORAGE_BLOCKS_STYGIAN_POMEGRANATE).add(CRBlocks.STYGIAN_POMEGRANATE_CRATE.get().asItem());
		this.tag(CRItemTags.STORAGE_BLOCKS_PINK_DRAGON_FRUIT).add(CRBlocks.PINK_DRAGON_FRUIT_CRATE.get().asItem());
		this.tag(CRItemTags.STORAGE_BLOCKS_LUCUMA).add(CRBlocks.LUCUMA_CRATE.get().asItem());
		this.tag(CRItemTags.STORAGE_BLOCKS_GILDED_LUCUMA).add(CRBlocks.GILDED_LUCUMA_CRATE.get().asItem());
		this.tag(Tags.Items.STORAGE_BLOCKS)
			.addTag(CRItemTags.STORAGE_BLOCKS_LIME)
			.addTag(CRItemTags.STORAGE_BLOCKS_POMEGRANATE)
			.addTag(CRItemTags.STORAGE_BLOCKS_STYGIAN_POMEGRANATE)
			.addTag(CRItemTags.STORAGE_BLOCKS_PINK_DRAGON_FRUIT)
			.addTag(CRItemTags.STORAGE_BLOCKS_LUCUMA)
			.addTag(CRItemTags.STORAGE_BLOCKS_GILDED_LUCUMA);
		this.tag(CRItemTags.CHEESE_MILD_CREAM).add(CRItems.CREAM_CHEESE.get());
		this.tag(CRItemTags.CHEESE_MILD)
			.addTag(CRItemTags.CHEESE_MILD_CREAM)
			.add(TagEntry.optionalElement(Modid.BC.rl("flaxen_cheese_wedge")));
		this.tag(CRItemTags.CHEESE_SPICY).add(TagEntry.optionalElement(Modid.BC.rl("scarlet_cheese_wedge")));
		this.tag(CRItemTags.CHEESE_SWEET).add(TagEntry.optionalElement(Modid.SOB.rl("eumozz_cheese_wedge")));
		this.tag(CRItemTags.CHEESE)
			.addTag(CRItemTags.CHEESE_MILD)
			.addTag(CRItemTags.CHEESE_SPICY)
			.addTag(CRItemTags.CHEESE_SWEET)
			.add(TagEntry.optionalTag(Modid.BC.rl("foods/cheese_wedge")));
		this.tag(CRItemTags.common("foods/fruit/dragonfruit"))
			.add(CRItems.PINK_DRAGON_FRUIT.get(), CRItems.DRIED_PINK_DRAGON_FRUIT.get())
			.add(TagEntry.optionalElement(Modid.AT.rl("dragon_fruit")))
			.add(TagEntry.optionalElement(Util.rl("pamhc2trees", "dragonfruititem")));
		this.tag(CRItemTags.FRUITS_DRAGON_FRUIT).addTag(CRItemTags.common("foods/fruit/dragonfruit"));
		this.tag(CRItemTags.common("foods/fruit/prickly_pear"))
			.add(TagEntry.optionalElement(Modid.SOB.rl("prickly_pear")))
			.add(TagEntry.optionalElement(Modid.ECO.rl("prickly_pear")));
		this.tag(CRItemTags.common("foods/lime")).add(CRItems.LIME.get(), CRItems.LIME_SLICE.get());
		this.tag(CRItemTags.common("foods/pomegranate")).add(CRItems.POMEGRANATE.get(), CRItems.POMEGRANATE_SLICE.get(), CRItems.STYGIAN_POMEGRANATE.get());
		this.tag(CRItemTags.common("foods/lucuma")).add(CRItems.LUCUMA.get(), CRItems.GILDED_LUCUMA.get());
		this.tag(CRItemTags.common("foods/dragon_fruit")).add(CRItems.PINK_DRAGON_FRUIT.get(), CRItems.DRIED_PINK_DRAGON_FRUIT.get());
		this.tag(CRItemTags.common("foods/apple")).add(CRItems.SHIMMERING_APPLE.get());
		for (String fruit : new String[]{"lime", "pomegranate", "lucuma", "dragon_fruit", "apple"}) {
			this.tag(CRItemTags.common("foods/fruit/" + fruit)).add(TagEntry.optionalTag(Util.rl("c", "foods/" + fruit)));
		}
		this.tag(CRItemTags.FRUITS_CITRUS)
			.addTag(CRItemTags.FRUITS_LIME)
			.add(TagEntry.optionalTag(Modid.LOADER.rl("foods/fruit/lemon")));
		this.tag(CRItemTags.FRUITS)
			.addTag(CRItemTags.FRUITS_CITRUS)
			.addTag(CRItemTags.FRUITS_POMEGRANATE)
			.addTag(CRItemTags.FRUITS_LUCUMA)
			.addTag(CRItemTags.FRUITS_DRAGON_FRUIT)
			.addTag(CRItemTags.common("foods/fruit/apple"));
		this.tag(CRItemTags.SEEDS_LIME).add(CRItems.LIME_SEEDS.get());
		this.tag(CRItemTags.SEEDS_POMEGRANATE).add(CRItems.POMEGRANATE_SEEDS.get());
		this.tag(CRItemTags.SEEDS_DRAGON_FRUIT).add(CRItems.DRAGON_FRUIT_SEEDS.get());
		this.tag(Tags.Items.SEEDS)
			.addTag(CRItemTags.SEEDS_LIME)
			.addTag(CRItemTags.SEEDS_POMEGRANATE)
			.addTag(CRItemTags.SEEDS_DRAGON_FRUIT)
			.add(CRItems.DAMSELFLOWER_SEEDS.get())
			.add(CRItems.MOONTEAR_SEEDS.get())
			.add(CRItems.SKULL_LILY_SEEDS.get())
			.add(CRItems.BULBOUS_ROSE_SEEDS.get())
			.add(CRItems.HEARTPETALS_SEEDS.get());
		this.tag(CRItemTags.VEGETABLES_BULLET_PEPPER).add(TagEntry.optionalElement(Modid.MND.rl("bullet_pepper")));
		this.tag(CRItemTags.TORTILLA).add(TagEntry.optionalElement(Modid.CD.rl("tortilla")));
		this.tag(CRItemTags.RAW_CRAB_MEAT)
			.add(TagEntry.optionalElement(Modid.Q.rl("crab_leg")));
		this.tag(CRItemTags.COOKED_CRAB_MEAT)
			.add(CRItems.CHIEFTAIN_CRAB_MEAT.get())
			.add(CRItems.CHIEFTAIN_LEG.get())
			.add(TagEntry.optionalElement(Modid.CRAB.rl("crab_legs")))
			.add(TagEntry.optionalElement(Modid.ECO.rl("crab_meat")))
			.add(TagEntry.optionalElement(Modid.Q.rl("cooked_crab_leg")));
		this.tag(CRItemTags.CLAM)
			.add(CRItems.CLAM.get())
			.add(TagEntry.optionalElement(Modid.CRAB.rl("clam")));
		this.tag(CRItemTags.RAW_CLAM)
			.add(CRItems.CLAM_MEAT.get())
			.add(TagEntry.optionalElement(Modid.CRAB.rl("raw_clam_meat")));
		this.tag(CRItemTags.RAW_URCHIN).add(CRItems.UNI.get());
		this.tag(CRItemTags.RAW_PRAWN)
			.add(CRItems.TIGER_PRAWN.get());
		this.tag(CRItemTags.COOKED_PRAWN)
			.add(CRItems.COOKED_TIGER_PRAWN.get());
		this.tag(CRItemTags.RAW_FISHES_PLATINUM_BASS)
			.add(CRItems.PLATINUM_BASS.get())
			.add(CRItems.PLATINUM_BASS_SLICE.get());
		this.tag(CRItemTags.COOKED_FISHES_PLATINUM_BASS)
			.add(CRItems.COOKED_PLATINUM_BASS.get())
			.add(CRItems.COOKED_PLATINUM_BASS_SLICE.get());
		this.tag(CRItemTags.HOT_NETHER_FRUITS)
			.add(TagEntry.optionalTag(Modid.MND.rl("bullet_pepper")))
			.add(TagEntry.optionalElement(Modid.ND.rl("propelpearl")));
		this.tag(CRItemTags.RAW_HOGLIN)
			.add(TagEntry.optionalTag(Modid.LOADER.rl("hoglin_loin")))
			.add(TagEntry.optionalTag(Modid.MND.rl("raw_hoglin")))
			.add(TagEntry.optionalElement(Modid.ND.rl("hoglin_loin")));
		this.tag(CRItemTags.RAW_STRIDER)
			.add(TagEntry.optionalTag(Modid.MND.rl("strider_meats")))
			.add(TagEntry.optionalTag(Modid.ND.rl("raw_strider")));
		this.tag(CRItemTags.COOKIES)
			.add(Items.COOKIE)
			.add(ModItems.HONEY_COOKIE.get())
			.add(ModItems.SWEET_BERRY_COOKIE.get())
			.add(CRItems.LIME_COOKIE.get());
		this.tag(CRItemTags.SUPP_COOKIES)
			.addTag(CRItemTags.COOKIES);
		this.tag(Tags.Items.EGGS)
			.add(Items.TURTLE_EGG)
			.add(TagEntry.optionalElement(Modid.SM.rl("tortoise_egg")))
			.add(TagEntry.optionalElement(Modid.NA.rl("tortoise_egg")))
			.add(TagEntry.optionalElement(Modid.NA.rl("duck_egg")))
			.add(TagEntry.optionalElement(Modid.AUT.rl("turkey_egg")))
			.add(TagEntry.optionalElement(Modid.DA.rl("quail_egg")));
		this.tag(CRItemTags.JUICES_LIME)
			.add(CRItems.LIMEADE.get())
			.add(CRItems.STRONG_LIMEADE.get())
			.add(TagEntry.optionalTag(Modid.LOADER.rl("juices/lime_juice")));
		this.tag(CRItemTags.JUICES)
			.addTag(CRItemTags.JUICES_LIME)
			.add(ModItems.MELON_JUICE.get());
		this.tag(CRItemTags.CONDENSED_MILK).add(TagEntry.optionalElement(Modid.COS.rl("condensed_milk_bottle")));
		this.tag(CRItemTags.common("foods/asparagus")).add(TagEntry.optionalElement(Modid.SOB.rl("asparagus")));
		this.tag(CRItemTags.common("foods/ginger")).add(TagEntry.optionalElement(Modid.WS.rl("ginger_root")));
		this.tag(CRItemTags.common("foods/fruit/wild_berries")).add(TagEntry.optionalElement(Modid.WS.rl("wild_berries")));
		this.tag(CRItemTags.common("nuts/peanut")).add(TagEntry.optionalElement(Modid.SOB.rl("peanut")));
		this.tag(CRItemTags.NUTS)
			.add(TagEntry.optionalElement(Modid.WS.rl("chestnuts")))
			.add(TagEntry.optionalElement(Modid.SOB.rl("peanut")))
			.add(TagEntry.optionalElement(Modid.ECO.rl("walnut")));
		this.tag(CRItemTags.COOKED_NUTS)
			.add(TagEntry.optionalElement(Modid.WS.rl("roasted_chestnuts")))
			.add(TagEntry.optionalElement(Modid.SOB.rl("roasted_peanuts")));
		this.tag(CRItemTags.ROPES)
			.add(ModItems.ROPE.get())
			.add(TagEntry.optionalElement(Modid.SUP.rl("rope")))
			.add(TagEntry.optionalElement(Modid.Q.rl("rope")));
		this.tag(CRItemTags.STRAW)
			.add(ModItems.STRAW.get())
			.add(TagEntry.optionalTag(Modid.SUP.rl("straw")))
			.add(TagEntry.optionalElement(Modid.SUP.rl("flax")));
		this.tag(CRItemTags.MUSHROOMS_PORTOBELLO).add(CRItems.PORTOBELLO.get());
		this.tag(Tags.Items.MUSHROOMS).addTag(CRItemTags.MUSHROOMS_PORTOBELLO);
		this.tag(CRItemTags.COOKED_MUSHROOMS)
			.add(CRItems.BAKED_PORTOBELLO_CAP.get())
			.add(TagEntry.optionalElement(Modid.COS.rl("roasted_mushroom")));

		// Diet
		this.tag(CRItemTags.DIET_FRUITS)
			.add(CRItems.LIME.get())
			.add(CRItems.POMEGRANATE.get())
			.add(CRItems.STYGIAN_POMEGRANATE.get(), CRItems.LIME_SLICE.get(), CRItems.POMEGRANATE_SLICE.get(),
				CRItems.LUCUMA.get(), CRItems.GILDED_LUCUMA.get(), CRItems.PINK_DRAGON_FRUIT.get(),
				CRItems.DRIED_PINK_DRAGON_FRUIT.get(), CRItems.SHIMMERING_APPLE.get());
		this.tag(CRItemTags.DIET_PROTEINS)
			.add(CRItems.PLATINUM_BASS_HEAD.get())
			.add(CRItems.TIGER_PRAWN.get())
			.add(CRItems.UNI.get())
			.add(CRItems.CLAM_MEAT.get())
			.add(CRItems.CHIEFTAIN_CLAW.get())
			.add(CRItems.CHIEFTAIN_LEG.get())
			.add(CRItems.CRAB_MISO.get());
		this.tag(CRItemTags.DIET_VEGETABLES)
			.add(CRItems.CRAB_MISO.get());
		this.tag(CRItemTags.SPECIAL_FOOD)
			.add(CRItems.PORTOBELLO_QUICHE.get())
			.add(CRItems.LIME_PIE.get())
			.add(CRItems.LIME_CAKE.get())
			.add(CRItems.POMEGRANATE_CAKE.get())
			.add(CRItems.PINK_DRAGON_FRUIT_CAKE.get())
			.add(CRItems.LUCUMA_CAKE.get())
			.add(CRItems.PANETTONE.get());

		// Atmospheric
		this.addSelf(CRItemTags.ALOE_LEAVES);
		this.addSelf(CRItemTags.YUCCA_FRUIT);
		this.addSelf(CRItemTags.PASSION_FRUIT);
		this.tag(CRItemTags.COCHINEAL_FOOD).addTag(CRItemTags.FRUITS_DRAGON_FRUIT);

		// Autumnity
		this.tag(CRItemTags.SNAIL_SNACKS).add(CRItems.PORTOBELLO.get());

		// Seasonals
		this.addSelf(CRItemTags.PUMPKIN_PUREE);

		// Serene Seasons
		//this.tag(CRItemTags.WINTER_CROPS);
		this.tag(CRItemTags.SUMMER_CROPS)
			.add(CRItems.POMEGRANATE_SEEDS.get())
			.add(CRItems.DRAGON_FRUIT_SEEDS.get());
		this.tag(CRItemTags.AUTUMN_CROPS).add(CRItems.POMEGRANATE_SEEDS.get());
		this.tag(CRItemTags.SPRING_CROPS).add(CRItems.LIME_SEEDS.get());

		// Tea and Coffee
		this.tag(CRItemTags.TEA_LEAVES_GREEN).add(TagEntry.optionalElement(Modid.FR.rl("green_tea_leaves")));
		this.tag(CRItemTags.TEA_LEAVES_YELLOW).add(TagEntry.optionalElement(Modid.FR.rl("yellow_tea_leaves")));
		this.tag(CRItemTags.TEA_LEAVES_BLACK).add(TagEntry.optionalElement(Modid.FR.rl("black_tea_leaves")));
		this.tag(CRItemTags.COFFEE_BEANS).add(TagEntry.optionalElement(Modid.FR.rl("coffee_beans")));

		// Supplementaries
		this.tag(CRItemTags.FLOWER_BOX_PLANTABLE)
			.add(CRItems.PORTOBELLO_COLONY.get())
			.add(TagEntry.optionalElement(Modid.MND.rl("warped_fungus_colony")))
			.add(TagEntry.optionalElement(Modid.MND.rl("crimson_fungus_colony")));

		// Let Fish Love
		this.tag(CRItemTags.FISH_FOOD_PLATINUM_BASS).add(CRItems.TIGER_PRAWN.get());
		this.tag(CRItemTags.FISH_FOOD_TIGER_PRAWN).add(Items.SEAGRASS);

		// Nirvana
		this.tag(Modid.NIRV.it("nauseating")).add(CRItems.HEMP_GUMMY.get());

		// SAS
		this.addSelf(CRItemTags.BURGER_BUN);
	}

	private void addPreparedFoodTags() {
		this.tag(ModTags.Items.SWEETS).addTag(CRItemTags.GUMMIES).addTag(CRItemTags.ICE_CREAM)
			.add(CRItems.CANDIED_LIME.get(), CRItems.CHOCOLATE_ARILS.get(), CRItems.LIME_COOKIE.get(),
				CRItems.LIME_POPSICLE.get(), CRItems.LIME_PIE_SLICE.get(), CRItems.LIME_CAKE_SLICE.get(),
				CRItems.POMEGRANATE_CAKE_SLICE.get(), CRItems.PINK_DRAGON_FRUIT_CAKE_SLICE.get(),
				CRItems.LUCUMA_CAKE_SLICE.get(), CRItems.PANETTONE_SLICE.get(), CRItems.LUCUMA_BREAD.get(),
				CRItems.CANNOLI.get(), CRItems.LUCUMA_CANNOLI.get(), CRItems.COFFEE_CANNOLI.get(),
				CRItems.CHOCOLATE_CANNOLI.get(), CRItems.MINT_CANNOLI.get(), CRItems.STRAWBERRY_CANNOLI.get(),
				CRItems.VANILLA_CANNOLI.get(), CRItems.STRAWBERRY_JAM_BUN.get(), CRItems.TROPICAL_SHAVED_ICE.get());
		this.tag(ModTags.Items.SNACKS).add(CRItems.CLAM_ROLL.get(), CRItems.SEA_WRAP.get(), CRItems.UNI_ROLL.get(),
			CRItems.PORTOBELLO_BURGER.get(), CRItems.LAND_AND_SEA_BURGER.get(), CRItems.BIG_RICE_BALL.get(),
			CRItems.POTATO_FRITTERS.get(), CRItems.STUFFED_PORTOBELLO_CAP.get(), CRItems.BULLET_PEPPER_POPPER.get());
		this.tag(ModTags.Items.PIES).add(CRItems.LIME_PIE.get(), CRItems.PORTOBELLO_QUICHE.get());
		this.tag(ModTags.Items.DRINKS).addTag(CRItemTags.common("drinks/milkshake"));
		this.tag(Tags.Items.FOODS_SOUP).add(CRItems.PRAWN_STEW.get(), CRItems.PLATINUM_BASS_STEW.get(),
			CRItems.PORTOBELLO_RICE_SOUP_CUP.get(), CRItems.DRAGON_STEW_CUP.get(), CRItems.LUCUMA_GAZPACHO_CUP.get(),
			CRItems.CLAM_MEATBALL_STEW_CUP.get(), CRItems.PRAWN_STEW_CUP.get(), CRItems.PLATINUM_BASS_STEW_CUP.get());
		this.tag(CRItemTags.common("foods/meat/raw")).addTag(Tags.Items.FOODS_RAW_MEAT).addTag(Tags.Items.FOODS_RAW_FISH);
		this.tag(CRItemTags.common("foods/meat/cooked")).addTag(Tags.Items.FOODS_COOKED_MEAT).addTag(Tags.Items.FOODS_COOKED_FISH);
		this.tag(CRItemTags.common("foods/meat")).addTag(CRItemTags.common("foods/meat/raw")).addTag(CRItemTags.common("foods/meat/cooked"));
	}

	@SuppressWarnings("UnusedReturnValue")
	private TagAppender<Item, Item> addSelf(TagKey<Item> item) {
		return this.tag(item).add(TagEntry.optionalElement(item.location()));
	}
}
