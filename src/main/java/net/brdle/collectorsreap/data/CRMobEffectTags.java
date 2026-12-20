package net.brdle.collectorsreap.data;

import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;
import org.jetbrains.annotations.NotNull;

public class CRMobEffectTags {
	public static final TagKey<MobEffect> UNOBTAINABLE_FROM_PANETTONE = mobEffectTag("unobtainable_from_panettone");

	private static TagKey<MobEffect> mobEffectTag(@NotNull String name) {
		return TagKey.create(Registries.MOB_EFFECT, Util.rl(CollectorsReap.MODID, name));
	}
}