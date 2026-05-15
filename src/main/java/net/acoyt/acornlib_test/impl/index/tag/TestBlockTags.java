package net.acoyt.acornlib_test.impl.index.tag;

import net.acoyt.acornlib.api.builder.TagBuilder;
import net.acoyt.acornlib_test.impl.TestMod;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;

/**
 * @author AcoYT
 */
public interface TestBlockTags {
    TagBuilder<Block> BLOCKS = new TagBuilder<>(TestMod.MOD_ID, RegistryKeys.BLOCK);

    TagKey<Block> SKIN_STATIONS = BLOCKS.register("skin_stations");
}
