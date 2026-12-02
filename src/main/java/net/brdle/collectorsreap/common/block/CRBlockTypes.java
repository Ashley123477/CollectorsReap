package net.brdle.collectorsreap.common.block;

import com.mojang.serialization.MapCodec;
import net.brdle.collectorsreap.CollectorsReap;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class CRBlockTypes {
    private static final DeferredRegister<MapCodec<? extends Block>> TYPES = DeferredRegister.create(Registries.BLOCK_TYPE, CollectorsReap.MODID);
    static {
        TYPES.register("effect_candle_cake", () -> EffectCandleCakeBlock.CODEC);
        TYPES.register("scented_candle", () -> ScentedCandleBlock.CODEC);
    }
    public static void register(IEventBus bus) { TYPES.register(bus); }
}
