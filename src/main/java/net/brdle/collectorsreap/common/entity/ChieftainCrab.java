package net.brdle.collectorsreap.common.entity;

import net.brdle.collectorsreap.common.item.CRItems;
import net.brdle.collectorsreap.data.CRBlockTags;
import net.brdle.collectorsreap.data.CRItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Bucketable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.fluids.FluidType;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ChieftainCrab extends Animal implements NeutralMob, Bucketable {
	private static final EntityDataAccessor<Boolean> FROM_BUCKET = SynchedEntityData.defineId(ChieftainCrab.class, EntityDataSerializers.BOOLEAN);
	private static final UniformInt PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(20, 39);
	private long persistentAngerEndTime = NO_ANGER_END_TIME;
	@Nullable private EntityReference<LivingEntity> persistentAngerTarget;
	public final AnimationState idleAnimationState = new AnimationState();
	public final AnimationState movingAnimationState = new AnimationState();

	public ChieftainCrab(EntityType<? extends ChieftainCrab> type, Level level) {
		super(type, level);
		this.setAirSupply(300);
	}

	public static @NotNull AttributeSupplier.Builder createAttributes() {
		return (
			Mob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 25D)
				.add(Attributes.MOVEMENT_SPEED, 0.3D)
				.add(Attributes.ATTACK_DAMAGE, 2D)
				.add(Attributes.STEP_HEIGHT, 1.15D)
		);
	}

	public static boolean checkCrabSpawnRules(EntityType<ChieftainCrab> crab, ServerLevelAccessor level, EntitySpawnReason type, BlockPos pos, RandomSource rand) {
		return level.getBlockState(pos.below()).is(CRBlockTags.CRAB_SPAWNABLE_ON);
	}

	@Override
	protected @NotNull PathNavigation createNavigation(@NotNull Level pLevel) {
		return new CrabPathNavigation(this, pLevel);
	}

	protected void registerGoals() {
		this.goalSelector.addGoal(0, new FloatGoal(this));
		this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2D, true));
		this.goalSelector.addGoal(1, new RandomLookAroundGoal(this));
		this.goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
		this.goalSelector.addGoal(3, new RandomStrollGoal(this, 1D));
		this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 6F));
		this.goalSelector.addGoal(5, new AvoidEntityGoal<>(this, Player.class, 6F, 1.5D, 2D));
		this.goalSelector.addGoal(6, new RandomSwimmingGoal(this, 0.75D, 50));
		this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
	}


	@Override
	protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(FROM_BUCKET, false);
	}

	@Override
	public boolean requiresCustomPersistence() {
		return super.requiresCustomPersistence() || this.fromBucket();
	}

	@Override
	public boolean removeWhenFarAway(double pDistanceToClosestPlayer) {
		return !this.fromBucket() && !this.hasCustomName();
	}

	@Override
	public @NotNull InteractionResult mobInteract(@NotNull Player pPlayer, @NotNull InteractionHand pHand) {
		return Bucketable.bucketMobPickup(pPlayer, pHand, this).orElse(super.mobInteract(pPlayer, pHand));
	}

	@Override
	protected void addAdditionalSaveData(@NotNull ValueOutput output) {
		super.addAdditionalSaveData(output);
		output.putBoolean("FromBucket", this.fromBucket());
		this.addPersistentAngerSaveData(output);
	}

	@Override
	protected void readAdditionalSaveData(@NotNull ValueInput input) {
		super.readAdditionalSaveData(input);
		this.setFromBucket(input.getBooleanOr("FromBucket", false));
		this.readPersistentAngerSaveData(this.level(), input);
	}

	@Override
	public void saveToBucketTag(ItemStack bucket) {
		Bucketable.saveDefaultDataToBucketTag(this, bucket);
		net.minecraft.world.item.component.CustomData.update(net.minecraft.core.component.DataComponents.BUCKET_ENTITY_DATA, bucket, nbt ->
			nbt.putFloat("Health", this.getHealth()));
	}

	@Override
	public void loadFromBucketTag(CompoundTag nbt) {
		Bucketable.loadDefaultDataFromBucketTag(this, nbt);
	}

	@Override
	public boolean fromBucket() {
		return this.entityData.get(FROM_BUCKET);
	}

	@Override
	public void setFromBucket(boolean fromBucket) {
		this.entityData.set(FROM_BUCKET, fromBucket);
	}

	@Override
	public @NotNull ItemStack getBucketItemStack() {
		return CRItems.CHIEFTAIN_CRAB_BUCKET.get().getDefaultInstance();
	}

	@Override
	public @NotNull SoundEvent getPickupSound() {
		return SoundEvents.BUCKET_FILL_AXOLOTL;
	}

	private boolean isMoving() {
		return this.getDeltaMovement().horizontalDistanceSqr() > 5E-2D;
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
			if (this.isMoving()) {
				this.idleAnimationState.stop();
				this.movingAnimationState.startIfStopped(this.tickCount);
			} else {
				this.movingAnimationState.stop();
				this.idleAnimationState.startIfStopped(this.tickCount);
			}
		} else {
			this.updatePersistentAnger((ServerLevel) this.level(), true);
		}
	}

	@Override
	public @NotNull SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor worldIn, @NotNull DifficultyInstance difficultyIn, @NotNull EntitySpawnReason reason, @Nullable SpawnGroupData spawnDataIn) {
		return super.finalizeSpawn(worldIn, difficultyIn, reason, spawnDataIn);
	}

	@Override
	public boolean isFood(ItemStack stack) {
		return stack.is(CRItemTags.CHIEFTAIN_CRAB_FOOD);
	}

	@Override
	public @Nullable AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob other) {
		return CREntities.CHIEFTAIN_CRAB.get().create(level, EntitySpawnReason.BREEDING);
	}

	@Override
	protected @NotNull EntityDimensions getDefaultDimensions(@NotNull Pose pose) {
		EntityDimensions dimensions = super.getDefaultDimensions(pose);
		return dimensions.withEyeHeight(dimensions.height() * 0.75F);
	}

	@Override
	public float getWaterSlowDown() {
		return 0.9F;
	}

	@Override
	public boolean canDrownInFluidType(FluidType type) {
		return type != NeoForgeMod.WATER_TYPE.value();
	}

	@Override
	protected SoundEvent getHurtSound(@NotNull DamageSource damageSource) {
		return SoundEvents.TROPICAL_FISH_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return SoundEvents.TROPICAL_FISH_DEATH;
	}

	@Override
	protected void playStepSound(@NotNull BlockPos pPos, @NotNull BlockState pBlock) {
		this.playSound(SoundEvents.SPIDER_STEP, 0.15F, 1F);
	}

	@Override
	public long getPersistentAngerEndTime() {
		return this.persistentAngerEndTime;
	}

	@Override
	public void setPersistentAngerEndTime(long endTime) {
		this.persistentAngerEndTime = endTime;
	}

	@Override
	public @Nullable EntityReference<LivingEntity> getPersistentAngerTarget() {
		return this.persistentAngerTarget;
	}

	@Override
	public void setPersistentAngerTarget(@Nullable EntityReference<LivingEntity> target) {
		this.persistentAngerTarget = target;
	}

	@Override
	public void startPersistentAngerTimer() {
		this.setTimeToRemainAngry(PERSISTENT_ANGER_TIME.sample(this.getRandom()));
	}
}
