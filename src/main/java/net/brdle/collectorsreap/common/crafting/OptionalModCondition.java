package net.brdle.collectorsreap.common.crafting;

import com.google.gson.JsonElement;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ExtraCodecs;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.conditions.ICondition;

// Only reads the other mod's condition when that mod is loaded
public record OptionalModCondition(String modid, JsonElement condition) implements ICondition {
    public static final MapCodec<OptionalModCondition> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
        Codec.STRING.fieldOf("modid").forGetter(OptionalModCondition::modid),
        ExtraCodecs.JSON.fieldOf("condition").forGetter(OptionalModCondition::condition)
    ).apply(instance, OptionalModCondition::new));

    @Override public boolean test(IContext context) {
        // The condition may have changed or gone, skip the recipe instead of crashing
        return ModList.get().isLoaded(modid) && ICondition.CODEC.parse(JsonOps.INSTANCE, condition).result()
            .map(c -> c.test(context))
            .orElse(false);
    }
    @Override public MapCodec<? extends ICondition> codec() { return CODEC; }
}
