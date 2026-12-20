package net.brdle.collectorsreap.common.entity;

import net.brdle.collectorsreap.CollectorsReap;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.brdle.collectorsreap.common.item.CRItems;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class CREntities {
	public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, CollectorsReap.MODID);

	public static final DeferredHolder<net.minecraft.world.entity.EntityType<?>, EntityType<TigerPrawn>> TIGER_PRAWN = ENTITIES.register("tiger_prawn",
		() -> EntityType.Builder.of(TigerPrawn::new, MobCategory.WATER_AMBIENT)
			.sized(0.7F, 0.35F)
			.clientTrackingRange(4)
			.build(key("tiger_prawn")));
	public static final DeferredHolder<net.minecraft.world.entity.EntityType<?>, EntityType<Urchin>> URCHIN = ENTITIES.register("urchin",
		() -> EntityType.Builder.of(Urchin::new, MobCategory.WATER_AMBIENT)
			.sized(0.5F, 0.4F)
			.clientTrackingRange(4)
			.build(key("urchin")));
	public static final DeferredHolder<net.minecraft.world.entity.EntityType<?>, EntityType<PlatinumBass>> PLATINUM_BASS = ENTITIES.register("platinum_bass",
		() -> EntityType.Builder.of(PlatinumBass::new, MobCategory.WATER_AMBIENT)
			.sized(1F, 0.6F)
			.clientTrackingRange(4)
			.build(key("platinum_bass")));
	public static final DeferredHolder<net.minecraft.world.entity.EntityType<?>, EntityType<Clam>> CLAM = ENTITIES.register("clam",
		() -> EntityType.Builder.of(Clam::new, MobCategory.WATER_AMBIENT)
			.sized(0.6F, 0.5F)
			.clientTrackingRange(8)
			.build(key("clam")));
	public static final DeferredHolder<net.minecraft.world.entity.EntityType<?>, EntityType<ChieftainCrab>> CHIEFTAIN_CRAB = ENTITIES.register("chieftain_crab",
	 	() -> EntityType.Builder.of(ChieftainCrab::new, MobCategory.WATER_AMBIENT)
			.sized(0.7F, 0.65F)
			.clientTrackingRange(10)
			.build(key("chieftain_crab")));
	public static final DeferredHolder<net.minecraft.world.entity.EntityType<?>, EntityType<UrchinDart>> URCHIN_DART = ENTITIES.register("urchin_dart",
		() -> EntityType.Builder.<UrchinDart>of(UrchinDart::new, MobCategory.MISC)
			.noLootTable()
			.sized(0.5F, 0.5F)
			.clientTrackingRange(4)
			.updateInterval(20)
			.build(key("urchin_dart")));
	public static final DeferredHolder<net.minecraft.world.entity.EntityType<?>, EntityType<ThrownShimmeringPearl>> SHIMMERING_PEARL = ENTITIES.register("shimmering_pearl",
		() -> EntityType.Builder.<ThrownShimmeringPearl>of(ThrownShimmeringPearl::new, MobCategory.MISC)
			.noLootTable()
			.sized(0.25F, 0.25F)
			.clientTrackingRange(4)
			.updateInterval(10)
			.build(key("shimmering_pearl")));

	public static final DeferredHolder<EntityType<?>, EntityType<Boat>> LUCUMA_BOAT = ENTITIES.register("lucuma_boat",
		() -> EntityType.Builder.<Boat>of((type, level) -> new Boat(type, level, CRItems.LUCUMA_BOAT), MobCategory.MISC)
			.noLootTable()
			.sized(1.375F, 0.5625F)
			.eyeHeight(0.5625F)
			.clientTrackingRange(10)
			.build(key("lucuma_boat")));
	public static final DeferredHolder<EntityType<?>, EntityType<ChestBoat>> LUCUMA_CHEST_BOAT = ENTITIES.register("lucuma_chest_boat",
		() -> EntityType.Builder.<ChestBoat>of((type, level) -> new ChestBoat(type, level, CRItems.LUCUMA_CHEST_BOAT), MobCategory.MISC)
			.noLootTable()
			.sized(1.375F, 0.5625F)
			.eyeHeight(0.5625F)
			.clientTrackingRange(10)
			.build(key("lucuma_chest_boat")));

	private static ResourceKey<EntityType<?>> key(String name) {
		return ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(CollectorsReap.MODID, name));
	}

	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(TIGER_PRAWN.get(), TigerPrawn.createAttributes().build());
		event.put(URCHIN.get(), Urchin.createAttributes().build());
		event.put(PLATINUM_BASS.get(), PlatinumBass.createAttributes().build());
		event.put(CLAM.get(), Clam.createAttributes().build());
		event.put(CHIEFTAIN_CRAB.get(), ChieftainCrab.createAttributes().build());
	}

	public static void registerEntitySpawnPlacements(RegisterSpawnPlacementsEvent event) {
		event.register(PLATINUM_BASS.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PlatinumBass::checkSurfaceWaterAnimalSpawnRules, RegisterSpawnPlacementsEvent.Operation.AND);
		event.register(TIGER_PRAWN.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, TigerPrawn::checkSurfaceWaterAnimalSpawnRules, RegisterSpawnPlacementsEvent.Operation.AND);
		event.register(URCHIN.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Urchin::checkWaterGroundSpawnRules, RegisterSpawnPlacementsEvent.Operation.AND);
		event.register(CLAM.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Clam::checkWaterGroundSpawnRules, RegisterSpawnPlacementsEvent.Operation.AND);
		event.register(CHIEFTAIN_CRAB.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.WORLD_SURFACE, ChieftainCrab::checkCrabSpawnRules, RegisterSpawnPlacementsEvent.Operation.AND);
	}

	public static void create(IEventBus bus) {
		ENTITIES.register(bus);
		bus.addListener(CREntities::registerAttributes);
		bus.addListener(CREntities::registerEntitySpawnPlacements);
	}
}