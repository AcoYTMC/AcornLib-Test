package net.acoyt.acornlib_test.data.provider;

import net.acoyt.acornlib_test.impl.index.tag.TestBlockTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

/**
 * @author AcoYT
 */
public class TestBlockTagGen extends FabricTagProvider.BlockTagProvider {
    public TestBlockTagGen(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    public void configure(RegistryWrapper.WrapperLookup registries) {
        this.valueLookupBuilder(TestBlockTags.SKIN_STATIONS)
                .addOptionalTag(BlockTags.ANVIL)
                .add(Blocks.SMITHING_TABLE)
                .setReplace(false);
    }
}
