package net.brdle.collectorsreap.client;

import com.teamabnormals.blueprint.core.api.BlueprintTrims;
import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.data.pack.CRTrimMaterials;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.SpriteSourceProvider;

public class CRSpriteSourceProvider extends SpriteSourceProvider {
	public CRSpriteSourceProvider(PackOutput output, java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> lookup, ExistingFileHelper helper) {
		super(output, lookup, CollectorsReap.MODID, helper);
	}

	@Override
	protected void gather() {
		this.atlas(BlueprintTrims.ARMOR_TRIMS_ATLAS).addSource(BlueprintTrims.materialPatternPermutations(CRTrimMaterials.PEARL));
		this.atlas(SpriteSourceProvider.BLOCKS_ATLAS).addSource(BlueprintTrims.materialPermutationsForItemLayers(CRTrimMaterials.PEARL));
	}
}