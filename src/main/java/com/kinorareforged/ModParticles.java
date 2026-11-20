package com.kinorareforged;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Locale;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, KinoraReforged.MOD_ID);
    public static final RegistryObject<FxType> SLASH = PARTICLES.register("slash", FxType::new);
    public static final RegistryObject<FxType> ECHO_SLASH = PARTICLES.register("echo_slash", FxType::new);
    public static final RegistryObject<FxType> RING = PARTICLES.register("ring", FxType::new);
    public static final RegistryObject<FxType> ECHO_RING = PARTICLES.register("echo_ring", FxType::new);
    public static final RegistryObject<FxType> WARN = PARTICLES.register("warn", FxType::new);
    public static final RegistryObject<SimpleParticleType> PETAL = PARTICLES.register("petal", () -> new SimpleParticleType(false));
    public static final RegistryObject<SimpleParticleType> SPARK = PARTICLES.register("spark", () -> new SimpleParticleType(false));

    public static void register(IEventBus bus) {
        PARTICLES.register(bus);
    }

    public record FxOptions(FxType type, float yaw, float pitch, float tilt, float size, int life) implements ParticleOptions {
        @SuppressWarnings("deprecation")
        public static final Deserializer<FxOptions> DESERIALIZER = new Deserializer<>() {
            @Override
            public FxOptions fromCommand(ParticleType<FxOptions> particleType, StringReader reader) throws CommandSyntaxException {
                reader.expect(' ');
                float yaw = reader.readFloat();
                reader.expect(' ');
                float pitch = reader.readFloat();
                reader.expect(' ');
                float tilt = reader.readFloat();
                reader.expect(' ');
                float size = reader.readFloat();
                reader.expect(' ');
                int life = reader.readInt();
                return new FxOptions((FxType) particleType, yaw, pitch, tilt, size, life);
            }

            @Override
            public FxOptions fromNetwork(ParticleType<FxOptions> particleType, FriendlyByteBuf buf) {
                return new FxOptions((FxType) particleType, buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readVarInt());
            }
        };

        @Override
        public ParticleType<?> getType() {
            return type;
        }

        @Override
        public void writeToNetwork(FriendlyByteBuf buf) {
            buf.writeFloat(yaw);
            buf.writeFloat(pitch);
            buf.writeFloat(tilt);
            buf.writeFloat(size);
            buf.writeVarInt(life);
        }

        @Override
        public String writeToString() {
            ResourceLocation key = ForgeRegistries.PARTICLE_TYPES.getKey(type);
            return String.format(Locale.ROOT, "%s %.2f %.2f %.2f %.2f %d", key, yaw, pitch, tilt, size, life);
        }
    }

    public static final class FxType extends ParticleType<FxOptions> {
        private final Codec<FxOptions> codec;

        public FxType() {
            super(true, FxOptions.DESERIALIZER);
            codec = RecordCodecBuilder.create(instance -> instance.group(
                    Codec.FLOAT.fieldOf("yaw").forGetter(FxOptions::yaw),
                    Codec.FLOAT.optionalFieldOf("pitch", 0.0F).forGetter(FxOptions::pitch),
                    Codec.FLOAT.fieldOf("tilt").forGetter(FxOptions::tilt),
                    Codec.FLOAT.fieldOf("size").forGetter(FxOptions::size),
                    Codec.INT.fieldOf("life").forGetter(FxOptions::life)
            ).apply(instance, (yaw, pitch, tilt, size, life) -> new FxOptions(this, yaw, pitch, tilt, size, life)));
        }

        @Override
        public Codec<FxOptions> codec() {
            return codec;
        }
    }

    private ModParticles() {
    }
}
