package net.brdle.collectorsreap.data.pack;

import net.brdle.collectorsreap.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.trim.MaterialAssetGroup;
import net.minecraft.world.item.equipment.trim.TrimMaterial;

public class CRTrimMaterials {
	public static final ResourceKey<TrimMaterial> PEARL = registerKey("pearl");

	public static void bootstrap(final BootstrapContext<TrimMaterial> context) {
		register(context, PEARL, Style.EMPTY.withColor(15715308));
	}

	private static ResourceKey<TrimMaterial> registerKey(final String name) {
		return ResourceKey.create(Registries.TRIM_MATERIAL, Util.cr(name));
	}

	private static void register(BootstrapContext<TrimMaterial> context, ResourceKey<TrimMaterial> key, Style style) {
		final Identifier id = key.identifier();
		context.register(key, new TrimMaterial(
			MaterialAssetGroup.create(id.getNamespace() + "_" + id.getPath()),
			Component.translatable(net.minecraft.util.Util.makeDescriptionId("trim_material", id)).withStyle(style)
		));
	}
}
