package net.brdle.collectorsreap.common.entity;

import net.brdle.collectorsreap.common.event.CRSoundEvents;
import net.brdle.collectorsreap.common.item.CRItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.portal.TeleportTransition;
import net.neoforged.neoforge.event.EventHooks;
import org.jetbrains.annotations.NotNull;
import javax.annotation.Nullable;

public class ThrownShimmeringPearl extends ThrowableItemProjectile {
	// Projectile#hasBeenShot is private now
	private boolean shotEventSent = false;

	public ThrownShimmeringPearl(EntityType<? extends ThrownShimmeringPearl> type, Level level) {
		super(type, level);
	}

	public ThrownShimmeringPearl(Level level, LivingEntity shooter, ItemStack stack) {
		super(CREntities.SHIMMERING_PEARL.get(), shooter, level, stack);
	}

	@Override
	public @NotNull Item getDefaultItem() {
		return CRItems.SHIMMERING_PEARL.get();
	}

	@Override
	public void onHitEntity(@NotNull EntityHitResult result) {
		super.onHitEntity(result);
		result.getEntity().hurt(this.damageSources().thrown(this, this.getOwner()), 1F);
		// onHit does the teleport
	}

	private void teleport(Entity entity, double X, double Y, double Z) {
		entity.teleportTo(X, Y, Z);
		entity.resetFallDistance();
		if (entity instanceof LivingEntity living) {
			living.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 100, 2));
			if (entity.isInWater()) {
				living.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 60, 0));
			}
		}
	}

	@Override
	public void onHit(@NotNull HitResult result) {
		super.onHit(result);
		for (int i = 0; i < 32; ++i) {
			this.level().addParticle(ParticleTypes.BUBBLE_POP, this.getX(), this.getY() + this.random.nextDouble() * 2, this.getZ(), this.random.nextGaussian(), 0, this.random.nextGaussian());
		}
		if (!this.level().isClientSide() && !this.isRemoved()) {
			Entity entity = this.getOwner();
			if (entity instanceof ServerPlayer server) {
				if (server.connection.isAcceptingMessages() && server.level() == this.level() && !server.isSleeping()) {
					if (server.isPassenger()) {
						server.dismountTo(this.getX(), this.getY(), this.getZ());
					}
					this.teleport(entity, this.getX(), this.getY(), this.getZ());
				}
			} else if (entity != null) {
				this.teleport(entity, this.getX(), this.getY(), this.getZ());
			}
			this.level().playSound(null, this.getX(), this.getY(), this.getZ(), CRSoundEvents.SHIMMERING_PEARL_BREAK.get(), SoundSource.NEUTRAL, 0.5F, 0.4F / (this.level().getRandom().nextFloat() * 0.4F + 0.8F));
			this.discard();
		}
	}

	@Override
	public void tick() {
		Entity entity = this.getOwner();
		if (entity instanceof Player && !entity.isAlive()) {
			this.discard();
		} else {
			// Projectile
			if (!this.shotEventSent) {
				this.gameEvent(GameEvent.PROJECTILE_SHOOT, this.getOwner());
				this.shotEventSent = true;
			}
			this.checkLeftOwner();

			// Entity
			this.baseTick();

			// ThrowableProjectile
			HitResult hitresult = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
			if (hitresult.getType() != HitResult.Type.MISS && !EventHooks.onProjectileImpact(this, hitresult)) {
				this.onHit(hitresult);
			}
			this.applyEffectsFromBlocks();
			Vec3 vec3 = this.getDeltaMovement();
			double d2 = this.getX() + vec3.x;
			double d0 = this.getY() + vec3.y;
			double d1 = this.getZ() + vec3.z;
			this.updateRotation();
			if (this.isInWater()) {
				this.level().addParticle(ParticleTypes.BUBBLE, d2 - vec3.x * 0.25, d0 - vec3.y * 0.25, d1 - vec3.z * 0.25, vec3.x, vec3.y, vec3.z);
			}
			if (!this.isNoGravity()) {
				Vec3 vec31 = this.getDeltaMovement();
				this.setDeltaMovement(vec31.x, vec31.y - (double) this.getGravity(), vec31.z);
			}
			this.setPos(d2, d0, d1);
		}
	}

	@Override
	@Nullable
	public Entity teleport(@NotNull TeleportTransition transition) {
		Entity entity = this.getOwner();
		if (entity != null && entity.level().dimension() != transition.newLevel().dimension()) {
			this.setOwner((Entity) null);
		}
		return super.teleport(transition);
	}

	@Override
	public boolean fireImmune() {
		return false;
	}

	@Override
	public boolean dismountsUnderwater() {
		return false;
	}
}