package net.brdle.collectorsreap.data.gen;

import net.brdle.collectorsreap.CollectorsReap;
import net.brdle.collectorsreap.data.pack.CRRegistries;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import java.util.Set;

public class Generators {

	@SubscribeEvent
	public void gatherData(GatherDataEvent.Client e) {
		e.createDatapackRegistryObjects(CRRegistries.BUILDER, Set.of("minecraft", CollectorsReap.MODID));

		e.createBlockAndItemTags(CRBlockTagProvider::new, CRItemTagProvider::new);
		e.createProvider(CREntityTagProvider::new);
		e.createProvider(CRMobEffectTagProvider::new);
		e.createProvider(CRBiomeTagProvider::new);
		e.createProvider(CRTrimMaterialTagProvider::new);
		e.createProvider(CRRecipeProvider.Runner::new);
		e.createProvider(CRLootTableProvider::new);
		e.createProvider(CRLootModifierProvider::new);

		e.createProvider(CRBlockModelProvider::new);
		e.createProvider(CRItemModelProvider::new);
		e.createProvider(CRLanguageProvider::new);
	}
}
