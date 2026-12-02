package net.brdle.collectorsreap.common.item;

import com.mojang.datafixers.util.Pair;
import com.teamabnormals.blueprint.common.item.BlueprintBoatItem;
import com.teamabnormals.blueprint.core.registry.BlueprintBoatTypes;
import com.teamabnormals.blueprint.core.util.registry.ItemSubRegistryHelper;
import com.teamabnormals.blueprint.core.util.registry.RegistryHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;

public class CRItemSubRegistryHelper extends ItemSubRegistryHelper {
	public CRItemSubRegistryHelper(RegistryHelper parent) {
		super(parent, ((ItemSubRegistryHelper) parent.getItemSubHelper()).getDeferredRegister());
	}

	public Pair<DeferredHolder<Item, Item>, DeferredHolder<Item, Item>> createBoatAndChestBoatItem(String wood, Block block) {
		ResourceLocation type = ResourceLocation.fromNamespaceAndPath(this.parent.getModId(), wood);
		DeferredHolder<Item, Item> boat = this.deferredRegister.register(wood + "_boat", () -> new BlueprintBoatItem(false, type, createSimpleItemProperty(1)));
		DeferredHolder<Item, Item> chestBoat = this.deferredRegister.register(wood + "_chest_boat", () -> new BlueprintBoatItem(true, type, createSimpleItemProperty(1)));
		BlueprintBoatTypes.registerType(type, boat, chestBoat, () -> block, false);
		return Pair.of(boat, chestBoat);
	}

	/*
	public DeferredHolder<Item, Item> createFurnaceBoat(String name, BoatloadBoatType type) {
		return this.deferredRegister.register(name, () -> new FurnaceBoatItem(type));
	}

	public DeferredHolder<Item, Item> createFurnaceBoat(BoatloadBoatType type) {
		return this.createFurnaceBoat(type.registryName().getPath() + "_furnace_boat", type);
	}

	public DeferredHolder<Item, Item> createLargeBoat(String name, BoatloadBoatType type) {
		return this.deferredRegister.register(name, () -> new LargeBoatItem(type));
	}

	public DeferredHolder<Item, Item> createLargeBoat(BoatloadBoatType type) {
		return this.createLargeBoat("large_" + type.registryName().getPath() + "_boat", type);
	}
	 */
}