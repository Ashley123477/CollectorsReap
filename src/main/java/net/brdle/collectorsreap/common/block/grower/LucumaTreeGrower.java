package net.brdle.collectorsreap.common.block.grower;
import net.brdle.collectorsreap.data.pack.CRConfiguredFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;
import java.util.Optional;
public final class LucumaTreeGrower {
 public static final TreeGrower INSTANCE = new TreeGrower("collectorsreap:lucuma", Optional.empty(), Optional.of(CRConfiguredFeatures.LUCUMA), Optional.of(CRConfiguredFeatures.LUCUMA_BEES));
}
