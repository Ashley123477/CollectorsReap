package net.brdle.collectorsreap.common.block;

import net.brdle.collectorsreap.common.registry.CRRegistries;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

// Only call these while registering a block, they need its id
public record WoodSetProperties(MapColor woodColor, MapColor barkColor) {

	private static BlockBehaviour.Properties copy(Block block) {
		return CRRegistries.copy(block);
	}

	public BlockBehaviour.Properties log() {
		return copy(Blocks.OAK_LOG).mapColor(state -> state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? this.woodColor : this.barkColor);
	}

	public BlockBehaviour.Properties wood() {
		return copy(Blocks.OAK_WOOD).mapColor(this.barkColor);
	}

	public BlockBehaviour.Properties strippedLog() {
		return copy(Blocks.STRIPPED_OAK_LOG).mapColor(this.woodColor);
	}

	public BlockBehaviour.Properties planks() {
		return copy(Blocks.OAK_PLANKS).mapColor(this.woodColor);
	}

	public BlockBehaviour.Properties door() {
		return copy(Blocks.OAK_DOOR).mapColor(this.woodColor);
	}

	public BlockBehaviour.Properties trapdoor() {
		return copy(Blocks.OAK_TRAPDOOR).mapColor(this.woodColor);
	}

	public BlockBehaviour.Properties pressurePlate() {
		return copy(Blocks.OAK_PRESSURE_PLATE).mapColor(this.woodColor);
	}

	public BlockBehaviour.Properties button() {
		return copy(Blocks.OAK_BUTTON);
	}

	public BlockBehaviour.Properties sign() {
		return copy(Blocks.OAK_SIGN).mapColor(this.woodColor);
	}

	public BlockBehaviour.Properties wallSign(Block standing) {
		return copy(Blocks.OAK_SIGN).mapColor(this.woodColor)
			.overrideLootTable(standing.getLootTable())
			.overrideDescription(standing.getDescriptionId());
	}

	public BlockBehaviour.Properties hangingSign() {
		return copy(Blocks.OAK_HANGING_SIGN).mapColor(this.woodColor);
	}

	public BlockBehaviour.Properties wallHangingSign(Block standing) {
		return copy(Blocks.OAK_HANGING_SIGN).mapColor(this.woodColor)
			.overrideLootTable(standing.getLootTable())
			.overrideDescription(standing.getDescriptionId());
	}

	public BlockBehaviour.Properties beehive() {
		return copy(Blocks.BEEHIVE).mapColor(this.woodColor);
	}

	public BlockBehaviour.Properties ladder() {
		return copy(Blocks.LADDER);
	}

	public BlockBehaviour.Properties bookshelf() {
		return copy(Blocks.BOOKSHELF).mapColor(this.woodColor);
	}

	public BlockBehaviour.Properties chiseledBookshelf() {
		return copy(Blocks.CHISELED_BOOKSHELF).mapColor(this.woodColor);
	}

	public BlockBehaviour.Properties chest() {
		return copy(Blocks.CHEST).mapColor(this.woodColor);
	}

	public BlockBehaviour.Properties leaves() {
		return copy(Blocks.OAK_LEAVES);
	}

	public BlockBehaviour.Properties leafPile() {
		return CRRegistries.blockProps()
			.mapColor(MapColor.PLANT)
			.replaceable()
			.noCollision()
			.strength(0.2F)
			.sound(SoundType.GRASS)
			.noOcclusion()
			.ignitedByLava()
			.pushReaction(PushReaction.DESTROY)
			.isSuffocating((state, level, pos) -> false)
			.isViewBlocking((state, level, pos) -> false);
	}

	public static BlockBehaviour.Properties sapling() {
		return copy(Blocks.OAK_SAPLING);
	}

	public static BlockBehaviour.Properties flowerPot() {
		return copy(Blocks.FLOWER_POT);
	}
}
