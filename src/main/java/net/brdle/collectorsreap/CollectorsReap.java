package net.brdle.collectorsreap;

import com.teamabnormals.blueprint.core.util.registry.RegistryHelper;
import net.brdle.collectorsreap.common.config.CRConfig;
import net.brdle.collectorsreap.common.item.CRItemSubRegistryHelper;
import net.brdle.collectorsreap.proxy.ClientProxy;
import net.brdle.collectorsreap.proxy.CommonProxy;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;

@Mod(CollectorsReap.MODID)
public class CollectorsReap {
	public static final String MODID = "collectorsreap";
	public static final RegistryHelper REGISTRY_HELPER = RegistryHelper.create(MODID, helper -> {
		helper.putSubHelper(Registries.ITEM, new CRItemSubRegistryHelper(helper));
	});
	public static CommonProxy proxy;

	public CollectorsReap(IEventBus modBus, ModContainer container) {
		REGISTRY_HELPER.register(modBus);

		proxy = FMLEnvironment.dist == Dist.CLIENT ? new ClientProxy() : new CommonProxy();
		proxy.start(modBus);

		container.registerConfig(ModConfig.Type.COMMON, CRConfig.COMMON);
	}
}