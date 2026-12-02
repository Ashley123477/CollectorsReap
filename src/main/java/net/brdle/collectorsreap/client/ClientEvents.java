package net.brdle.collectorsreap.client;

import com.teamabnormals.blueprint.core.util.DataUtil;
import net.brdle.collectorsreap.Util;
import net.brdle.collectorsreap.client.model.*;
import net.brdle.collectorsreap.client.particle.AcidParticle;
import net.brdle.collectorsreap.client.particle.ShockwaveParticle;
import net.brdle.collectorsreap.client.particle.SurgeParticle;
import net.brdle.collectorsreap.client.renderer.*;
import net.brdle.collectorsreap.common.CRParticleTypes;
import net.brdle.collectorsreap.common.fluid.CRFluids;
import net.brdle.collectorsreap.common.fluid.CreamCheeseFluidType;
import net.brdle.collectorsreap.common.fluid.DrinkFluidType;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.brdle.collectorsreap.common.block.CRBlocks;
import net.brdle.collectorsreap.common.entity.CREntities;
import net.brdle.collectorsreap.common.item.CRItems;
import net.brdle.collectorsreap.common.item.StrawBrushItem;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ClientEvents {
	@SubscribeEvent
	public void registerFluidExtensions(RegisterClientExtensionsEvent event) {
		CRFluids.TYPES.getEntries().forEach(entry -> {
			boolean cheese = entry.get() instanceof CreamCheeseFluidType;
			int tint = entry.get() instanceof DrinkFluidType drink ? drink.getTintColor() : 0xFFFFFFFF;
			event.registerFluidType(new IClientFluidTypeExtensions() {
				@Override public ResourceLocation getStillTexture() {
					return cheese ? CreamCheeseFluidType.CREAM_CHEESE_STILL_TEXTURE : DrinkFluidType.FLUID_STILL_TEXTURE;
				}
				@Override public ResourceLocation getFlowingTexture() {
					return cheese ? CreamCheeseFluidType.CREAM_CHEESE_FLOWING_TEXTURE : DrinkFluidType.FLUID_FLOWING_TEXTURE;
				}
				@Override public int getTintColor() { return tint; }
			}, entry.get());
		});
	}
	private static final List<DeferredHolder<Block, Block>> FOLIAGE_COLOR_BLOCKS = Arrays.asList(CRBlocks.LUCUMA_LEAVES, CRBlocks.LUCUMA_LEAF_PILE);
	private static final List<DeferredHolder<Block, Block>> GRASS_COLOR_BLOCKS = Collections.emptyList();

	@SubscribeEvent
	public void setupClient(FMLClientSetupEvent e){
		e.enqueueWork(() -> {
			ItemProperties.register(
				CRItems.STRAW_BRUSH.get(),
				Util.cr("pollinated"),
				(stack, level, entity, seed) ->
					StrawBrushItem.isPollinated(stack) ? 1.0F : 0.0F
			);
		});
	}

	@SubscribeEvent
	public void registerBlockColors(RegisterColorHandlersEvent.Block e) {
		if (!FOLIAGE_COLOR_BLOCKS.isEmpty()) {
			e.register( (state, tint, pos, u) -> pos != null && tint != null ? BiomeColors.getAverageFoliageColor(tint, pos) : FoliageColor.getDefaultColor(), FOLIAGE_COLOR_BLOCKS.stream().map(DeferredHolder::get).toArray(Block[]::new));
		}
		if (!GRASS_COLOR_BLOCKS.isEmpty()) {
			e.register( (state, tint, pos, u) -> pos != null && tint != null ? BiomeColors.getAverageGrassColor(tint, pos) : GrassColor.getDefaultColor(), GRASS_COLOR_BLOCKS.stream().map(DeferredHolder::get).toArray(Block[]::new));
		}
	}

	@SubscribeEvent
	public void registerItemColors(RegisterColorHandlersEvent.Item event) {
		if (!FOLIAGE_COLOR_BLOCKS.isEmpty()) {
			event.register( (stack, c) -> event.getBlockColors().getColor(((BlockItem) stack.getItem()).getBlock().defaultBlockState(), null, null, c), FOLIAGE_COLOR_BLOCKS.stream().map(DeferredHolder::get).toArray(Block[]::new));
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
