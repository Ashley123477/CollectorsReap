package net.brdle.collectorsreap.common.loot;

import com.mojang.serialization.Codec;
import net.brdle.collectorsreap.CollectorsReap;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class CRLootModifiers {
	private static final DeferredRegister<com.mojang.serialization.MapCodec<? extends IGlobalLootModifier>> GLM = DeferredRegister.create(net.neoforged.neoforge.registries.NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, CollectorsReap.MODID);

	public static final DeferredHolder<com.mojang.serialization.MapCodec<? extends IGlobalLootModifier>, com.mojang.serialization.MapCodec<AddItemLootModifier>> ADD_ITEM = GLM.register("add_item", AddItemLootModifier.CODEC);

	public static void create(IEventBus bus) {
		GLM.register(bus);
	}
}