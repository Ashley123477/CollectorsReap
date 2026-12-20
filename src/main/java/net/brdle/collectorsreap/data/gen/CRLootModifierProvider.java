package net.brdle.collectorsreap.data.gen;

import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.common.block.CRBlocks;
import net.brdle.collectorsreap.common.item.CRItems;
import net.brdle.collectorsreap.common.loot.LootItemEnabledCondition;
import net.minecraft.advancements.criterion.LocationPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import net.neoforged.neoforge.registries.DeferredHolder;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

// The empty weight in each table is the total weight of the vanilla pool,
// so the odds stay the same as when these were added to the pool directly
public class CRLootModifierProvider extends GlobalLootModifierProvider {
	private static final List<ResourceKey<LootTable>> TARGETS = List.of(
		BuiltInLootTables.ABANDONED_MINESHAFT,
		BuiltInLootTables.SIMPLE_DUNGEON,
		BuiltInLootTables.BASTION_HOGLIN_STABLE,
		BuiltInLootTables.BASTION_OTHER,
		BuiltInLootTables.ANCIENT_CITY,
		BuiltInLootTables.SHIPWRECK_TREASURE,
		BuiltInLootTables.BURIED_TREASURE,
		BuiltInLootTables.SNIFFER_DIGGING,
		BuiltInLootTables.FISHING
	);

	public CRLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries, CollectorsReap.MODID);
	}

	@Override
	protected void start() {
		for (ResourceKey<LootTable> target : TARGETS) {
			this.add(name(target), new AddTableLootModifier(
				new LootItemCondition[]{LootTableIdCondition.builder(target.identifier()).build()},
				IGlobalLootModifier.DEFAULT_PRIORITY,
				inject(target)));
		}
	}

	private static String name(ResourceKey<LootTable> target) {
		final String path = target.identifier().getPath();
		return path.substring(path.lastIndexOf('/') + 1);
	}

	private static ResourceKey<LootTable> inject(ResourceKey<LootTable> target) {
		return ResourceKey.create(Registries.LOOT_TABLE, Util.cr("inject/" + name(target)));
	}

	public static class Injects implements LootTableSubProvider {
		private final HolderLookup.Provider registries;

		public Injects(HolderLookup.Provider registries) {
			this.registries = registries;
		}

		@Override
		public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> output) {
			output.accept(inject(BuiltInLootTables.ABANDONED_MINESHAFT), table(ConstantValue.exactly(1), 71,
				LootItem.lootTableItem(CRItems.LIME.get())
					.setWeight(8)
					.apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2)))
					.when(enabled(CRItems.LIME))));
			output.accept(inject(BuiltInLootTables.SIMPLE_DUNGEON), table(UniformGenerator.between(1, 3), 144,
				LootItem.lootTableItem(CRItems.LIME_SEEDS.get())
					.setWeight(10)
					.apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4)))
					.when(enabled(CRItems.LIME_SEEDS))));
			output.accept(inject(BuiltInLootTables.BASTION_HOGLIN_STABLE), table(ConstantValue.exactly(1), 100,
				LootItem.lootTableItem(CRItems.POMEGRANATE_SLICE.get())
					.setWeight(10)
					.apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 12)))
					.when(enabled(CRItems.POMEGRANATE_SLICE))));
			output.accept(inject(BuiltInLootTables.BASTION_OTHER), table(ConstantValue.exactly(1), 89,
				LootItem.lootTableItem(CRItems.POMEGRANATE_SLICE.get())
					.setWeight(10)
					.apply(SetItemCountFunction.setCount(UniformGenerator.between(6, 16)))
					.when(enabled(CRItems.POMEGRANATE_SLICE))));
			output.accept(inject(BuiltInLootTables.ANCIENT_CITY), table(UniformGenerator.between(5, 10), 84,
				LootItem.lootTableItem(CRBlocks.LUCUMA_SAPLING.get())
					.setWeight(4)
					.when(enabled(CRBlocks.LUCUMA_SAPLING)),
				LootItem.lootTableItem(CRItems.GILDED_LUCUMA.get())
					.setWeight(1)
					.when(enabled(CRItems.GILDED_LUCUMA))));
			output.accept(inject(BuiltInLootTables.SHIPWRECK_TREASURE), table(UniformGenerator.between(3, 6), 150,
				LootItem.lootTableItem(CRItems.LUNAR_PEARL.get())
					.setWeight(14)
					.apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8)))
					.when(enabled(CRItems.LUNAR_PEARL))));
			output.accept(inject(BuiltInLootTables.BURIED_TREASURE), table(ConstantValue.exactly(1), 1,
				LootItem.lootTableItem(CRItems.LUNAR_PEARL.get())
					.setWeight(2)
					.apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 7)))
					.when(enabled(CRItems.LUNAR_PEARL))));
			output.accept(inject(BuiltInLootTables.SNIFFER_DIGGING), table(ConstantValue.exactly(1), 2,
				seed(CRItems.DAMSELFLOWER_SEEDS),
				seed(CRItems.MOONTEAR_SEEDS),
				seed(CRItems.SKULL_LILY_SEEDS),
				seed(CRItems.BULBOUS_ROSE_SEEDS),
				seed(CRItems.HEARTPETALS_SEEDS)));

			// Loot modifiers only run on the top fishing table, and fish are 85% of that
			final LootItemCondition.Builder inRiver = inBiome(Biomes.RIVER);
			final LootItemCondition.Builder inSwamp = inBiome(Biomes.SWAMP);
			final LootItemCondition.Builder inMangroveSwamp = inBiome(Biomes.MANGROVE_SWAMP);
			final LootItemCondition.Builder inOcean = inBiome(Biomes.OCEAN);
			final LootItemCondition.Builder inWarmOcean = inBiome(Biomes.WARM_OCEAN);
			final LootItemCondition.Builder inColdOcean = inBiome(Biomes.COLD_OCEAN);
			output.accept(inject(BuiltInLootTables.FISHING), LootTable.lootTable().withPool(pool(ConstantValue.exactly(1), 100,
				LootItem.lootTableItem(CRItems.PLATINUM_BASS.get())
					.setWeight(7)
					.when(inRiver)
					.when(enabled(CRItems.PLATINUM_BASS)),
				LootItem.lootTableItem(CRItems.TIGER_PRAWN.get())
					.setWeight(9)
					.when(inRiver.or(inSwamp).or(inMangroveSwamp))
					.when(enabled(CRItems.TIGER_PRAWN)),
				LootItem.lootTableItem(CRItems.URCHIN.get())
					.setWeight(9)
					.when(inOcean.or(inWarmOcean).or(inColdOcean))
					.when(enabled(CRItems.URCHIN)),
				LootItem.lootTableItem(CRItems.CLAM.get())
					.setWeight(10)
					.when(inOcean.or(inWarmOcean).or(inColdOcean))
					.when(enabled(CRItems.CLAM))
			).when(LootItemRandomChanceCondition.randomChance(0.85F))));
		}

		private LootItemCondition.Builder inBiome(ResourceKey<Biome> biome) {
			return LocationCheck.checkLocation(LocationPredicate.Builder.location()
				.setBiomes(HolderSet.direct(this.registries.lookupOrThrow(Registries.BIOME).getOrThrow(biome))));
		}

		private static LootPoolEntryContainer.Builder<?> seed(DeferredHolder<? extends ItemLike, ?> item) {
			return LootItem.lootTableItem(item.get()).when(enabled(item));
		}

		private static LootTable.Builder table(NumberProvider rolls, int vanillaWeight, LootPoolEntryContainer.Builder<?>... entries) {
			return LootTable.lootTable().withPool(pool(rolls, vanillaWeight, entries));
		}

		private static LootPool.Builder pool(NumberProvider rolls, int vanillaWeight, LootPoolEntryContainer.Builder<?>... entries) {
			final LootPool.Builder pool = LootPool.lootPool()
				.setRolls(rolls)
				.add(EmptyLootItem.emptyItem().setWeight(vanillaWeight));
			for (LootPoolEntryContainer.Builder<?> entry : entries) {
				pool.add(entry);
			}
			return pool;
		}

		private static LootItemCondition.Builder enabled(DeferredHolder<? extends ItemLike, ?> feature) {
			return LootItemEnabledCondition.enabled(feature);
		}
	}
}
