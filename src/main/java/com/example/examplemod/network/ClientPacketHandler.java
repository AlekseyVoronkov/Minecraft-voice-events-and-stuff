package com.example.examplemod.network;

import com.example.examplemod.VoiceListener;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;

public class ClientPacketHandler {

    public static void handleAnnouncement(AnnounceEventPacket packet) {
        Player localPlayer = Minecraft.getInstance().player;
        if (localPlayer == null) return;
        String playerName = packet.getPlayerName();

        Component title = Component.literal(playerName).withStyle(ChatFormatting.RED);
        Component subtitle = Component.literal("Спизданул хуйню");

        Minecraft.getInstance().gui.setTitle(title);
        Minecraft.getInstance().gui.setSubtitle(subtitle);
        localPlayer.level().playLocalSound(
                localPlayer.getX(), localPlayer.getY(), localPlayer.getZ(),
                SoundEvents.ENDER_DRAGON_GROWL,
                SoundSource.PLAYERS, 1.0F, 1.0F, false
        );
    }

    public static void handleAnnouncement(AnnounceTriggerSwapPacket packet) {
        Player localPlayer = Minecraft.getInstance().player;
        if (localPlayer == null) return;

        Component title = Component.literal("Новый триггер!").withStyle(ChatFormatting.YELLOW);
        Component subtitle = Component.literal(VoiceListener.getTrigger());

        Minecraft.getInstance().gui.setTitle(title);
        Minecraft.getInstance().gui.setSubtitle(subtitle);
        localPlayer.level().playLocalSound(
                localPlayer.getX(), localPlayer.getY(), localPlayer.getZ(),
                SoundEvents.ENDER_DRAGON_HURT,
                SoundSource.PLAYERS, 1.0F, 1.0F, false
        );
    }
}