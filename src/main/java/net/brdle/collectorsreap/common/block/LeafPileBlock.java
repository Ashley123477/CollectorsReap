package net.brdle.collectorsreap.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.state.BlockState;

public class LeafPileBlock extends MultifaceBlock {
	public static final MapCodec<LeafPileBlock> CODEC = simpleCodec(LeafPileBlock::new);

	public LeafPileBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected MapCodec<LeafPileBlock> codec() {
		return CODEC;
	}

	@Override
	protected boolean propagatesSkylightDown(BlockState state) {
		return state.getFluidState().isEmpty();
	}
}
