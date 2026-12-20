package net.brdle.collectorsreap.common.block;

import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.common.block.grower.LucumaTreeGrower;
import net.brdle.collectorsreap.common.item.CRItems;
import net.brdle.collectorsreap.common.registry.CRRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.SignItem;
import net.brdle.collectorsreap.compat.Modid;
import net.minecraft.core.BlockPos;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.block.PieBlock;
import vectorwing.farmersdelight.common.block.WildCropBlock;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;

public class CRBlocks {
	// Crates
	public static final DeferredHolder<Block, Block> LIME_CRATE = registerBlock("lime_crate",
		() -> new WoodenCrateBlock(MapColor.COLOR_LIGHT_GREEN));
	public static final DeferredHolder<Block, Block> POMEGRANATE_CRATE = registerBlock("pomegranate_crate",
		() -> new WoodenCrateBlock(MapColor.COLOR_RED));
	public static final DeferredHolder<Block, Block> STYGIAN_POMEGRANATE_CRATE = registerBlock("stygian_pomegranate_crate",
		() -> new StygianPomegranateCrateBlock(MapColor.COLOR_CYAN));
	public static final DeferredHolder<Block, Block> PINK_DRAGON_FRUIT_CRATE = registerBlock("pink_dragon_fruit_crate",
		() -> new WoodenCrateBlock(MapColor.COLOR_PINK));
	public static final DeferredHolder<Block, Block> LUCUMA_CRATE = registerBlock("lucuma_crate",
		() -> new WoodenCrateBlock(MapColor.COLOR_ORANGE));
	public static final DeferredHolder<Block, Block> GILDED_LUCUMA_CRATE = registerBlock("gilded_lucuma_crate",
		() -> new WoodenCrateBlock(MapColor.COLOR_YELLOW));

	// Lucuma Wood
	public static final DeferredHolder<Block, Block> LUCUMA_LOG = registerBlock("lucuma_log", () -> new StrippableLogBlock(CRBlocks.STRIPPED_LUCUMA_LOG, Properties.LUCUMA.log()));
	public static final DeferredHolder<Block, Block> LUCUMA_WOOD = registerBlock("lucuma_wood", () -> new StrippableLogBlock(CRBlocks.STRIPPED_LUCUMA_WOOD, Properties.LUCUMA.log()));
	public static final DeferredHolder<Block, Block> STRIPPED_LUCUMA_LOG = registerBlock("stripped_lucuma_log", () -> new RotatedPillarBlock(Properties.LUCUMA.log()));
	public static final DeferredHolder<Block, Block> STRIPPED_LUCUMA_WOOD = registerBlock("stripped_lucuma_wood", () -> new RotatedPillarBlock(Properties.LUCUMA.log()));
	public static final DeferredHolder<Block, Block> LUCUMA_PLANKS = registerBlock("lucuma_planks", () -> new Block(Properties.LUCUMA.planks()));
	public static final DeferredHolder<Block, Block> LUCUMA_STAIRS = registerBlock("lucuma_stairs", () -> new StairBlock(LUCUMA_PLANKS.get().defaultBlockState(), Properties.LUCUMA.planks()));
	public static final DeferredHolder<Block, Block> LUCUMA_SLAB = registerBlock("lucuma_slab", () -> new SlabBlock(Properties.LUCUMA.planks()));
	public static final DeferredHolder<Block, Block> LUCUMA_FENCE = registerBlock("lucuma_fence", () -> new FenceBlock(Properties.LUCUMA.planks()));
	public static final DeferredHolder<Block, Block> LUCUMA_FENCE_GATE = registerBlock("lucuma_fence_gate", () -> new FenceGateBlock(Properties.LUCUMA_WOOD_TYPE, Properties.LUCUMA.planks()));
	public static final DeferredHolder<Block, Block> LUCUMA_DOOR = registerBlock("lucuma_door", () -> new DoorBlock(Properties.LUCUMA_BLOCK_SET, Properties.LUCUMA.door()));
	public static final DeferredHolder<Block, Block> LUCUMA_TRAPDOOR = registerBlock("lucuma_trapdoor", () -> new TrapDoorBlock(Properties.LUCUMA_BLOCK_SET, Properties.LUCUMA.trapdoor()));
	public static final DeferredHolder<Block, Block> LUCUMA_PRESSURE_PLATE = registerBlock("lucuma_pressure_plate", () -> new PressurePlateBlock(Properties.LUCUMA_BLOCK_SET, Properties.LUCUMA.pressurePlate()));
	public static final DeferredHolder<Block, Block> LUCUMA_BUTTON = registerBlock("lucuma_button", () ->  new ButtonBlock(Properties.LUCUMA_BLOCK_SET, 30, Properties.LUCUMA.button()));
	public static final DeferredHolder<Block, StandingSignBlock> LUCUMA_SIGN = CRRegistries.block("lucuma_sign", () -> new StandingSignBlock(Properties.LUCUMA_WOOD_TYPE, Properties.LUCUMA.sign()));
	public static final DeferredHolder<Block, WallSignBlock> LUCUMA_WALL_SIGN = CRRegistries.block("lucuma_wall_sign", () -> new WallSignBlock(Properties.LUCUMA_WOOD_TYPE, Properties.LUCUMA.wallSign(LUCUMA_SIGN.get())));
	public static final DeferredItem<SignItem> LUCUMA_SIGN_ITEM = CRRegistries.item("lucuma_sign", () -> new SignItem(LUCUMA_SIGN.get(), LUCUMA_WALL_SIGN.get(), CRRegistries.itemProps().stacksTo(16).useBlockDescriptionPrefix()));
	public static final DeferredHolder<Block, CeilingHangingSignBlock> LUCUMA_HANGING_SIGN = CRRegistries.block("lucuma_hanging_sign", () -> new CeilingHangingSignBlock(Properties.LUCUMA_WOOD_TYPE, Properties.LUCUMA.hangingSign()));
	public static final DeferredHolder<Block, WallHangingSignBlock> LUCUMA_WALL_HANGING_SIGN = CRRegistries.block("lucuma_wall_hanging_sign", () -> new WallHangingSignBlock(Properties.LUCUMA_WOOD_TYPE, Properties.LUCUMA.wallHangingSign(LUCUMA_HANGING_SIGN.get())));
	public static final DeferredItem<HangingSignItem> LUCUMA_HANGING_SIGN_ITEM = CRRegistries.item("lucuma_hanging_sign", () -> new HangingSignItem(LUCUMA_HANGING_SIGN.get(), LUCUMA_WALL_HANGING_SIGN.get(), CRRegistries.itemProps().stacksTo(16).useBlockDescriptionPrefix()));
	public static final DeferredHolder<Block, Block> LUCUMA_CABINET = registerBlock("lucuma_cabinet", () -> new CabinetBlock(copy(ModBlocks.OAK_CABINET.get())));

	// Lucuma Woodworks
	public static final DeferredHolder<Block, Block> LUCUMA_BEEHIVE = registerBlock("lucuma_beehive", () -> new BeehiveBlock(Properties.LUCUMA.beehive()));
	public static final DeferredHolder<Block, Block> LUCUMA_LADDER = registerBlock("lucuma_ladder",() -> new LadderBlock(Properties.LUCUMA.ladder()));
	public static final DeferredHolder<Block, Block> LUCUMA_BOOKSHELF = registerBlock("lucuma_bookshelf", () -> new Block(Properties.LUCUMA.bookshelf()));
	public static final DeferredHolder<Block, Block> CHISELED_LUCUMA_BOOKSHELF = registerBlock("chiseled_lucuma_bookshelf", () -> new ChiseledLucumaBookshelfBlock(Properties.LUCUMA.chiseledBookshelf()));
	public static final DeferredHolder<Block, Block> LUCUMA_BOARDS = registerBlock("lucuma_boards", () -> new RotatedPillarBlock(Properties.LUCUMA.planks()));
	public static final DeferredHolder<Block, Block> LUCUMA_CHEST = registerBlock("lucuma_chest", () -> new WoodenChestBlock(Properties.LUCUMA_CHEST_TEXTURE, Properties.LUCUMA.chest()));
	public static final DeferredHolder<Block, Block> TRAPPED_LUCUMA_CHEST = registerBlock("trapped_lucuma_chest", () -> new WoodenTrappedChestBlock(Properties.LUCUMA_CHEST_TEXTURE, Properties.LUCUMA.chest()));

	public static final DeferredHolder<Block, Block> LUCUMA_LEAVES = registerBlock("lucuma_leaves", () -> new TintedParticleLeavesBlock(0.01F, Properties.LUCUMA.leaves()));
	public static final DeferredHolder<Block, Block> LUCUMA_LEAF_PILE = registerBlock("lucuma_leaf_pile", () -> new LeafPileBlock(Properties.LUCUMA.leafPile()));
	public static final DeferredHolder<Block, Block> LUCUMA_SAPLING = registerBlock("lucuma_sapling", () -> new SaplingBlock(LucumaTreeGrower.INSTANCE, WoodSetProperties.sapling()));
	public static final DeferredHolder<Block, Block> POTTED_LUCUMA_SAPLING = registerBlockNoItem("potted_lucuma_sapling", () ->
		new FlowerPotBlock(LUCUMA_SAPLING.get(), WoodSetProperties.flowerPot()));

	// Urchin Test
	public static final DeferredHolder<Block, Block> URCHIN_TEST_BLOCK = registerBlock("urchin_test_block", () -> new Block(Properties.urchinTest()));
	public static final DeferredHolder<Block, Block> URCHIN_TEST_BRICKS = registerBlock("urchin_test_bricks", () -> new Block(Properties.urchinTest()));
	public static final DeferredHolder<Block, Block> URCHIN_TEST_BRICK_STAIRS = registerBlock("urchin_test_brick_stairs", () -> new StairBlock(URCHIN_TEST_BRICKS.get().defaultBlockState(), Properties.urchinTest()));
	public static final DeferredHolder<Block, Block> URCHIN_TEST_BRICK_SLAB = registerBlock("urchin_test_brick_slab", () -> new SlabBlock(Properties.urchinTest()));
	public static final DeferredHolder<Block, Block> URCHIN_TEST_BRICK_WALL = registerBlock("urchin_test_brick_wall", () -> new WallBlock(Properties.urchinTest()));
	public static final DeferredHolder<Block, Block> CHISELED_URCHIN_TEST_BRICKS = registerBlock("chiseled_urchin_test_bricks", () -> new Block(Properties.urchinTest()));
	public static final DeferredHolder<Block, Block> URCHIN_TEST_TILES = registerBlock("urchin_test_tiles", () -> new Block(Properties.urchinTest()));
	public static final DeferredHolder<Block, Block> URCHIN_TEST_TILE_STAIRS = registerBlock("urchin_test_tile_stairs", () -> new StairBlock(URCHIN_TEST_TILES.get().defaultBlockState(), Properties.urchinTest()));
	public static final DeferredHolder<Block, Block> URCHIN_TEST_TILE_SLAB = registerBlock("urchin_test_tile_slab", () -> new SlabBlock(Properties.urchinTest()));
	public static final DeferredHolder<Block, Block> URCHIN_TEST_TILE_WALL = registerBlock("urchin_test_tile_wall", () -> new WallBlock(Properties.urchinTest()));

	// Ice Cream Blocks
	public static final DeferredHolder<Block, Block> LIME_ICE_CREAM_BLOCK = registerBlock("lime_ice_cream_block",
		() -> new Block(CRRegistries.blockProps().mapColor(MapColor.COLOR_LIGHT_GREEN).strength(0.2F).sound(SoundType.SNOW)));
	public static final DeferredHolder<Block, Block> POMEGRANATE_ICE_CREAM_BLOCK = registerBlock("pomegranate_ice_cream_block",
		() -> new Block(CRRegistries.blockProps().mapColor(MapColor.COLOR_RED).strength(0.2F).sound(SoundType.SNOW)));
	public static final DeferredHolder<Block, Block> PINK_DRAGON_FRUIT_ICE_CREAM_BLOCK = registerBlock("pink_dragon_fruit_ice_cream_block",
		() -> new Block(CRRegistries.blockProps().mapColor(MapColor.COLOR_PINK).strength(0.2F).sound(SoundType.SNOW)));
	public static final DeferredHolder<Block, Block> LUCUMA_ICE_CREAM_BLOCK = registerBlock("lucuma_ice_cream_block",
		() -> new Block(CRRegistries.blockProps().mapColor(MapColor.COLOR_ORANGE).strength(0.2F).sound(SoundType.SNOW)));

	// Wild Crop Blocks
	public static final DeferredHolder<Block, Block> PORTOBELLO_COLONY = registerBlockNoItem("portobello_colony",
		() -> new PortobelloColonyBlock(copy(ModBlocks.BROWN_MUSHROOM_COLONY), CRItems.PORTOBELLO));
	public static final DeferredHolder<Block, Block> PORTOBELLO = registerBlockNoItem("portobello",
		() -> new PortobelloBlock(copy(Blocks.BROWN_MUSHROOM)
			.noCollision().randomTicks().instabreak().sound(SoundType.GRASS).lightLevel((l) -> 1)));
	public static final DeferredHolder<Block, Block> LIME_BUSH = registerBlockNoItem("lime_bush",
		() -> new LimeBushBlock(CRRegistries.blockProps().mapColor(MapColor.PLANT).forceSolidOff().instabreak().sound(SoundType.SWEET_BERRY_BUSH).noOcclusion().pushReaction(PushReaction.DESTROY)));
	public static final DeferredHolder<Block, Block> POMEGRANATE_BUSH = registerBlockNoItem("pomegranate_bush",
		() -> new PomegranateBushBlock(CRRegistries.blockProps().mapColor(MapColor.PLANT).forceSolidOff().instabreak().sound(SoundType.SWEET_BERRY_BUSH).noOcclusion().pushReaction(PushReaction.DESTROY)));
	public static final DeferredHolder<Block, Block> DRAGON_BUSH = registerBlock("dragon_bush",
		() -> new WildCropBlock(MobEffects.GLOWING, 6, copy(Blocks.TALL_GRASS)));

	// Crops
	public static final DeferredHolder<Block, Block> BUDDING_PINK_DRAGON_FRUIT_CROP = registerBlockNoItem("budding_pink_dragon_fruits",
		() -> new BuddingDragonFruitBlock(copy(Blocks.WHEAT).mapColor(MapColor.PLANT)));
	public static final DeferredHolder<Block, Block> PINK_DRAGON_FRUIT_CROP = registerBlockNoItem("pink_dragon_fruits",
		() -> new DragonFruitVineBlock(copy(Blocks.WHEAT).mapColor(MapColor.PLANT)));

	// Sniffer Plants
	public static final DeferredHolder<Block, Block> DAMSELFLOWER_CROP = registerBlockNoItem("damselflower_crop", () ->
		new DamselflowerCropBlock(CRRegistries.blockProps().mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));
	public static final DeferredHolder<Block, Block> DAMSELFLOWER = registerBlock("damselflower", () ->
		new FlowerBlock(MobEffects.SPEED, 5, CRRegistries.blockProps().mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
	public static final DeferredHolder<Block, Block> POTTED_DAMSELFLOWER = registerBlockNoItem("potted_damselflower", () ->
		new FlowerPotBlock(DAMSELFLOWER.get(), WoodSetProperties.flowerPot()));
	public static final DeferredHolder<Block, Block> MOONTEAR_CROP = registerBlockNoItem("moontear_crop", () ->
		new MoontearCropBlock(CRRegistries.blockProps().mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));
	public static final DeferredHolder<Block, Block> MOONTEAR = registerBlock("moontear", () ->
		new FlowerBlock(MobEffects.NIGHT_VISION, 5, CRRegistries.blockProps().mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
	public static final DeferredHolder<Block, Block> POTTED_MOONTEAR = registerBlockNoItem("potted_moontear", () ->
		new FlowerPotBlock(MOONTEAR.get(), WoodSetProperties.flowerPot()));
	public static final DeferredHolder<Block, Block> SKULL_LILY_CROP = registerBlockNoItem("skull_lily_crop", () ->
		new SkullLilyCropBlock(CRRegistries.blockProps().mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));
	public static final DeferredHolder<Block, Block> SKULL_LILY = registerBlock("skull_lily", () ->
		new FlowerBlock(MobEffects.POISON, 5, CRRegistries.blockProps().mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
	public static final DeferredHolder<Block, Block> POTTED_SKULL_LILY = registerBlockNoItem("potted_skull_lily", () ->
		new FlowerPotBlock(SKULL_LILY.get(), WoodSetProperties.flowerPot()));
	public static final DeferredHolder<Block, Block> BULBOUS_ROSE_CROP = registerBlockNoItem("bulbous_rose_crop", () ->
		new TallFlowerCropBlock(CRRegistries.blockProps().mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));
	public static final DeferredHolder<Block, Block> BULBOUS_ROSE = registerBlock("bulbous_rose", () ->
		new TallFlowerBlock(CRRegistries.blockProps().mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.CROP).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)));
	public static final DeferredHolder<Block, Block> HEARTPETALS_CROP = registerBlockNoItem("heartpetals_crop", () ->
		new TallFlowerCropBlock(CRRegistries.blockProps().mapColor(MapColor.PLANT).noCollision().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)));
	public static final DeferredHolder<Block, Block> HEARTPETALS = registerBlock("heartpetals", () ->
		new TallFlowerBlock(CRRegistries.blockProps().mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.CROP).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY)));

	// Sliceables
	public static final DeferredHolder<Block, Block> PANETTONE = registerBlockNoItem("panettone",
		() -> new PanettoneBlock(copy(ModBlocks.APPLE_PIE), CRItems.PANETTONE_SLICE));
	public static final DeferredHolder<Block, Block> PORTOBELLO_QUICHE = registerBlockNoItem("portobello_quiche",
		() -> new PieBlock(copy(ModBlocks.APPLE_PIE), CRItems.PORTOBELLO_QUICHE_SLICE));
	public static final DeferredHolder<Block, Block> LIME_PIE = registerBlockNoItem("lime_pie",
		() -> new PieBlock(copy(ModBlocks.APPLE_PIE), CRItems.LIME_PIE_SLICE));

	// Cakes
	public static final DeferredHolder<Block, Block> LIME_CAKE = registerBlockNoItem("lime_cake", () -> new EffectCakeBlock(copy(Blocks.CAKE), CRItems.LIME_CAKE_SLICE));
	public static final DeferredHolder<Block, Block> CANDLE_LIME_CAKE = registerBlockNoItem("candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.CANDLE, copy(Blocks.CAKE).lightLevel(litBlockEmission(3))));
	public static final DeferredHolder<Block, Block> WHITE_CANDLE_LIME_CAKE = registerBlockNoItem("white_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.WHITE_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> ORANGE_CANDLE_LIME_CAKE = registerBlockNoItem("orange_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.ORANGE_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> MAGENTA_CANDLE_LIME_CAKE = registerBlockNoItem("magenta_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.MAGENTA_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> LIGHT_BLUE_CANDLE_LIME_CAKE = registerBlockNoItem("light_blue_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.LIGHT_BLUE_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> YELLOW_CANDLE_LIME_CAKE = registerBlockNoItem("yellow_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.YELLOW_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> LIME_CANDLE_LIME_CAKE = registerBlockNoItem("lime_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.LIME_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> PINK_CANDLE_LIME_CAKE = registerBlockNoItem("pink_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.PINK_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> GRAY_CANDLE_LIME_CAKE = registerBlockNoItem("gray_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.GRAY_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> LIGHT_GRAY_CANDLE_LIME_CAKE = registerBlockNoItem("light_gray_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.LIGHT_GRAY_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> CYAN_CANDLE_LIME_CAKE = registerBlockNoItem("cyan_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.CYAN_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> PURPLE_CANDLE_LIME_CAKE = registerBlockNoItem("purple_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.PURPLE_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> BLUE_CANDLE_LIME_CAKE = registerBlockNoItem("blue_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.BLUE_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> BROWN_CANDLE_LIME_CAKE = registerBlockNoItem("brown_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.BROWN_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> GREEN_CANDLE_LIME_CAKE = registerBlockNoItem("green_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.GREEN_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> RED_CANDLE_LIME_CAKE = registerBlockNoItem("red_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.RED_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> BLACK_CANDLE_LIME_CAKE = registerBlockNoItem("black_candle_lime_cake", () -> new EffectCandleCakeBlock(CRBlocks.LIME_CAKE.get(), Blocks.BLACK_CANDLE, copy(CANDLE_LIME_CAKE.get())));
	public static final DeferredHolder<Block, Block> POMEGRANATE_CAKE = registerBlockNoItem("pomegranate_cake", () -> new EffectCakeBlock(copy(Blocks.CAKE), CRItems.POMEGRANATE_CAKE_SLICE));
	public static final DeferredHolder<Block, Block> CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.CANDLE, copy(Blocks.CAKE).lightLevel(litBlockEmission(3))));
	public static final DeferredHolder<Block, Block> WHITE_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("white_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.WHITE_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> ORANGE_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("orange_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.ORANGE_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> MAGENTA_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("magenta_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.MAGENTA_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> LIGHT_BLUE_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("light_blue_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.LIGHT_BLUE_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> YELLOW_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("yellow_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.YELLOW_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> LIME_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("lime_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.LIME_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> PINK_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("pink_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.PINK_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> GRAY_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("gray_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.GRAY_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> LIGHT_GRAY_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("light_gray_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.LIGHT_GRAY_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> CYAN_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("cyan_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.CYAN_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> PURPLE_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("purple_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.PURPLE_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> BLUE_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("blue_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.BLUE_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> BROWN_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("brown_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.BROWN_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> GREEN_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("green_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.GREEN_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> RED_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("red_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.RED_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> BLACK_CANDLE_POMEGRANATE_CAKE = registerBlockNoItem("black_candle_pomegranate_cake", () -> new EffectCandleCakeBlock(CRBlocks.POMEGRANATE_CAKE.get(), Blocks.BLACK_CANDLE, copy(CANDLE_POMEGRANATE_CAKE.get())));
	public static final DeferredHolder<Block, Block> PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("pink_dragon_fruit_cake", () -> new EffectCakeBlock(copy(Blocks.CAKE), CRItems.PINK_DRAGON_FRUIT_CAKE_SLICE));
	public static final DeferredHolder<Block, Block> CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.CANDLE, copy(Blocks.CAKE).lightLevel(litBlockEmission(3))));
	public static final DeferredHolder<Block, Block> WHITE_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("white_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.WHITE_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> ORANGE_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("orange_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.ORANGE_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> MAGENTA_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("magenta_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.MAGENTA_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> LIGHT_BLUE_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("light_blue_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.LIGHT_BLUE_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> YELLOW_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("yellow_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.YELLOW_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> LIME_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("lime_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.LIME_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> PINK_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("pink_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.PINK_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> GRAY_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("gray_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.GRAY_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> LIGHT_GRAY_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("light_gray_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.LIGHT_GRAY_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> CYAN_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("cyan_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.CYAN_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> PURPLE_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("purple_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.PURPLE_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> BLUE_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("blue_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.BLUE_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> BROWN_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("brown_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.BROWN_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> GREEN_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("green_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.GREEN_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> RED_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("red_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.RED_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> BLACK_CANDLE_PINK_DRAGON_FRUIT_CAKE = registerBlockNoItem("black_candle_pink_dragon_fruit_cake", () -> new EffectCandleCakeBlock(CRBlocks.PINK_DRAGON_FRUIT_CAKE.get(), Blocks.BLACK_CANDLE, copy(CANDLE_PINK_DRAGON_FRUIT_CAKE.get())));
	public static final DeferredHolder<Block, Block> LUCUMA_CAKE = registerBlockNoItem("lucuma_cake", () -> new EffectCakeBlock(copy(Blocks.CAKE), CRItems.LUCUMA_CAKE_SLICE));
	public static final DeferredHolder<Block, Block> CANDLE_LUCUMA_CAKE = registerBlockNoItem("candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.CANDLE, copy(Blocks.CAKE).lightLevel(litBlockEmission(3))));
	public static final DeferredHolder<Block, Block> WHITE_CANDLE_LUCUMA_CAKE = registerBlockNoItem("white_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.WHITE_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> ORANGE_CANDLE_LUCUMA_CAKE = registerBlockNoItem("orange_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.ORANGE_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> MAGENTA_CANDLE_LUCUMA_CAKE = registerBlockNoItem("magenta_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.MAGENTA_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> LIGHT_BLUE_CANDLE_LUCUMA_CAKE = registerBlockNoItem("light_blue_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.LIGHT_BLUE_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> YELLOW_CANDLE_LUCUMA_CAKE = registerBlockNoItem("yellow_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.YELLOW_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> LIME_CANDLE_LUCUMA_CAKE = registerBlockNoItem("lime_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.LIME_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> PINK_CANDLE_LUCUMA_CAKE = registerBlockNoItem("pink_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.PINK_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> GRAY_CANDLE_LUCUMA_CAKE = registerBlockNoItem("gray_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.GRAY_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> LIGHT_GRAY_CANDLE_LUCUMA_CAKE = registerBlockNoItem("light_gray_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.LIGHT_GRAY_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> CYAN_CANDLE_LUCUMA_CAKE = registerBlockNoItem("cyan_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.CYAN_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> PURPLE_CANDLE_LUCUMA_CAKE = registerBlockNoItem("purple_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.PURPLE_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> BLUE_CANDLE_LUCUMA_CAKE = registerBlockNoItem("blue_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.BLUE_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> BROWN_CANDLE_LUCUMA_CAKE = registerBlockNoItem("brown_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.BROWN_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> GREEN_CANDLE_LUCUMA_CAKE = registerBlockNoItem("green_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.GREEN_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> RED_CANDLE_LUCUMA_CAKE = registerBlockNoItem("red_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.RED_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));
	public static final DeferredHolder<Block, Block> BLACK_CANDLE_LUCUMA_CAKE = registerBlockNoItem("black_candle_lucuma_cake", () -> new EffectCandleCakeBlock(CRBlocks.LUCUMA_CAKE.get(), Blocks.BLACK_CANDLE, copy(CANDLE_LUCUMA_CAKE.get())));

	// Milkshake Cauldrons
	public static final DeferredHolder<Block, Block> LIME_MILKSHAKE_CAULDRON = registerBlockNoItem("lime_milkshake_cauldron",
		() -> new CRMilkshakeCauldronBlock(
			Modid.N.loaded() ?
			CRCauldronInteractions.LIME_MILKSHAKE :
			net.minecraft.core.cauldron.CauldronInteractions.EMPTY)
	);
	public static final DeferredHolder<Block, Block> POMEGRANATE_MILKSHAKE_CAULDRON = registerBlockNoItem("pomegranate_milkshake_cauldron",
		() -> new CRMilkshakeCauldronBlock(
			Modid.N.loaded() ?
			CRCauldronInteractions.POMEGRANATE_MILKSHAKE :
			net.minecraft.core.cauldron.CauldronInteractions.EMPTY)
	);
	public static final DeferredHolder<Block, Block> PINK_DRAGON_FRUIT_MILKSHAKE_CAULDRON = registerBlockNoItem("pink_dragon_fruit_milkshake_cauldron",
		() -> new CRMilkshakeCauldronBlock(
			Modid.N.loaded() ?
			CRCauldronInteractions.PINK_DRAGON_FRUIT_MILKSHAKE :
			net.minecraft.core.cauldron.CauldronInteractions.EMPTY)
	);
	public static final DeferredHolder<Block, Block> LUCUMA_MILKSHAKE_CAULDRON = registerBlockNoItem("lucuma_milkshake_cauldron",
		() -> new CRMilkshakeCauldronBlock(
			Modid.N.loaded() ?
			CRCauldronInteractions.LUCUMA_MILKSHAKE :
			net.minecraft.core.cauldron.CauldronInteractions.EMPTY)
	);

	// Let Fish Love
	public static final DeferredHolder<Block, Block> PLATINUM_BASS_ROE = registerBlockNoItem("platinum_bass_roe_block", () ->
		Modid.LFL.loaded() ?
		new Block(CRRegistries.blockProps().noCollision()) :
		new Block(CRRegistries.blockProps())
	);
	public static final DeferredHolder<Block, Block> TIGER_PRAWN_ROE = registerBlockNoItem("tiger_prawn_roe_block", () ->
		Modid.LFL.loaded() ?
		new Block(CRRegistries.blockProps().noCollision()) :
		new Block(CRRegistries.blockProps())
	);

	public static DeferredHolder<Block, Block> registerBlock(String name, Supplier<Block> block) {
		DeferredHolder<Block, Block> holder = CRRegistries.block(name, block);
		CRRegistries.item(name, () -> new BlockItem(holder.get(), CRRegistries.itemProps().useBlockDescriptionPrefix()));
		return holder;
	}

	public static DeferredHolder<Block, Block> registerBlockNoItem(String name, Supplier<Block> block) {
		return CRRegistries.block(name, block);
	}

	private static BlockBehaviour.Properties copy(Supplier<? extends Block> block) {
		return CRRegistries.copy(block);
	}

	private static BlockBehaviour.Properties copy(Block block) {
		return CRRegistries.copy(block);
	}

	private static boolean always(BlockState a, BlockGetter b, BlockPos c) {
		return true;
	}

	private static ToIntFunction<BlockState> litBlockEmission(int lightValue) {
		return (state) -> state.getValue(BlockStateProperties.LIT) ? lightValue : 0;
	}

	public static class Properties {
		public static final BlockSetType LUCUMA_BLOCK_SET = BlockSetType.register(new BlockSetType(CollectorsReap.MODID + ":lucuma"));

		public static final WoodType LUCUMA_WOOD_TYPE = WoodType.register(new WoodType(CollectorsReap.MODID + ":lucuma", LUCUMA_BLOCK_SET));

		public static final WoodSetProperties LUCUMA = new WoodSetProperties(MapColor.TERRACOTTA_BROWN, MapColor.WOOD);

		public static final Identifier LUCUMA_CHEST_TEXTURE = Identifier.fromNamespaceAndPath(CollectorsReap.MODID, "lucuma");

		public static BlockBehaviour.Properties urchinTest() {
			return CRRegistries.blockProps().strength(2F, 6F).sound(SoundType.GILDED_BLACKSTONE).mapColor(MapColor.TERRACOTTA_WHITE);
		}
	}
}
