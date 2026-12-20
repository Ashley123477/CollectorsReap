package net.brdle.collectorsreap.common.item;

import net.brdle.collectorsreap.common.event.CRSoundEvents;
import net.brdle.collectorsreap.common.entity.UrchinDart;
import net.brdle.collectorsreap.data.CRItemTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class UrchinDartItem extends Item {
	public UrchinDartItem(Properties properties) {
		super(properties);
	}

	@Override
	public @NotNull InteractionResult use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
		if (hand == InteractionHand.MAIN_HAND) {
			player.startUsingItem(hand);
			return InteractionResult.CONSUME;
		}
		return super.use(level, player, hand);
	}

	@Override
	public @NotNull ItemUseAnimation getUseAnimation(@NotNull ItemStack stack) {
		return ItemUseAnimation.TRIDENT;
	}

	@Override
	public int getUseDuration(@NotNull ItemStack stack, net.minecraft.world.entity.LivingEntity entity) {
		return 36000;
	}

	@Override
	public boolean releaseUsing(@NotNull ItemStack stack, @NotNull Level level, @NotNull LivingEntity entity, int timeLeft) {
		if (entity instanceof Player player) {
			if (this.getUseDuration(stack, entity) - timeLeft >= 10) {
				player.getCooldowns().addCooldown(stack, 20);
				if (!level.isClientSide()) {
					boolean holdingShooter = player.getItemInHand(InteractionHand.OFF_HAND).is(CRItemTags.DART_SHOOTERS);
					float velocity = holdingShooter ? 3F : 2F;
					float inaccuracy = holdingShooter ? 1.1F : 1.5F;
					UrchinDart dart = new UrchinDart(player, level);
					dart.shootFromRotation(
						player,
						player.getXRot(),
						player.getYRot(),
						0F,
						velocity,
						inaccuracy
					);
					level.addFreshEntity(dart);
				}
				level.playSound(null, player.getX(), player.getY(), player.getZ(), CRSoundEvents.URCHIN_DART_THROW.get(), SoundSource.NEUTRAL, 0.5F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));
				player.awardStat(Stats.ITEM_USED.get(this));
				if (!player.getAbilities().instabuild) {
					stack.shrink(1);
				}
				return true;
			}
		}
		return false;
	}
}