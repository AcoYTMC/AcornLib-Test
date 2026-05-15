package net.acoyt.acornlib_test.impl;

import com.mojang.logging.LogUtils;
import net.acoyt.acornlib_test.impl.index.TestItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;

/**
 * @author AcoYT
 */
public class TestMod implements ModInitializer {
	public static final String MOD_ID = "acornlib_test";
	public static final Logger LOGGER = LogUtils.getLogger();

	public void onInitialize() {
		TestItems.init();
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
