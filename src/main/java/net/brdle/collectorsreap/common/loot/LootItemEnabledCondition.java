package net.brdle.collectorsreap.common.loot;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.common.config.CRConfig;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.NotNull;

public class LootItemEnabledCondition implements LootItemCondition {
 public static final com.mojang.serialization.MapCodec<LootItemEnabledCondition> CODEC = com.mojang.serialization.Codec.STRING.fieldOf("item").xmap(LootItemEnabledCondition::new, condition -> condition.item);
	final String item;

	LootItemEnabledCondition(String item) {
		this.item = item;
	}

	private static LootItemCondition.Builder enabled(String item) {
		return () -> new LootItemEnabledCondition(item);
	}

	public static LootItemCondition.Builder enabled(DeferredHolder<? extends ItemLike, ?> item) {
		return enabled(Util.name(item));
	}

	@Override
	public @NotNull LootItemConditionType getType() {
		return CRLootItemConditions.ENABLED.get();
	}

	/**
	 * Evaluates this predicate on the given argument.
	 *
	 * @param context the input argument
	 * @return {@code true} if the input argument matches the predicate,
	 * otherwise {@code false}
	 */
	@Override
	public boolean test(LootContext context) {
		return CRConfig.verify(this.item);
	}

}
