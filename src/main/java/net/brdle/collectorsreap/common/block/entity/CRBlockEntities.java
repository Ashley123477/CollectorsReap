package net.brdle.collectorsreap.common.block.entity;

import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.common.block.CRBlocks;
import net.brdle.collectorsreap.common.entity.CREntities;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.world.poi.ExtendPoiTypesEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CRBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, CollectorsReap.MODID);

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WoodenChestBlockEntity>> CHEST = BLOCK_ENTITIES.register("chest",
		() -> new BlockEntityType<>(WoodenChestBlockEntity::new, CRBlocks.LUCUMA_CHEST.get()));
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<WoodenTrappedChestBlockEntity>> TRAPPED_CHEST = BLOCK_ENTITIES.register("trapped_chest",
		() -> new BlockEntityType<>(WoodenTrappedChestBlockEntity::new, CRBlocks.TRAPPED_LUCUMA_CHEST.get()));

	public static void register(IEventBus bus) {
		// 1.21.1 worlds saved these under Blueprint's ids.
		// If Blueprint is installed the ids belong to it, so leave them alone
		if (!ModList.get().isLoaded("blueprint")) {
			BLOCK_ENTITIES.addAlias(blueprint("chest"), CHEST.getId());
			BLOCK_ENTITIES.addAlias(blueprint("trapped_chest"), TRAPPED_CHEST.getId());
			BLOCK_ENTITIES.addAlias(blueprint("sign"), Identifier.withDefaultNamespace("sign"));
			BLOCK_ENTITIES.addAlias(blueprint("hanging_sign"), Identifier.withDefaultNamespace("hanging_sign"));
			BLOCK_ENTITIES.addAlias(blueprint("beehive"), Identifier.withDefaultNamespace("beehive"));
			BLOCK_ENTITIES.addAlias(blueprint("chiseled_bookshelf"), Identifier.withDefaultNamespace("chiseled_bookshelf"));
			CREntities.ENTITIES.addAlias(blueprint("boat"), CREntities.LUCUMA_BOAT.getId());
			CREntities.ENTITIES.addAlias(blueprint("chest_boat"), CREntities.LUCUMA_CHEST_BOAT.getId());
			NeoForge.EVENT_BUS.addListener(LegacySignText::onChunkLoad);
		}
		BLOCK_ENTITIES.register(bus);
		bus.addListener(CRBlockEntities::addBlocksToVanillaTypes);
		bus.addListener(CRBlockEntities::extendPoiTypes);
	}

	private static Identifier blueprint(String path) {
		return Identifier.fromNamespaceAndPath("blueprint", path);
	}

	private static void addBlocksToVanillaTypes(BlockEntityTypeAddBlocksEvent event) {
		event.modify(BlockEntityType.SIGN, CRBlocks.LUCUMA_SIGN.get(), CRBlocks.LUCUMA_WALL_SIGN.get());
		event.modify(BlockEntityType.HANGING_SIGN, CRBlocks.LUCUMA_HANGING_SIGN.get(), CRBlocks.LUCUMA_WALL_HANGING_SIGN.get());
		event.modify(BlockEntityType.BEEHIVE, CRBlocks.LUCUMA_BEEHIVE.get());
		event.modify(BlockEntityType.CHISELED_BOOKSHELF, CRBlocks.CHISELED_LUCUMA_BOOKSHELF.get());
	}

	private static void extendPoiTypes(ExtendPoiTypesEvent event) {
		event.addBlockToPoi(PoiTypes.BEEHIVE, CRBlocks.LUCUMA_BEEHIVE.get());
	}
}
