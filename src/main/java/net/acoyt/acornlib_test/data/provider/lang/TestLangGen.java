package net.acoyt.acornlib_test.data.provider.lang;

import net.acoyt.acornlib.api.template.OrganizedLanguageProvider;
import net.acoyt.acornlib_test.impl.index.TestItems;
import net.acoyt.acornlib_test.impl.index.tag.TestBlockTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

/**
 * @author AcoYT
 */
public class TestLangGen extends OrganizedLanguageProvider {
    public TestLangGen(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    public void generateRegistrants(RegistryWrapper.WrapperLookup registries, TranslationBuilder builder) {
        TestItems.ITEMS.registerLang(registries, builder);
    }

    public void generateTags(RegistryWrapper.WrapperLookup registries, TranslationBuilder builder) {
        TestBlockTags.BLOCKS.registerLang(registries, builder);
    }
}
