package com.kinorareforged;

import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public final class KinoraNetwork {
    private static final String PROTOCOL = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            KinoraReforged.id("main"),
            () -> PROTOCOL,
            s -> true,
            s -> true);

    public static void register() {
        int id = 0;
        CHANNEL.messageBuilder(ShakePacket.class, id++, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(ShakePacket::encode)
                .decoder(ShakePacket::decode)
                .consumerMainThread(ShakePacket::handle)
                .add();
        CHANNEL.messageBuilder(WavePacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
                .encoder(WavePacket::encode)
                .decoder(WavePacket::decode)
                .consumerMainThread(WavePacket::handle)
                .add();
    }

    public record ShakePacket(float strength, int duration) {
        public static void encode(ShakePacket packet, FriendlyByteBuf buf) {
            buf.writeFloat(packet.strength);
            buf.writeVarInt(packet.duration);
        }

        public static ShakePacket decode(FriendlyByteBuf buf) {
            return new ShakePacket(buf.readFloat(), buf.readVarInt());
        }

        public static void handle(ShakePacket packet, Supplier<NetworkEvent.Context> context) {
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> com.kinorareforged.client.KinoraCameraShake.start(packet.strength(), packet.duration()));
            context.get().setPacketHandled(true);
        }
    }

    public record WavePacket() {
        public static final WavePacket INSTANCE = new WavePacket();

        public static void encode(WavePacket packet, FriendlyByteBuf buf) {
        }

        public static WavePacket decode(FriendlyByteBuf buf) {
            return INSTANCE;
        }

        public static void handle(WavePacket packet, Supplier<NetworkEvent.Context> context) {
            ServerPlayer player = context.get().getSender();
            if (player != null) {
                KinoraScythe.onWaveRequest(player);
            }
            context.get().setPacketHandled(true);
        }
    }

    private KinoraNetwork() {
    }
}
