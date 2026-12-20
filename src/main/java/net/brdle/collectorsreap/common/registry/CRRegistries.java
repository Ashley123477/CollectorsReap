package net.brdle.collectorsreap.common.registry;

import net.brdle.collectorsreap.CollectorsReap;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

// Properties need the id up front now, so remember which one is being registered
public final class CRRegistries {
	public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CollectorsReap.MODID);
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CollectorsReap.MODID);

	private static ResourceKey<Block> currentBlock;
	private static ResourceKey<Item> currentItem;
	// Components aren't bound during datagen, so it uses this list
	private static final Set<ResourceKey<Item>> FOODS = new HashSet<>();

	private CRRegistries() {}

	public static <B extends Block> DeferredBlock<B> block(String name, Supplier<B> block) {
		return BLOCKS.register(name, id -> {
			ResourceKey<Block> previous = currentBlock;
			currentBlock = ResourceKey.create(Registries.BLOCK, id);
			try {
				return block.get();
			} finally {
				currentBlock = previous;
			}
		});
	}

	public static <I extends Item> DeferredItem<I> item(String name, Supplier<I> item) {
		return ITEMS.register(name, id -> {
			ResourceKey<Item> previous = currentItem;
			currentItem = ResourceKey.create(Registries.ITEM, id);
			try {
				return item.get();
			} finally {
				currentItem = previous;
			}
		});
	}

	public static ResourceKey<Block> currentBlock() {
		return Objects.requireNonNull(currentBlock, "Block properties created outside of block registration");
	}

	public static void markFood() {
		if (currentItem != null) {
			FOODS.add(currentItem);
		}
	}

	public static boolean isFood(ResourceKey<Item> key) {
		return FOODS.contains(key);
	}

	public static ResourceKey<Item> currentItem() {
		return Objects.requireNonNull(currentItem, "Item properties created outside of item registration");
	}

	public static BlockBehaviour.Properties blockProps() {
		return BlockBehaviour.Properties.of().setId(currentBlock());
	}

	public static BlockBehaviour.Properties copy(BlockBehaviour block) {
		return BlockBehaviour.Properties.ofFullCopy(block).setId(currentBlock());
	}

	public static BlockBehaviour.Properties copy(Supplier<? extends Block> block) {
		return copy(block.get());
	}

	public static BlockBehaviour.Properties withId(BlockBehaviour.Properties properties) {
		return properties.setId(currentBlock());
	}

	public static Item.Properties itemProps() {
		return withIdIfRegistering(new Item.Properties());
	}

	public static Item.Properties withIdIfRegistering(Item.Properties properties) {
		return currentItem != null ? properties.setId(currentItem) : properties;
	}

	public static Item.Properties withId(Item.Properties properties) {
		return properties.setId(currentItem());
	}

	public static void register(IEventBus bus) {
		BLOCKS.register(bus);
		ITEMS.register(bus);
	}
}
