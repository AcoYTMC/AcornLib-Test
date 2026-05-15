package net.acoyt.acornlib_test.data;

import net.acoyt.acornlib_test.data.provider.TestBlockTagGen;
import net.acoyt.acornlib_test.data.provider.TestDynamicRegistryGen;
import net.acoyt.acornlib_test.data.provider.lang.TestLangGen;
import net.acoyt.acornlib_test.impl.index.data.TestDamageTypes;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.registry.RegistryBuilder;
import net.minecraft.registry.RegistryKeys;

public class TestDatagen implements DataGeneratorEntrypoint {
	public void onInitializeDataGenerator(FabricDataGenerator generator) {
		FabricDataGenerator.Pack pack = generator.createPack();

		pack.addProvider(TestLangGen::new);

		pack.addProvider(TestBlockTagGen::new);

		pack.addProvider(TestDynamicRegistryGen::new);
	}

	public void buildRegistry(RegistryBuilder builder) {
		builder.addRegistry(RegistryKeys.DAMAGE_TYPE, TestDamageTypes.TYPES::bootstrap);
	}
}
