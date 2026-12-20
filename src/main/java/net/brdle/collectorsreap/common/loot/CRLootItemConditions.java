package net.brdle.collectorsreap.common.loot;

import com.mojang.serialization.MapCodec;
import net.brdle.collectorsreap.CollectorsReap;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class CRLootItemConditions {

	private static final DeferredRegister<MapCodec<? extends LootItemCondition>> LICT = DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, CollectorsReap.MODID);

	public static final DeferredHolder<MapCodec<? extends LootItemCondition>, MapCodec<LootItemBlockIsTagCondition>> IS_TAG = LICT.register("is_tag",
		() -> LootItemBlockIsTagCondition.CODEC);
	public static final DeferredHolder<MapCodec<? extends LootItemCondition>, MapCodec<LootItemEnabledCondition>> ENABLED = LICT.register("enabled",
		() -> LootItemEnabledCondition.CODEC);

	public static void create(IEventBus bus) {
		LICT.register(bus);
	}
}
