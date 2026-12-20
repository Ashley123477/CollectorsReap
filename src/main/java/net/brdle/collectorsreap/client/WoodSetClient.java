package net.brdle.collectorsreap.client;

import net.brdle.collectorsreap.client.renderer.WoodenChestRenderer;
import net.brdle.collectorsreap.common.block.CRBlocks;
import net.brdle.collectorsreap.common.block.entity.CRBlockEntities;
import net.brdle.collectorsreap.common.entity.CREntities;
import net.brdle.collectorsreap.Util;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public final class WoodSetClient {
	public static final ModelLayerLocation LUCUMA_BOAT_LAYER = new ModelLayerLocation(Util.cr("boat/lucuma"), "main");
	public static final ModelLayerLocation LUCUMA_CHEST_BOAT_LAYER = new ModelLayerLocation(Util.cr("chest_boat/lucuma"), "main");

	private WoodSetClient() {}

	public static void register(IEventBus modBus) {
		modBus.addListener(WoodSetClient::clientSetup);
		modBus.addListener(WoodSetClient::registerLayers);
		modBus.addListener(WoodSetClient::registerRenderers);
	}

	private static void clientSetup(FMLClientSetupEvent event) {
		event.enqueueWork(() -> Sheets.addWoodType(CRBlocks.Properties.LUCUMA_WOOD_TYPE));
	}

	private static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(LUCUMA_BOAT_LAYER, BoatModel::createBoatModel);
		event.registerLayerDefinition(LUCUMA_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
	}

	private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(CREntities.LUCUMA_BOAT.get(), context -> new BoatRenderer(context, LUCUMA_BOAT_LAYER));
		event.registerEntityRenderer(CREntities.LUCUMA_CHEST_BOAT.get(), context -> new BoatRenderer(context, LUCUMA_CHEST_BOAT_LAYER));
		event.registerBlockEntityRenderer(CRBlockEntities.CHEST.get(), WoodenChestRenderer::new);
		event.registerBlockEntityRenderer(CRBlockEntities.TRAPPED_CHEST.get(), WoodenChestRenderer::new);
	}
}
