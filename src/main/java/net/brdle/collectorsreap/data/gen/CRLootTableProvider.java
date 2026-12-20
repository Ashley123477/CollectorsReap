package net.brdle.collectorsreap.data.gen;

import com.google.common.collect.ImmutableList;
import net.brdle.collectorsreap.common.loot.CRBlockLoot;
import net.brdle.collectorsreap.common.loot.CREntityLoot;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import java.util.Collections;

public class CRLootTableProvider extends LootTableProvider {
	public CRLootTableProvider(PackOutput output, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> lookup) {
		super(output, Collections.emptySet(), ImmutableList.of(
			new LootTableProvider.SubProviderEntry(CRBlockLoot::new, LootContextParamSets.BLOCK),
			new LootTableProvider.SubProviderEntry(CREntityLoot::new, LootContextParamSets.ENTITY),
			new LootTableProvider.SubProviderEntry(CRLootModifierProvider.Injects::new, LootContextParamSets.ALL_PARAMS)
		), lookup);
	}
}