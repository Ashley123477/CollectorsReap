package net.brdle.collectorsreap.data.pack;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class CRRegistries {
	public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
		.add(Registries.CONFIGURED_FEATURE, CRConfiguredFeatures::bootstrap)
		.add(Registries.TRIM_MATERIAL, CRTrimMaterials::bootstrap);
}
