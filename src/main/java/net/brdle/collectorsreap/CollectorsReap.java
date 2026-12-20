package net.brdle.collectorsreap;

import net.brdle.collectorsreap.common.config.CRConfig;
import net.brdle.collectorsreap.common.block.entity.CRBlockEntities;
import net.brdle.collectorsreap.common.registry.CRRegistries;
import net.brdle.collectorsreap.proxy.ClientProxy;
import net.brdle.collectorsreap.proxy.CommonProxy;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(CollectorsReap.MODID)
public class CollectorsReap {
	public static final String MODID = "collectorsreap";
	public static CommonProxy proxy;

	public CollectorsReap(IEventBus modBus, ModContainer container) {
		CRRegistries.register(modBus);
		CRBlockEntities.register(modBus);

		proxy = FMLEnvironment.getDist() == Dist.CLIENT ? new ClientProxy() : new CommonProxy();
		proxy.start(modBus);

		container.registerConfig(ModConfig.Type.COMMON, CRConfig.COMMON);
	}
}