package net.brdle.collectorsreap.data.gen;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.datafixers.util.Pair;
import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.common.block.*;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.block.dispatch.multipart.CombinedCondition;
import net.minecraft.client.renderer.block.dispatch.multipart.Condition;
import net.minecraft.client.renderer.special.ChestSpecialRenderer;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.neoforged.neoforge.registries.DeferredHolder;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.block.PieBlock;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;

public class CRBlockModelProvider extends ModelProvider {
	private static final TextureSlot INNER = TextureSlot.create("inner");
	private static final TextureSlot[] CAKE_SLOTS = {TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE, TextureSlot.PARTICLE};
	private static final TextureSlot[] CAKE_INNER_SLOTS = {TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE, TextureSlot.PARTICLE, INNER};
	private static final TextureSlot[] CAKE_INSIDE_SLOTS = {TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE, TextureSlot.PARTICLE, TextureSlot.INSIDE};
	private static final int FOLIAGE_TINT = -12012264;
	private static final List<String> SLOT_POSITIONS = List.of("top_left", "top_right", "mid_left", "mid_right", "bottom_left", "bottom_right");

	private BlockModelGenerators gen;

	public CRBlockModelProvider(PackOutput output) {
		super(output, CollectorsReap.MODID);
	}

	@Override
	public @NotNull String getName() {
		return "Block States - " + CollectorsReap.MODID;
	}

	// Some blockstates are handmade, only check the items
	@Override
	protected @NotNull Stream<? extends Holder<net.minecraft.world.level.block.Block>> getKnownBlocks() {
		return Stream.empty();
	}

	@Override
	protected @NotNull Stream<? extends Holder<Item>> getKnownItems() {
		Set<Item> owned = ownedItems();
		return BuiltInRegistries.ITEM.listElements()
			.filter(h -> h.getKey().identifier().getNamespace().equals(CollectorsReap.MODID))
			.filter(h -> owned.contains(h.value()));
	}

	// CRItemModelProvider does the rest
	public static Set<Item> ownedItems() {
		List<Supplier<? extends Block>> blocks = List.of(
			CRBlocks.LIME_CRATE, CRBlocks.POMEGRANATE_CRATE, CRBlocks.STYGIAN_POMEGRANATE_CRATE, CRBlocks.PINK_DRAGON_FRUIT_CRATE,
			CRBlocks.LUCUMA_CRATE, CRBlocks.GILDED_LUCUMA_CRATE,
			CRBlocks.LUCUMA_LOG, CRBlocks.LUCUMA_WOOD, CRBlocks.STRIPPED_LUCUMA_LOG, CRBlocks.STRIPPED_LUCUMA_WOOD,
			CRBlocks.LUCUMA_PLANKS, CRBlocks.LUCUMA_STAIRS, CRBlocks.LUCUMA_SLAB, CRBlocks.LUCUMA_FENCE, CRBlocks.LUCUMA_FENCE_GATE,
			CRBlocks.LUCUMA_DOOR, CRBlocks.LUCUMA_TRAPDOOR, CRBlocks.LUCUMA_PRESSURE_PLATE, CRBlocks.LUCUMA_BUTTON,
			CRBlocks.LUCUMA_SIGN, CRBlocks.LUCUMA_HANGING_SIGN,
			CRBlocks.LUCUMA_CABINET, CRBlocks.LUCUMA_BEEHIVE, CRBlocks.LUCUMA_LADDER, CRBlocks.LUCUMA_BOOKSHELF,
			CRBlocks.CHISELED_LUCUMA_BOOKSHELF, CRBlocks.LUCUMA_BOARDS, CRBlocks.LUCUMA_CHEST, CRBlocks.TRAPPED_LUCUMA_CHEST,
			CRBlocks.LUCUMA_LEAVES, CRBlocks.LUCUMA_LEAF_PILE, CRBlocks.LUCUMA_SAPLING,
			CRBlocks.URCHIN_TEST_BLOCK, CRBlocks.URCHIN_TEST_BRICKS, CRBlocks.URCHIN_TEST_BRICK_STAIRS, CRBlocks.URCHIN_TEST_BRICK_SLAB,
			CRBlocks.URCHIN_TEST_BRICK_WALL, CRBlocks.CHISELED_URCHIN_TEST_BRICKS, CRBlocks.URCHIN_TEST_TILES,
			CRBlocks.URCHIN_TEST_TILE_STAIRS, CRBlocks.URCHIN_TEST_TILE_SLAB, CRBlocks.URCHIN_TEST_TILE_WALL,
			CRBlocks.LIME_ICE_CREAM_BLOCK, CRBlocks.POMEGRANATE_ICE_CREAM_BLOCK, CRBlocks.PINK_DRAGON_FRUIT_ICE_CREAM_BLOCK,
			CRBlocks.LUCUMA_ICE_CREAM_BLOCK,
			CRBlocks.DRAGON_BUSH, CRBlocks.DAMSELFLOWER, CRBlocks.MOONTEAR, CRBlocks.SKULL_LILY, CRBlocks.BULBOUS_ROSE, CRBlocks.HEARTPETALS
		);
		return blocks.stream().map(b -> b.get().asItem()).collect(Collectors.toSet());
	}

	@Override
	protected void registerModels(@NotNull BlockModelGenerators blockModels, @NotNull ItemModelGenerators itemModels) {
		this.gen = blockModels;

		this.pieBlock(CRBlocks.PORTOBELLO_QUICHE.get());
		this.pieBlock(CRBlocks.LIME_PIE.get());
		this.stageBlock(CRBlocks.PORTOBELLO_COLONY.get(), PortobelloColonyBlock.COLONY_AGE);
		this.cross(CRBlocks.PORTOBELLO.get());
		this.gen.createCrossBlockWithDefaultItem(CRBlocks.DRAGON_BUSH.get(), BlockModelGenerators.PlantType.NOT_TINTED);
		this.crateBlock(CRBlocks.LIME_CRATE.get(), "lime", false);
		this.crateBlock(CRBlocks.POMEGRANATE_CRATE.get(), "pomegranate", true);
		this.crateBlock(CRBlocks.STYGIAN_POMEGRANATE_CRATE.get(), "stygian_pomegranate", true);
		this.crateBlock(CRBlocks.PINK_DRAGON_FRUIT_CRATE.get(), "pink_dragon_fruit", false);
		this.crateBlock(CRBlocks.LUCUMA_CRATE.get(), "lucuma", true);
		this.crateBlock(CRBlocks.GILDED_LUCUMA_CRATE.get(), "gilded_lucuma", true);
		this.customStageBlock(CRBlocks.BUDDING_PINK_DRAGON_FRUIT_CROP.get(), Util.rl(FarmersDelight.MODID, "block/template_crop_cross"),
			TextureSlot.CROSS, BuddingDragonFruitBlock.AGE, List.of(0, 1, 2, 3, 3));
		for (DeferredHolder<Block, Block> cake : List.of(CRBlocks.LIME_CAKE, CRBlocks.POMEGRANATE_CAKE, CRBlocks.PINK_DRAGON_FRUIT_CAKE, CRBlocks.LUCUMA_CAKE)) {
			this.cakeBlock(cake.get());
			String cakeName = Util.name(cake);
			this.candleCakeBlock("candle_" + cakeName, cakeName);
			for (DyeColor color : DyeColor.values()) {
				this.candleCakeBlock(color.getSerializedName() + "_candle_" + cakeName, cakeName);
			}
		}
		this.simpleBlock(CRBlocks.LIME_ICE_CREAM_BLOCK.get());
		this.simpleBlock(CRBlocks.POMEGRANATE_ICE_CREAM_BLOCK.get());
		this.simpleBlock(CRBlocks.PINK_DRAGON_FRUIT_ICE_CREAM_BLOCK.get());
		this.simpleBlock(CRBlocks.LUCUMA_ICE_CREAM_BLOCK.get());

		// Sniffer Plants
		this.stageBlock(CRBlocks.DAMSELFLOWER_CROP.get(), DamselflowerCropBlock.AGE);
		this.gen.createPlantWithDefaultItem(CRBlocks.DAMSELFLOWER.get(), CRBlocks.POTTED_DAMSELFLOWER.get(), BlockModelGenerators.PlantType.NOT_TINTED);
		this.stageBlock(CRBlocks.MOONTEAR_CROP.get(), MoontearCropBlock.AGE);
		this.gen.createPlantWithDefaultItem(CRBlocks.MOONTEAR.get(), CRBlocks.POTTED_MOONTEAR.get(), BlockModelGenerators.PlantType.NOT_TINTED);
		this.stageBlock(CRBlocks.SKULL_LILY_CROP.get(), SkullLilyCropBlock.AGE);
		this.gen.createPlantWithDefaultItem(CRBlocks.SKULL_LILY.get(), CRBlocks.POTTED_SKULL_LILY.get(), BlockModelGenerators.PlantType.NOT_TINTED);
		this.gen.createDoublePlantWithDefaultItem(CRBlocks.BULBOUS_ROSE.get(), BlockModelGenerators.PlantType.NOT_TINTED);
		this.gen.createDoublePlantWithDefaultItem(CRBlocks.HEARTPETALS.get(), BlockModelGenerators.PlantType.NOT_TINTED);

		// Urchin Test
		this.simpleBlock(CRBlocks.URCHIN_TEST_BLOCK.get(), ModelTemplates.CUBE_BOTTOM_TOP.create(CRBlocks.URCHIN_TEST_BLOCK.get(), new TextureMapping()
			.put(TextureSlot.SIDE, block("urchin_test_block_side"))
			.put(TextureSlot.BOTTOM, block("urchin_test_block_bottom"))
			.put(TextureSlot.TOP, block("urchin_test_block_top")), this.gen.modelOutput));
		this.gen.family(CRBlocks.URCHIN_TEST_BRICKS.get()).generateFor(new BlockFamily.Builder(CRBlocks.URCHIN_TEST_BRICKS.get())
			.slab(CRBlocks.URCHIN_TEST_BRICK_SLAB.get())
			.stairs(CRBlocks.URCHIN_TEST_BRICK_STAIRS.get())
			.wall(CRBlocks.URCHIN_TEST_BRICK_WALL.get())
			.getFamily());
		this.gen.family(CRBlocks.URCHIN_TEST_TILES.get()).generateFor(new BlockFamily.Builder(CRBlocks.URCHIN_TEST_TILES.get())
			.slab(CRBlocks.URCHIN_TEST_TILE_SLAB.get())
			.stairs(CRBlocks.URCHIN_TEST_TILE_STAIRS.get())
			.wall(CRBlocks.URCHIN_TEST_TILE_WALL.get())
			.getFamily());
		this.simpleBlock(CRBlocks.CHISELED_URCHIN_TEST_BRICKS.get());

		// Lucuma
		this.gen.woodProvider(CRBlocks.STRIPPED_LUCUMA_LOG.get()).logWithHorizontal(CRBlocks.STRIPPED_LUCUMA_LOG.get()).wood(CRBlocks.STRIPPED_LUCUMA_WOOD.get());
		this.gen.woodProvider(CRBlocks.LUCUMA_LOG.get()).logWithHorizontal(CRBlocks.LUCUMA_LOG.get()).wood(CRBlocks.LUCUMA_WOOD.get());
		this.gen.family(CRBlocks.LUCUMA_PLANKS.get()).generateFor(new BlockFamily.Builder(CRBlocks.LUCUMA_PLANKS.get())
			.slab(CRBlocks.LUCUMA_SLAB.get())
			.stairs(CRBlocks.LUCUMA_STAIRS.get())
			.fence(CRBlocks.LUCUMA_FENCE.get())
			.fenceGate(CRBlocks.LUCUMA_FENCE_GATE.get())
			.door(CRBlocks.LUCUMA_DOOR.get())
			.trapdoor(CRBlocks.LUCUMA_TRAPDOOR.get())
			.pressurePlate(CRBlocks.LUCUMA_PRESSURE_PLATE.get())
			.button(CRBlocks.LUCUMA_BUTTON.get())
			.sign(CRBlocks.LUCUMA_SIGN.get(), CRBlocks.LUCUMA_WALL_SIGN.get())
			.getFamily());
		this.gen.createHangingSign(CRBlocks.STRIPPED_LUCUMA_LOG.get(), CRBlocks.LUCUMA_HANGING_SIGN.get(), CRBlocks.LUCUMA_WALL_HANGING_SIGN.get());
		this.gen.createPlantWithDefaultItem(CRBlocks.LUCUMA_SAPLING.get(), CRBlocks.POTTED_LUCUMA_SAPLING.get(), BlockModelGenerators.PlantType.NOT_TINTED);
		this.gen.createTintedLeaves(CRBlocks.LUCUMA_LEAVES.get(), net.minecraft.client.data.models.model.TexturedModel.LEAVES, FOLIAGE_TINT);
		this.leafPile(CRBlocks.LUCUMA_LEAF_PILE.get(), CRBlocks.LUCUMA_LEAVES.get());
		this.cabinetBlock(CRBlocks.LUCUMA_CABINET.get(), "lucuma");
		this.beehive(CRBlocks.LUCUMA_BEEHIVE.get());
		this.ladder(CRBlocks.LUCUMA_LADDER.get());
		this.simpleBlock(CRBlocks.LUCUMA_BOOKSHELF.get(), ModelTemplates.CUBE_COLUMN.create(CRBlocks.LUCUMA_BOOKSHELF.get(),
			TextureMapping.column(TextureMapping.getBlockTexture(CRBlocks.LUCUMA_BOOKSHELF.get()), TextureMapping.getBlockTexture(CRBlocks.LUCUMA_PLANKS.get())),
			this.gen.modelOutput));
		this.chiseledBookshelf(CRBlocks.CHISELED_LUCUMA_BOOKSHELF.get());
		this.boards(CRBlocks.LUCUMA_BOARDS.get());
		this.chest(CRBlocks.LUCUMA_CHEST.get(), CRBlocks.LUCUMA_PLANKS.get(), "normal");
		this.chest(CRBlocks.TRAPPED_LUCUMA_CHEST.get(), CRBlocks.LUCUMA_PLANKS.get(), "trapped");

		// Roe
		this.roeBlock(CRBlocks.PLATINUM_BASS_ROE.get());
		this.roeBlock(CRBlocks.TIGER_PRAWN_ROE.get());
	}

	private static ModelTemplate template(Identifier parent, TextureSlot... slots) {
		return new ModelTemplate(Optional.of(parent), Optional.empty(), slots);
	}

	private static Material block(String path) {
		return new Material(Util.cr("block/" + path));
	}

	private static Material vanillaBlock(String path) {
		return new Material(Identifier.withDefaultNamespace("block/" + path));
	}

	private static Identifier modelId(String name) {
		return Util.cr("block/" + name);
	}

	private void simpleBlock(Block block) {
		this.gen.createTrivialCube(block);
	}

	private void simpleBlock(Block block, Identifier model) {
		this.gen.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, BlockModelGenerators.plainVariant(model)));
	}

	private void cross(Block block) {
		this.gen.createCrossBlock(block, BlockModelGenerators.PlantType.NOT_TINTED);
	}

	private void crateBlock(Block block, String cropName, boolean customBottom) {
		this.simpleBlock(block, ModelTemplates.CUBE_BOTTOM_TOP.create(block, new TextureMapping()
			.put(TextureSlot.SIDE, block(cropName + "_crate_side"))
			.put(TextureSlot.BOTTOM, customBottom ? block(cropName + "_crate_bottom") : new Material(Util.rl(FarmersDelight.MODID, "block/crate_bottom")))
			.put(TextureSlot.TOP, block(cropName + "_crate_top")), this.gen.modelOutput));
	}

	private void stageBlock(Block block, IntegerProperty age) {
		this.gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(PropertyDispatch.initial(age).generate(stage -> {
			String stageName = Util.name(block) + "_stage" + stage;
			return BlockModelGenerators.plainVariant(ModelTemplates.CROSS.create(modelId(stageName),
				TextureMapping.cross(block(stageName)), this.gen.modelOutput));
		})));
	}

	private void customStageBlock(Block block, Identifier parent, TextureSlot slot, IntegerProperty age, List<Integer> suffixes) {
		ModelTemplate stageTemplate = template(parent, slot);
		java.util.Map<String, Identifier> models = new java.util.HashMap<>();
		this.gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(PropertyDispatch.initial(age).generate(stage -> {
			String stageName = Util.name(block) + "_stage" + suffixes.get(Math.min(suffixes.size() - 1, stage));
			return BlockModelGenerators.plainVariant(models.computeIfAbsent(stageName, name -> stageTemplate.create(modelId(name),
				TextureMapping.singleSlot(slot, block(name)), this.gen.modelOutput)));
		})));
	}

	private void pieBlock(Block block) {
		String name = Util.name(block);
		this.gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
			.with(PropertyDispatch.initial(PieBlock.BITES).generate(bites -> {
				String suffix = bites > 0 ? "_slice" + bites : "";
				TextureMapping mapping = new TextureMapping()
					.put(TextureSlot.TOP, block(name + "_top"))
					.put(TextureSlot.BOTTOM, block(name + "_bottom"))
					.put(TextureSlot.SIDE, block(name + "_side"))
					.put(TextureSlot.PARTICLE, block(name + "_top"));
				if (bites > 0) {
					mapping.put(INNER, block(name + "_inner"));
				}
				return BlockModelGenerators.plainVariant(template(Util.rl(FarmersDelight.MODID, "block/template_pie" + suffix), bites > 0 ? CAKE_INNER_SLOTS : CAKE_SLOTS)
					.create(modelId(name + suffix), mapping, this.gen.modelOutput));
			}))
			.with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
	}

	private void cakeBlock(Block block) {
		String name = Util.name(block);
		this.gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(PropertyDispatch.initial(CakeBlock.BITES).generate(bites -> {
			String suffix = bites > 0 ? "_slice" + bites : "";
			TextureMapping mapping = new TextureMapping()
				.put(TextureSlot.TOP, block(name + "_top"))
				.put(TextureSlot.BOTTOM, block(name + "_bottom"))
				.put(TextureSlot.SIDE, block(name + "_side"))
				.put(TextureSlot.PARTICLE, block(name + "_side"));
			if (bites > 0) {
				mapping.put(TextureSlot.INSIDE, block(name + "_inner"));
			}
			return BlockModelGenerators.plainVariant(template(Identifier.withDefaultNamespace("block/cake" + suffix), bites > 0 ? CAKE_INSIDE_SLOTS : CAKE_SLOTS)
				.create(modelId(name + suffix), mapping, this.gen.modelOutput));
		})));
	}

	private void candleCakeBlock(String name, String cakeName) {
		Block block = BuiltInRegistries.BLOCK.getValue(Util.cr(name));
		String candle = name.replace("_" + cakeName, "");
		ModelTemplate candleTemplate = template(Identifier.withDefaultNamespace("block/template_cake_with_candle"),
			TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE, TextureSlot.PARTICLE, TextureSlot.CANDLE);
		this.gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(PropertyDispatch.initial(AbstractCandleBlock.LIT).generate(lit -> {
			String suffix = lit ? "_lit" : "";
			TextureMapping mapping = new TextureMapping()
				.put(TextureSlot.BOTTOM, block(cakeName + "_bottom"))
				.put(TextureSlot.CANDLE, vanillaBlock(candle + suffix))
				.put(TextureSlot.PARTICLE, block(cakeName + "_side"))
				.put(TextureSlot.SIDE, block(cakeName + "_side"))
				.put(TextureSlot.TOP, block(cakeName + "_top"));
			return BlockModelGenerators.plainVariant(candleTemplate.create(modelId(name + suffix), mapping, this.gen.modelOutput));
		})));
	}

	private void cabinetBlock(Block block, String woodType) {
		String name = Util.name(block);
		this.gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
			.with(PropertyDispatch.initial(CabinetBlock.OPEN).generate(open -> {
				String suffix = open ? "_open" : "";
				return BlockModelGenerators.plainVariant(ModelTemplates.CUBE_ORIENTABLE.create(modelId(name + suffix), new TextureMapping()
					.put(TextureSlot.SIDE, block(woodType + "_cabinet_side"))
					.put(TextureSlot.FRONT, block(woodType + "_cabinet_front" + suffix))
					.put(TextureSlot.TOP, block(woodType + "_cabinet_top")), this.gen.modelOutput));
			}))
			.with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
	}

	private void beehive(Block block) {
		String name = Util.name(block);
		MultiVariant normal = BlockModelGenerators.plainVariant(ModelTemplates.CUBE_ORIENTABLE.create(modelId(name), new TextureMapping()
			.put(TextureSlot.SIDE, block(name + "_side"))
			.put(TextureSlot.FRONT, block(name + "_front"))
			.put(TextureSlot.TOP, block(name + "_end")), this.gen.modelOutput));
		MultiVariant honey = BlockModelGenerators.plainVariant(ModelTemplates.CUBE_ORIENTABLE.create(modelId(name + "_honey"), new TextureMapping()
			.put(TextureSlot.SIDE, block(name + "_side"))
			.put(TextureSlot.FRONT, block(name + "_front_honey"))
			.put(TextureSlot.TOP, block(name + "_end")), this.gen.modelOutput));
		this.gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
			.with(PropertyDispatch.initial(BeehiveBlock.HONEY_LEVEL).generate(level -> level == BeehiveBlock.MAX_HONEY_LEVELS ? honey : normal))
			.with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
	}

	private void ladder(Block block) {
		Material texture = TextureMapping.getBlockTexture(block);
		Identifier model = template(Identifier.withDefaultNamespace("block/ladder"), TextureSlot.TEXTURE, TextureSlot.PARTICLE)
			.create(block, new TextureMapping().put(TextureSlot.TEXTURE, texture).put(TextureSlot.PARTICLE, texture), this.gen.modelOutput);
		this.gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(block, BlockModelGenerators.plainVariant(model))
			.with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
		this.gen.registerSimpleFlatItemModel(block);
	}

	private void leafPile(Block block, Block leaves) {
		String texture = TextureMapping.getBlockTexture(leaves).sprite().toString();
		JsonObject face = new JsonObject();
		face.addProperty("texture", "#all");
		face.addProperty("tintindex", 0);
		JsonObject north = face.deepCopy();
		north.add("uv", uv(16, 0, 0, 16));
		JsonObject south = face.deepCopy();
		south.add("uv", uv(0, 0, 16, 16));
		JsonObject faces = new JsonObject();
		faces.add("north", north);
		faces.add("south", south);
		JsonObject element = new JsonObject();
		element.add("from", uv(0, 0, 0.1F));
		element.add("to", uv(16, 16, 0.1F));
		element.add("faces", faces);
		JsonObject textures = new JsonObject();
		textures.addProperty("all", texture);
		textures.addProperty("particle", texture);
		JsonObject json = new JsonObject();
		json.addProperty("ambientocclusion", false);
		json.add("textures", textures);
		JsonArray elements = new JsonArray();
		elements.add(element);
		json.add("elements", elements);
		Identifier model = ModelLocationUtils.getModelLocation(block);
		this.gen.modelOutput.accept(model, () -> json);

		MultiVariant variant = BlockModelGenerators.plainVariant(model);
		MultiPartGenerator generator = MultiPartGenerator.multiPart(block);
		for (Direction direction : List.of(Direction.UP, Direction.DOWN, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST)) {
			generator.with(BlockModelGenerators.condition().term(MultifaceBlock.getFaceProperty(direction), true),
				variant.with(BlockModelGenerators.MULTIFACE_GENERATOR.get(direction)));
		}
		this.gen.blockStateOutput.accept(generator);

		Identifier itemModel = ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(block.asItem()),
			TextureMapping.layer0(TextureMapping.getBlockTexture(leaves)), this.gen.modelOutput);
		this.gen.registerSimpleTintedItemModel(block, itemModel, ItemModelUtils.constantTint(FOLIAGE_TINT));
	}

	private void chiseledBookshelf(Block block) {
		String name = Util.name(block);
		Identifier body = template(Identifier.withDefaultNamespace("block/chiseled_bookshelf"), TextureSlot.SIDE, TextureSlot.TOP)
			.create(block, new TextureMapping().put(TextureSlot.SIDE, block(name + "_side")).put(TextureSlot.TOP, block(name + "_top")), this.gen.modelOutput);
		Identifier inventory = template(Identifier.withDefaultNamespace("block/chiseled_bookshelf_inventory"), TextureSlot.FRONT, TextureSlot.SIDE, TextureSlot.TOP)
			.createWithSuffix(block, "_inventory", new TextureMapping()
				.put(TextureSlot.FRONT, block(name + "_empty"))
				.put(TextureSlot.SIDE, block(name + "_side"))
				.put(TextureSlot.TOP, block(name + "_top")), this.gen.modelOutput);
		List<BooleanProperty> slots = List.of(ChiseledBookShelfBlock.SLOT_0_OCCUPIED, ChiseledBookShelfBlock.SLOT_1_OCCUPIED,
			ChiseledBookShelfBlock.SLOT_2_OCCUPIED, ChiseledBookShelfBlock.SLOT_3_OCCUPIED, ChiseledBookShelfBlock.SLOT_4_OCCUPIED,
			ChiseledBookShelfBlock.SLOT_5_OCCUPIED);
		List<Pair<MultiVariant, MultiVariant>> slotModels = SLOT_POSITIONS.stream().map(pos -> {
			ModelTemplate slotTemplate = template(modelId(name + "_slot_" + pos), TextureSlot.TEXTURE);
			return Pair.of(
				BlockModelGenerators.plainVariant(slotTemplate.create(modelId(name + "_occupied_slot_" + pos),
					TextureMapping.singleSlot(TextureSlot.TEXTURE, block(name + "_occupied")), this.gen.modelOutput)),
				BlockModelGenerators.plainVariant(slotTemplate.create(modelId(name + "_empty_slot_" + pos),
					TextureMapping.singleSlot(TextureSlot.TEXTURE, block(name + "_empty")), this.gen.modelOutput)));
		}).toList();
		MultiVariant bodyVariant = BlockModelGenerators.plainVariant(body);
		MultiPartGenerator generator = MultiPartGenerator.multiPart(block);
		BlockModelGenerators.forEachHorizontalDirection((direction, rotation) -> {
			Condition facing = BlockModelGenerators.condition().term(BlockStateProperties.HORIZONTAL_FACING, direction).build();
			generator.with(facing, bodyVariant.with(rotation).with(BlockModelGenerators.UV_LOCK));
			for (int i = 0; i < slots.size(); i++) {
				for (boolean occupied : List.of(true, false)) {
					MultiVariant model = occupied ? slotModels.get(i).getFirst() : slotModels.get(i).getSecond();
					generator.with(new CombinedCondition(CombinedCondition.Operation.AND,
							List.of(facing, BlockModelGenerators.condition().term(slots.get(i), occupied).build())),
						model.with(rotation).with(BlockModelGenerators.UV_LOCK));
				}
			}
		});
		this.gen.blockStateOutput.accept(generator);
		this.gen.registerSimpleItemModel(block, inventory);
	}

	private void boards(Block block) {
		String texture = TextureMapping.getBlockTexture(block).sprite().toString();
		Identifier vertical = ModelLocationUtils.getModelLocation(block);
		Identifier horizontal = ModelLocationUtils.getModelLocation(block, "_horizontal");
		this.gen.modelOutput.accept(vertical, () -> boardsModel(texture, 0, 180, 180, 0));
		this.gen.modelOutput.accept(horizontal, () -> boardsModel(texture, 90, 90, 90, 90));
		this.gen.blockStateOutput.accept(BlockModelGenerators.createRotatedPillarWithHorizontalVariant(block,
			BlockModelGenerators.plainVariant(vertical), BlockModelGenerators.plainVariant(horizontal)));
	}

	private static JsonObject boardsModel(String texture, int north, int south, int east, int west) {
		JsonObject faces = new JsonObject();
		faces.add("down", boardFace("down", 0));
		faces.add("up", boardFace("up", 180));
		faces.add("north", boardFace("north", north));
		faces.add("south", boardFace("south", south));
		faces.add("east", boardFace("east", east));
		faces.add("west", boardFace("west", west));
		JsonObject element = new JsonObject();
		element.add("from", uv(0, 0, 0));
		element.add("to", uv(16, 16, 16));
		element.add("faces", faces);
		JsonArray elements = new JsonArray();
		elements.add(element);
		JsonObject textures = new JsonObject();
		textures.addProperty("all", texture);
		JsonObject json = new JsonObject();
		json.addProperty("parent", "minecraft:block/cube_all");
		json.add("textures", textures);
		json.add("elements", elements);
		return json;
	}

	private static JsonObject boardFace(String side, int rotation) {
		JsonObject face = new JsonObject();
		face.addProperty("texture", "#all");
		if (rotation != 0) {
			face.addProperty("rotation", rotation);
		}
		face.addProperty("cullface", side);
		return face;
	}

	private static JsonArray uv(float... values) {
		JsonArray array = new JsonArray();
		for (float value : values) {
			if (value == (int) value) {
				array.add((int) value);
			} else {
				array.add(value);
			}
		}
		return array;
	}

	private void chest(Block chest, Block planks, String texture) {
		this.gen.createParticleOnlyBlock(chest, planks);
		this.gen.itemModelOutput.accept(chest.asItem(), ItemModelUtils.specialModel(Identifier.withDefaultNamespace("item/chest"),
			new ChestSpecialRenderer.Unbaked(Util.cr("lucuma/" + texture))));
	}

	private void roeBlock(Block block) {
		Material texture = TextureMapping.getBlockTexture(block);
		Identifier model = template(Identifier.withDefaultNamespace("block/frogspawn"), TextureSlot.TEXTURE, TextureSlot.PARTICLE)
			.create(block, new TextureMapping().put(TextureSlot.TEXTURE, texture).put(TextureSlot.PARTICLE, texture).forceAllTranslucent(), this.gen.modelOutput);
		this.simpleBlock(block, model);
	}
}
