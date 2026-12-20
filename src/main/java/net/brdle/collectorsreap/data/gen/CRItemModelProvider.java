package net.brdle.collectorsreap.data.gen;

import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.client.PollinatedProperty;
import net.brdle.collectorsreap.common.item.CRItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;

public class CRItemModelProvider extends ModelProvider {
	public CRItemModelProvider(PackOutput output) {
		super(output, CollectorsReap.MODID);
	}

	@Override
	public @NotNull String getName() {
		return "Item Models - " + CollectorsReap.MODID;
	}

	@Override
	protected @NotNull Stream<? extends Holder<Block>> getKnownBlocks() {
		return Stream.empty();
	}

	@Override
	protected @NotNull Stream<? extends Holder<Item>> getKnownItems() {
		Set<Item> owned = CRBlockModelProvider.ownedItems();
		return BuiltInRegistries.ITEM.listElements()
			.filter(h -> h.getKey().identifier().getNamespace().equals(CollectorsReap.MODID))
			.filter(h -> !owned.contains(h.value()));
	}

	@Override
	protected void registerModels(@NotNull BlockModelGenerators blockModels, @NotNull ItemModelGenerators itemModels) {
		Set<Item> items = new LinkedHashSet<>();
		this.getKnownItems().forEach(h -> items.add(h.value()));

		// Shared textures
		Map<Item, String> otherTexture = Map.of(
			CRItems.STRONG_LIMEADE.get(), "limeade",
			CRItems.STRONG_VERNAL_PURGE.get(), "vernal_purge",
			CRItems.LONG_LIMBO_BREW.get(), "limbo_brew",
			CRItems.STRONG_LIMBO_BREW.get(), "limbo_brew",
			CRItems.LONG_SWEET_RECOVERY.get(), "sweet_recovery",
			CRItems.STRONG_SWEET_RECOVERY.get(), "sweet_recovery"
		);
		otherTexture.forEach((item, texture) -> {
			this.flat(itemModels, item, new Material(Util.cr("item/" + texture)));
			items.remove(item);
		});

		// Block textures
		this.flat(itemModels, CRItems.PORTOBELLO.get(), new Material(Util.cr("block/portobello")));
		items.remove(CRItems.PORTOBELLO.get());
		this.flat(itemModels, CRItems.PORTOBELLO_COLONY.get(), new Material(Util.cr("block/portobello_colony_stage3")));
		items.remove(CRItems.PORTOBELLO_COLONY.get());

		// Straw Brush
		Item brush = CRItems.STRAW_BRUSH.get();
		Identifier brushModel = ModelTemplates.FLAT_HANDHELD_ITEM.create(brush, TextureMapping.layer0(brush), itemModels.modelOutput);
		Identifier pollinatedModel = ModelTemplates.FLAT_HANDHELD_ITEM.create(Util.cr("item/pollinated_straw_brush"),
			TextureMapping.layer0(new Material(Util.cr("item/pollinated_straw_brush"))), itemModels.modelOutput);
		itemModels.itemModelOutput.accept(brush, ItemModelUtils.conditional(new PollinatedProperty(),
			ItemModelUtils.plainModel(pollinatedModel), ItemModelUtils.plainModel(brushModel)));
		items.remove(brush);

		// Urchin Dart model is handmade
		Item dart = CRItems.URCHIN_DART.get();
		itemModels.itemModelOutput.accept(dart, ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(dart)));
		items.remove(dart);

		// Everything else
		items.forEach(item -> itemModels.generateFlatItem(item, ModelTemplates.FLAT_ITEM));
	}

	private void flat(ItemModelGenerators itemModels, Item item, Material texture) {
		Identifier model = ModelTemplates.FLAT_ITEM.create(item, TextureMapping.layer0(texture), itemModels.modelOutput);
		itemModels.itemModelOutput.accept(item, ItemModelUtils.plainModel(model));
	}
}
