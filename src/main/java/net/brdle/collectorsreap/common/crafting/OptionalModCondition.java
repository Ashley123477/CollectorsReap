package net.brdle.collectorsreap.common.crafting;

import com.google.gson.JsonElement;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ExtraCodecs;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.conditions.ICondition;

/** Defers decoding an optional mod's own condition until that mod is present. */
public record OptionalModCondition(String modid, JsonElement condition) implements ICondition {
    public static final MapCodec<OptionalModCondition> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
        Codec.STRING.fieldOf("modid").forGetter(OptionalModCondition::modid),
        ExtraCodecs.JSON.fieldOf("condition").forGetter(OptionalModCondition::condition)
    ).apply(instance, OptionalModCondition::new));

    @Override public boolean test(IContext context) {
        // If the other mod changed or removed its condition, treat it as false (skip the recipe) instead of
        // throwing an exception that NeoForge's recipe loader doesn't catch.
        return ModList.get().isLoaded(modid) && ICondition.CODEC.parse(JsonOps.INSTANCE, condition).result()
            .map(c -> c.test(context))
            .orElse(false);
    }
    @Override public MapCodec<? extends ICondition> codec() { return CODEC; }
}
