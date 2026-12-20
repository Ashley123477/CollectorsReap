package net.brdle.collectorsreap.client;

import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.client.model.*;
import net.brdle.collectorsreap.client.particle.AcidParticle;
import net.brdle.collectorsreap.client.particle.ShockwaveParticle;
import net.brdle.collectorsreap.client.particle.SurgeParticle;
import net.brdle.collectorsreap.client.renderer.*;
import net.brdle.collectorsreap.common.CRParticleTypes;
import net.brdle.collectorsreap.common.block.CRBlocks;
import net.brdle.collectorsreap.common.entity.CREntities;
import net.brdle.collectorsreap.common.fluid.CRFluids;
import net.brdle.collectorsreap.common.fluid.CreamCheeseFluidType;
import net.brdle.collectorsreap.common.fluid.DrinkFluidType;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterConditionalItemModelPropertyEvent;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.fluid.FluidTintSources;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ClientEvents {
	private static final List<DeferredHolder<Block, Block>> FOLIAGE_COLOR_BLOCKS = Arrays.asList(CRBlocks.LUCUMA_LEAVES, CRBlocks.LUCUMA_LEAF_PILE);
	private static final List<DeferredHolder<Block, Block>> GRASS_COLOR_BLOCKS = Collections.emptyList();

	@SubscribeEvent
	public void registerFluidModels(RegisterFluidModelsEvent event) {
		CRFluids.FLUIDS.getEntries().forEach(entry -> {
			Fluid fluid = entry.get();
			FluidType type = fluid.getFluidType();
			FluidModel.Unbaked model;
			if (type instanceof CreamCheeseFluidType) {
				model = new FluidModel.Unbaked(new Material(CreamCheeseFluidType.CREAM_CHEESE_STILL_TEXTURE), new Material(CreamCheeseFluidType.CREAM_CHEESE_FLOWING_TEXTURE), null, FluidTintSources.constant(0xFFFFFFFF));
			} else {
				int tint = type instanceof DrinkFluidType drink ? drink.getTintColor() : 0xFFFFFFFF;
				model = new FluidModel.Unbaked(new Material(DrinkFluidType.FLUID_STILL_TEXTURE), new Material(DrinkFluidType.FLUID_FLOWING_TEXTURE), null, FluidTintSources.constant(tint));
			}
			event.register(model, fluid);
		});
	}

	@SubscribeEvent
	public void registerItemModelProperties(RegisterConditionalItemModelPropertyEvent event) {
		event.register(Util.cr("pollinated"), PollinatedProperty.MAP_CODEC);
	}

	@SubscribeEvent
	public void registerBlockColors(RegisterColorHandlersEvent.BlockTintSources e) {
		if (!FOLIAGE_COLOR_BLOCKS.isEmpty()) {
			e.register(List.of(BlockTintSources.foliage()), FOLIAGE_COLOR_BLOCKS.stream().map(DeferredHolder::get).toArray(Block[]::new));
		}
		if (!GRASS_COLOR_BLOCKS.isEmpty()) {
			e.register(List.of(BlockTintSources.grass()), GRASS_COLOR_BLOCKS.stream().map(DeferredHolder::get).toArray(Block[]::new));
		}
	}

	@SubscribeEvent
	public void registerLayerDefinition(EntityRenderersEvent.RegisterLayerDefinitions e) {
		e.registerLayerDefinition(TigerPrawnRenderer.LAYER_LOCATION, TigerPrawnModel::createBodyLayer);
		e.registerLayerDefinition(UrchinRenderer.LAYER_LOCATION, UrchinModel::createBodyLayer);
		e.registerLayerDefinition(PlatinumBassRenderer.LAYER_LOCATION, PlatinumBassModel::createBodyLayer);
		e.registerLayerDefinition(ChieftainCrabRenderer.LAYER_LOCATION, ChieftainCrabModel::createBodyLayer);
		e.registerLayerDefinition(ClamRenderer.LAYER_LOCATION, ClamModel::createBodyLayer);
	}


	@SubscribeEvent
	public void registerEntityRenders(EntityRenderersEvent.RegisterRenderers e) {
		e.registerEntityRenderer(CREntities.TIGER_PRAWN.get(), TigerPrawnRenderer::new);
		e.registerEntityRenderer(CREntities.URCHIN.get(), UrchinRenderer::new);
		e.registerEntityRenderer(CREntities.PLATINUM_BASS.get(), PlatinumBassRenderer::new);
		e.registerEntityRenderer(CREntities.CHIEFTAIN_CRAB.get(), ChieftainCrabRenderer::new);
		e.registerEntityRenderer(CREntities.CLAM.get(), ClamRenderer::new);
		e.registerEntityRenderer(CREntities.URCHIN_DART.get(), UrchinDartRenderer::new);
		e.registerEntityRenderer(CREntities.SHIMMERING_PEARL.get(), ThrownItemRenderer::new);
	}

	@SubscribeEvent
	public void registerParticles(RegisterParticleProvidersEvent e) {
		e.registerSpriteSet(CRParticleTypes.ACID.get(), AcidParticle.Provider::new);
		e.registerSpriteSet(CRParticleTypes.SHOCKWAVE.get(), ShockwaveParticle.Provider::new);
		e.registerSpriteSet(CRParticleTypes.SURGE.get(), SurgeParticle.Provider::new);
	}
}
