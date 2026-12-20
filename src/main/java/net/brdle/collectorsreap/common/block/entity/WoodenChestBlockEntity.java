package net.brdle.collectorsreap.common.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class WoodenChestBlockEntity extends ChestBlockEntity {
	protected WoodenChestBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
		super(type, pos, state);
	}

	public WoodenChestBlockEntity(BlockPos pos, BlockState state) {
		this(CRBlockEntities.CHEST.get(), pos, state);
	}
}
