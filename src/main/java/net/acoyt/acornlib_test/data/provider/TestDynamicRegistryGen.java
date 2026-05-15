package net.acoyt.acornlib_test.data.provider;

import net.acoyt.acornlib_test.impl.TestMod;
import net.acoyt.acornlib_test.impl.index.data.TestDamageTypes;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

/**
 * @author AcoYT
 */
public class TestDynamicRegistryGen extends FabricDynamicRegistryProvider {
    public TestDynamicRegistryGen(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    public void configure(RegistryWrapper.WrapperLookup registries, Entries entries) {
        TestDamageTypes.TYPES.addEntries(registries, entries);
    }

    public String getName() {
        return TestMod.MOD_ID + "_dynamic";
    }
}
