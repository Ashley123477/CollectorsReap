package net.brdle.collectorsreap.data.gen;

import com.teamabnormals.blueprint.common.remolder.data.RemolderProvider;
import static com.teamabnormals.blueprint.common.remolder.util.LootRemolders.addEntry;
import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.common.block.CRBlocks;
import net.brdle.collectorsreap.common.item.CRItems;
import net.brdle.collectorsreap.common.loot.LootItemEnabledCondition;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.neoforged.neoforge.registries.DeferredHolder;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CRLootModifierProvider extends RemolderProvider {
	public CRLootModifierProvider(PackOutput output, CompletableFuture<Provider> provider) {
		super(CollectorsReap.MODID, PackOutput.Target.DATA_PACK, output, provider);
	}

	@Override
	protected void registerEntries(Provider provider) {
		this.entry("abandoned_mineshaft").path("minecraft:loot_table/" + BuiltInLootTables.ABANDONED_MINESHAFT.location().getPath())
			.remolder(addEntry(0,
				LootItem.lootTableItem(CRItems.LIME.get())
					.setWeight(8)
					.apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2)))
					.when(enabled(CRItems.LIME)).build()
			));
		this.entry("simple_dungeon").path("minecraft:loot_table/" + BuiltInLootTables.SIMPLE_DUNGEON.location().getPath())
			.remolder(addEntry(0,
				LootItem.lootTableItem(CRItems.LIME_SEEDS.get())
					.setWeight(10)
					.apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4)))
					.when(enabled(CRItems.LIME_SEEDS)).build()
			));
		this.entry("bastion_hoglin_stable").path("minecraft:loot_table/" + BuiltInLootTables.BASTION_HOGLIN_STABLE.location().getPath())
			.remolder(addEntry(0,
				LootItem.lootTableItem(CRItems.POMEGRANATE_SLICE.get())
					.setWeight(10)
					.apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 12)))
					.when(enabled(CRItems.POMEGRANATE_SLICE)).build()
			));
		this.entry("bastion_other").path("minecraft:loot_table/" + BuiltInLootTables.BASTION_OTHER.location().getPath())
			.remolder(addEntry(0,
				LootItem.lootTableItem(CRItems.POMEGRANATE_SLICE.get())
					.setWeight(10)
					.apply(SetItemCountFunction.setCount(UniformGenerator.between(6, 16)))
					.when(enabled(CRItems.POMEGRANATE_SLICE)).build()
			));
		this.entry("ancient_city").path("minecraft:loot_table/" + BuiltInLootTables.ANCIENT_CITY.location().getPath())
			.remolder(addEntry(0,
				LootItem.lootTableItem(CRBlocks.LUCUMA_SAPLING.get())
					.setWeight(4)
					.when(enabled(CRBlocks.LUCUMA_SAPLING)).build()), addEntry(0,
				LootItem.lootTableItem(CRItems.GILDED_LUCUMA.get())
					.setWeight(1)
					.when(enabled(CRItems.GILDED_LUCUMA)).build()
			));
		this.entry("shipwreck_treasure").path("minecraft:loot_table/" + BuiltInLootTables.SHIPWRECK_TREASURE.location().getPath())
			.remolder(addEntry(0,
				LootItem.lootTableItem(CRItems.LUNAR_PEARL.get())
					.setWeight(14)
					.apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8)))
					.when(enabled(CRItems.LUNAR_PEARL)).build()
			));
		this.entry("buried_treasure").path("minecraft:loot_table/" + BuiltInLootTables.BURIED_TREASURE.location().getPath())
			.remolder(addEntry(0,
				LootItem.lootTableItem(CRItems.LUNAR_PEARL.get())
					.setWeight(2)
					.apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 7)))
					.when(enabled(CRItems.LUNAR_PEARL)).build()
			));
		this.entry(BuiltInLootTables.SNIFFER_DIGGING.location().getPath())
			.path("minecraft:loot_table/" + BuiltInLootTables.SNIFFER_DIGGING.location().getPath())
			.remolder(addEntry(0,
				LootItem.lootTableItem(CRItems.DAMSELFLOWER_SEEDS.get())
					.when(enabled(CRItems.DAMSELFLOWER_SEEDS)).build()), addEntry(0,
				LootItem.lootTableItem(CRItems.MOONTEAR_SEEDS.get())
					.when(enabled(CRItems.MOONTEAR_SEEDS)).build()), addEntry(0,
				LootItem.lootTableItem(CRItems.SKULL_LILY_SEEDS.get())
					.when(enabled(CRItems.SKULL_LILY_SEEDS)).build()), addEntry(0,
				LootItem.lootTableItem(CRItems.BULBOUS_ROSE_SEEDS.get())
					.when(enabled(CRItems.BULBOUS_ROSE_SEEDS)).build()), addEntry(0,
				LootItem.lootTableItem(CRItems.HEARTPETALS_SEEDS.get())
					.when(enabled(CRItems.HEARTPETALS_SEEDS)).build()
			));

		// Fishing
		final LootItemCondition.Builder inRiver = LocationCheck.checkLocation(LocationPredicate.Builder.location().setBiomes(net.minecraft.core.HolderSet.direct(provider.lookupOrThrow(net.minecraft.core.registries.Registries.BIOME).getOrThrow(Biomes.RIVER))));
		final LootItemCondition.Builder inSwamp = LocationCheck.checkLocation(LocationPredicate.Builder.location().setBiomes(net.minecraft.core.HolderSet.direct(provider.lookupOrThrow(net.minecraft.core.registries.Registries.BIOME).getOrThrow(Biomes.SWAMP))));
		final LootItemCondition.Builder inMangroveSwamp = LocationCheck.checkLocation(LocationPredicate.Builder.location().setBiomes(net.minecraft.core.HolderSet.direct(provider.lookupOrThrow(net.minecraft.core.registries.Registries.BIOME).getOrThrow(Biomes.MANGROVE_SWAMP))));
		final LootItemCondition.Builder inOcean = LocationCheck.checkLocation(LocationPredicate.Builder.location().setBiomes(net.minecraft.core.HolderSet.direct(provider.lookupOrThrow(net.minecraft.core.registries.Registries.BIOME).getOrThrow(Biomes.OCEAN))));
		final LootItemCondition.Builder inWarmOcean = LocationCheck.checkLocation(LocationPredicate.Builder.location().setBiomes(net.minecraft.core.HolderSet.direct(provider.lookupOrThrow(net.minecraft.core.registries.Registries.BIOME).getOrThrow(Biomes.WARM_OCEAN))));
		final LootItemCondition.Builder inColdOcean = LocationCheck.checkLocation(LocationPredicate.Builder.location().setBiomes(net.minecraft.core.HolderSet.direct(provider.lookupOrThrow(net.minecraft.core.registries.Registries.BIOME).getOrThrow(Biomes.COLD_OCEAN))));
		this.entry(BuiltInLootTables.FISHING_FISH.location().getPath())
			.path("minecraft:loot_table/" + BuiltInLootTables.FISHING_FISH.location().getPath())
			.remolder(addEntry(0,
				LootItem.lootTableItem(CRItems.PLATINUM_BASS.get())
					.setWeight(7)
					.when(inRiver)
					.when(enabled(CRItems.PLATINUM_BASS)).build()), addEntry(0,
				LootItem.lootTableItem(CRItems.TIGER_PRAWN.get())
					.setWeight(9)
					.when(inRiver.or(inSwamp).or(inMangroveSwamp))
					.when(enabled(CRItems.TIGER_PRAWN)).build()), addEntry(0,
				LootItem.lootTableItem(CRItems.URCHIN.get())
					.setWeight(9)
					.when(inOcean.or(inWarmOcean).or(inColdOcean))
					.when(enabled(CRItems.URCHIN)).build()), addEntry(0,
				LootItem.lootTableItem(CRItems.CLAM.get())
					.setWeight(10)
					.when(inOcean.or(inWarmOcean).or(inColdOcean))
					.when(enabled(CRItems.CLAM)).build()
			));
	}

	private LootItemCondition.Builder enabled(DeferredHolder<? extends ItemLike, ?> feature) {
		return LootItemEnabledCondition.enabled(feature);
	}
}
