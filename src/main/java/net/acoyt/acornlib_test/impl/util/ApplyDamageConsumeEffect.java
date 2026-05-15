package net.acoyt.acornlib_test.impl.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.ConsumeEffect;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

/**
 * @author AcoYT
 */
public record ApplyDamageConsumeEffect(RegistryKey<DamageType> source, float amount) implements ConsumeEffect {
    public static final MapCodec<ApplyDamageConsumeEffect> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            RegistryKey.createCodec(RegistryKeys.DAMAGE_TYPE).fieldOf("source").forGetter(ApplyDamageConsumeEffect::source),
            Codec.FLOAT.fieldOf("amount").forGetter(ApplyDamageConsumeEffect::amount)
    ).apply(instance, ApplyDamageConsumeEffect::new));

    public static final PacketCodec<RegistryByteBuf, ApplyDamageConsumeEffect> PACKET_CODEC = PacketCodec.tuple(
            RegistryKey.createPacketCodec(RegistryKeys.DAMAGE_TYPE), ApplyDamageConsumeEffect::source,
            PacketCodecs.FLOAT, ApplyDamageConsumeEffect::amount,
            ApplyDamageConsumeEffect::new
    );

    public static final Type<ApplyDamageConsumeEffect> TYPE = new Type<>(MAP_CODEC, PACKET_CODEC);

    public Type<? extends ConsumeEffect> getType() {
        return TYPE;
    }

    public boolean onConsume(World world, ItemStack stack, LivingEntity user) {
        if (user != null && world instanceof ServerWorld serverWorld) {
            user.damage(serverWorld, world.getDamageSources().create(this.source), this.amount);
        }

        return true;
    }
}
