package net.brdle.collectorsreap.common.block.entity;

import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.chunk.storage.SerializableChunkData;
import net.neoforged.neoforge.event.level.ChunkDataEvent;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

// Old Blueprint signs have their text as JSON strings and the vanilla fixer only knows vanilla signs,
// so without this the text shows up with quotes around it
public final class LegacySignText {
	private LegacySignText() {}

	static void onChunkLoad(ChunkDataEvent.Load event) {
		SerializableChunkData data = event.getData();
		MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
		if (data == null || server == null) {
			return;
		}
		HolderLookup.Provider registries = server.registryAccess();
		for (CompoundTag blockEntity : data.blockEntities()) {
			String id = blockEntity.getStringOr("id", "");
			if (id.equals("blueprint:sign") || id.equals("blueprint:hanging_sign")) {
				fixSide(blockEntity, "front_text", registries);
				fixSide(blockEntity, "back_text", registries);
				blockEntity.putString("id", id.equals("blueprint:sign") ? "minecraft:sign" : "minecraft:hanging_sign");
			}
		}
	}

	private static void fixSide(CompoundTag blockEntity, String key, HolderLookup.Provider registries) {
		blockEntity.getCompound(key).ifPresent(side -> {
			fixLines(side, "messages", registries);
			fixLines(side, "filtered_messages", registries);
		});
	}

	private static void fixLines(CompoundTag side, String key, HolderLookup.Provider registries) {
		side.getList(key).ifPresent(lines -> {
			ListTag fixed = new ListTag();
			for (Tag line : lines) {
				fixed.add(line instanceof StringTag(String text) ? convert(text, registries) : line);
			}
			side.put(key, fixed);
		});
	}

	private static Tag convert(String text, HolderLookup.Provider registries) {
		if (text.isEmpty()) {
			return StringTag.valueOf(text);
		}
		// Leave the line alone if it isn't valid JSON
		try {
			return ComponentSerialization.CODEC.parse(registries.createSerializationContext(JsonOps.INSTANCE), JsonParser.parseString(text))
				.flatMap(component -> ComponentSerialization.CODEC.encodeStart(registries.createSerializationContext(NbtOps.INSTANCE), component))
				.result()
				.orElse(StringTag.valueOf(text));
		} catch (JsonParseException | IllegalStateException e) {
			return StringTag.valueOf(text);
		}
	}
}
