package com.example.examplemod.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.event.network.CustomPayloadEvent;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.api.distmarker.Dist;

public class AnnounceEventPacket {
    private final String playerName;

    public AnnounceEventPacket(String playerName) {
        this.playerName = playerName;
    }

    public static void encode(AnnounceEventPacket pkt, FriendlyByteBuf buf) {
        buf.writeUtf(pkt.playerName);
    }

    public static AnnounceEventPacket decode(FriendlyByteBuf buf) {
        return new AnnounceEventPacket(buf.readUtf());
    }

    public static void handle(AnnounceEventPacket pkt, CustomPayloadEvent.Context context) {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ClientPacketHandler.handleAnnouncement(pkt));
    }

    public String getPlayerName() {
        return playerName;
    }
}