package com.example.examplemod.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraftforge.event.network.CustomPayloadEvent;
import java.util.Random;

public class GiveLevitationPacket {
    private static final Random random = new Random();

    public GiveLevitationPacket() {}
    public static void encode(GiveLevitationPacket pkt, FriendlyByteBuf buf) {}
    public static GiveLevitationPacket decode(FriendlyByteBuf buf) { return new GiveLevitationPacket(); }

    public static void handle(GiveLevitationPacket pkt, CustomPayloadEvent.Context context) {
        ServerPlayer player = context.getSender();
        if (player != null) {
            player.addEffect(new MobEffectInstance(
                    MobEffects.LEVITATION,
                    random.nextInt(60, 600) + 120,
                    random.nextInt(1, 20)
            ));
            PacketHandler.CHANNEL.send(new AnnounceEventPacket(player.getName().toString()), net.minecraftforge.network.PacketDistributor.ALL.noArg());
        }
    }
}