package net.brdle.collectorsreap.data.gen;

import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.data.pack.CRTrimMaterials;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.KeyTagProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import java.util.concurrent.CompletableFuture;
import org.jetbrains.annotations.NotNull;

public class CRTrimMaterialTagProvider extends KeyTagProvider<TrimMaterial> {
	// Blueprint
	private static final TagKey<TrimMaterial> GENERATES_OVERRIDES = TagKey.create(Registries.TRIM_MATERIAL, Identifier.fromNamespaceAndPath("blueprint", "generates_overrides"));

	public CRTrimMaterialTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
		super(output, Registries.TRIM_MATERIAL, lookup, CollectorsReap.MODID);
	}

	@Override
	protected void addTags(HolderLookup.@NotNull Provider provider) {
		this.tag(GENERATES_OVERRIDES).add(CRTrimMaterials.PEARL);
	}
}
