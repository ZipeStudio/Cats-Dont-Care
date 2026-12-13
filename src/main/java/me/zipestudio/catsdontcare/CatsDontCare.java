package me.zipestudio.catsdontcare;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.*;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CatsDontCare {

	public static final String MOD_NAME = /*$ mod_name*/ "Cats Don't Care";
	public static final String MOD_ID = /*$ mod_id*/ "cats_dont_care";

	public static Logger LOGGER = LoggerFactory.getLogger(CatsDontCare.MOD_NAME);

	public static final TagKey<Block> COZY_SPOTS = TagKey.create(Registries.BLOCK, id("cozy_spots"));

	public static Identifier id(String path) {
		return id(MOD_ID, path);
	}

	public static Identifier id(String namespace, String path) {
		//? if >=1.21 {
		return Identifier.fromNamespaceAndPath(namespace, path);
		//?} else {
		/*return Identifier.tryBuild(namespace, path);
		 *///?}
	}

	public static Identifier parseId(String path) {
		return Identifier.tryParse(path);
	}

	public static MutableComponent text(String path, Object... args) {
		return Component.translatable(String.format("%s.%s", MOD_ID, path), args);
	}

	public static void onInitialize() {
		LOGGER.info("{} Initialized", MOD_NAME);
	}

}