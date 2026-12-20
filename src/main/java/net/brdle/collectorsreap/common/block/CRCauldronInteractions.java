package net.brdle.collectorsreap.common.block;


import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.common.item.CRItems;
import net.minecraft.core.cauldron.CauldronInteraction;

public class CRCauldronInteractions {
	public static final CauldronInteraction.Dispatcher LIME_MILKSHAKE = new CauldronInteraction.Dispatcher();
	public static final CauldronInteraction.Dispatcher POMEGRANATE_MILKSHAKE = new CauldronInteraction.Dispatcher();
	public static final CauldronInteraction.Dispatcher PINK_DRAGON_FRUIT_MILKSHAKE = new CauldronInteraction.Dispatcher();
	public static final CauldronInteraction.Dispatcher LUCUMA_MILKSHAKE = new CauldronInteraction.Dispatcher();

	public static void registerDispatchers(net.neoforged.neoforge.event.RegisterCauldronInteractionEvent.Dispatcher event) {
		event.register(Util.cr("lime_milkshake"), LIME_MILKSHAKE);
		event.register(Util.cr("pomegranate_milkshake"), POMEGRANATE_MILKSHAKE);
		event.register(Util.cr("pink_dragon_fruit_milkshake"), PINK_DRAGON_FRUIT_MILKSHAKE);
		event.register(Util.cr("lucuma_milkshake"), LUCUMA_MILKSHAKE);
	}

	public static void registerCauldronInteractions() {
		// TODO: NeapolitanCauldronCompat.register() once Neapolitan is on 26.1
	}
}