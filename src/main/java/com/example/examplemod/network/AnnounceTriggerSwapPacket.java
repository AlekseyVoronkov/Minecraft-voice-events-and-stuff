package com.example.examplemod.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.event.network.CustomPayloadEvent;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.api.distmarker.Dist;

public class AnnounceTriggerSwapPacket {
    private final String playerName;

    public AnnounceTriggerSwapPacket(String playerName) {
        this.playerName = playerName;
    }

    public static void encode(AnnounceTriggerSwapPacket pkt, FriendlyByteBuf buf) {
        buf.writeUtf(pkt.playerName);
    }

    public static AnnounceTriggerSwapPacket decode(FriendlyByteBuf buf) {
        return new AnnounceTriggerSwapPacket(buf.readUtf());
    }

    public static void handle(AnnounceTriggerSwapPacket pkt, CustomPayloadEvent.Context context) {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ClientPacketHandler.handleAnnouncement(pkt));
    }

    public String getPlayerName() {
        return playerName;
    }
}