package net.brdle.collectorsreap.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class StrippableLogBlock extends RotatedPillarBlock {
	private final Supplier<? extends Block> stripped;

	public StrippableLogBlock(Supplier<? extends Block> stripped, Properties properties) {
		super(properties);
		this.stripped = stripped;
	}

	@Override
	public MapCodec<? extends RotatedPillarBlock> codec() {
		return RotatedPillarBlock.CODEC;
	}

	@Override
	public @Nullable BlockState getToolModifiedState(BlockState state, UseOnContext context, ItemAbility itemAbility, boolean simulate) {
		if (itemAbility == ItemAbilities.AXE_STRIP && context.getItemInHand().canPerformAction(itemAbility)) {
			return this.stripped.get().withPropertiesOf(state);
		}
		return super.getToolModifiedState(state, context, itemAbility, simulate);
	}
}
