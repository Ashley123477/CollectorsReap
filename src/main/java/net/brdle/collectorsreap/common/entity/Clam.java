package net.brdle.collectorsreap.common.entity;

import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.brdle.collectorsreap.common.item.CRItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.neoforged.neoforge.common.NeoForgeMod;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Clam extends WaterGroundCreature {
	public static final int VARIANTS = 4;
	private static final EntityDataAccessor<Integer> VARIANT = SynchedEntityData.defineId(Clam.class, EntityDataSerializers.INT);
	public final AnimationState openAnimationState = new AnimationState();

	public Clam(EntityType<? extends Clam> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.@NotNull Builder createAttributes() {
		return Mob.createMobAttributes()
			.add(Attributes.MOVEMENT_SPEED, 0D)
			.add(Attributes.MAX_HEALTH, 10D);
	}

	public int getVariant() {
		return this.entityData.get(VARIANT);
	}

	private void setVariant(int variant) {
		this.entityData.set(VARIANT, variant);
	}

	@Override
	protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(VARIANT, 0);
	}

	@Override
	protected void addAdditionalSaveData(@NotNull ValueOutput output) {
		super.addAdditionalSaveData(output);
		output.putInt("Variant", getVariant());
	}

	@Override
	protected void readAdditionalSaveData(@NotNull ValueInput input) {
		super.readAdditionalSaveData(input);
		setVariant(Mth.clamp(input.getIntOr("Variant", 0), 0, VARIANTS - 1));
	}

	@Override
	public void saveToBucketTag(ItemStack bucket) {
		net.minecraft.world.entity.animal.Bucketable.saveDefaultDataToBucketTag(this, bucket);
		net.minecraft.world.item.component.CustomData.update(net.minecraft.core.component.DataComponents.BUCKET_ENTITY_DATA, bucket, nbt ->
			nbt.putInt("Variant", this.getVariant()));
	}

	@Override
	public void loadFromBucketTag(CompoundTag nbt) {
		net.minecraft.world.entity.animal.Bucketable.loadDefaultDataFromBucketTag(this, nbt);
		if (nbt.contains("Variant")) {
			this.setVariant(Mth.clamp(nbt.getIntOr("Variant", 0), 0, VARIANTS - 1));
		}
	}

	@Override
	public @NotNull ItemStack getBucketItemStack() {
		return CRItems.CLAM_BUCKET.get().getDefaultInstance();
	}

	@Override
	public @NotNull SoundEvent getPickupSound() {
		return SoundEvents.BUCKET_FILL_AXOLOTL;
	}

	@Override
	public SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor worldIn, @NotNull DifficultyInstance difficultyIn, @NotNull EntitySpawnReason reason, @Nullable SpawnGroupData spawnDataIn) {
		setVariant(getRandom().nextInt(VARIANTS));
		this.setXRot(this.getRandom().nextFloat());
		return super.finalizeSpawn(worldIn, difficultyIn, reason, spawnDataIn);
	}

	@Override
	public boolean isPushable() {
		return true;
	}

	@Override
	public void aiStep() {
		if (this.isInWater() && !this.onGround()) {
			this.sinkInFluid(NeoForgeMod.WATER_TYPE.value());
		}
		super.aiStep();
	}

	@Override
	public void tick() {
		super.tick();
		if (this.level().isClientSide()) {
			if (this.isInWater()) {
				this.openAnimationState.startIfStopped(this.tickCount);
			} else {
				this.openAnimationState.stop();
			}
		}
	}

	@Override
	protected void registerGoals() {
	}
}