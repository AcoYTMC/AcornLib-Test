package net.acoyt.acornlib_test.impl.index.data;

import net.acoyt.acornlib.api.builder.KeyedBuilder;
import net.acoyt.acornlib_test.impl.TestMod;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

/**
 * @author AcoYT
 */
public interface TestDamageTypes {
    KeyedBuilder<DamageType> TYPES = new KeyedBuilder<>(TestMod.MOD_ID, RegistryKeys.DAMAGE_TYPE);

    RegistryKey<DamageType> CAT_TREATS = TYPES.register("cat_treats", new DamageType("cat_treats", 0.2F));
}
