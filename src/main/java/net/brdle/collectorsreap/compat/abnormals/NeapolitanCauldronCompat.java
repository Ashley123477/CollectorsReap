package net.brdle.collectorsreap.compat.abnormals;

import com.teamabnormals.neapolitan.core.other.NeapolitanCauldronInteractions;
import net.brdle.collectorsreap.common.block.CRBlocks;
import net.brdle.collectorsreap.common.item.CRItems;

import static net.brdle.collectorsreap.common.block.CRCauldronInteractions.*;

public class NeapolitanCauldronCompat {
	public static void register() {
		NeapolitanCauldronInteractions.addMilkshakeInteractions(CRItems.LIME_MILKSHAKE.get(), CRBlocks.LIME_MILKSHAKE_CAULDRON.get(), CRItems.LIME_ICE_CREAM.get(), LIME_MILKSHAKE.map());
		NeapolitanCauldronInteractions.addMilkshakeInteractions(CRItems.POMEGRANATE_MILKSHAKE.get(), CRBlocks.POMEGRANATE_MILKSHAKE_CAULDRON.get(), CRItems.POMEGRANATE_ICE_CREAM.get(), POMEGRANATE_MILKSHAKE.map());
		NeapolitanCauldronInteractions.addMilkshakeInteractions(CRItems.PINK_DRAGON_FRUIT_MILKSHAKE.get(), CRBlocks.PINK_DRAGON_FRUIT_MILKSHAKE_CAULDRON.get(), CRItems.PINK_DRAGON_FRUIT_ICE_CREAM.get(), PINK_DRAGON_FRUIT_MILKSHAKE.map());
		NeapolitanCauldronInteractions.addMilkshakeInteractions(CRItems.LUCUMA_MILKSHAKE.get(), CRBlocks.LUCUMA_MILKSHAKE_CAULDRON.get(), CRItems.LUCUMA_ICE_CREAM.get(), LUCUMA_MILKSHAKE.map());
	}
}
