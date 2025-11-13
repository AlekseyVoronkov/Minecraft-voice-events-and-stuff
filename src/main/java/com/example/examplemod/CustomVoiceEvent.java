package com.example.examplemod;

import com.example.examplemod.network.*; // Импортируем все наши пакеты
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.network.PacketDistributor; // <-- ВОТ НУЖНЫЙ ИМПОРТ!

import java.util.Random;

public class CustomVoiceEvent extends Event {
    public static Random random = new Random();

    public static void RandomVoiceEvent() {
        if (Minecraft.getInstance().player == null || Minecraft.getInstance().level == null) {
            return;
        }
        switch (random.nextInt(0,13)) {
            case 0:
                if (Minecraft.getInstance().player != null) {
                    SendPlayerFlying(Minecraft.getInstance().player);
                }
                break;
            case 1:
                PacketHandler.CHANNEL.send(
                        new GiveLevitationPacket(),
                        PacketDistributor.SERVER.noArg()
                );
                break;
            case 2:
                PacketHandler.CHANNEL.send(
                        new SpawnTntPacket(),
                        PacketDistributor.SERVER.noArg()
                );
                break;
            case 3:
                PacketHandler.CHANNEL.send(
                        new DigHolePacket(),
                        PacketDistributor.SERVER.noArg()
                );
                break;
            case 4:
                PacketHandler.CHANNEL.send(
                        new AnvilSurprisePacket(),
                        PacketDistributor.SERVER.noArg()
                );
                break;
            case 5:
                PacketHandler.CHANNEL.send(
                        new LavaRoomPacket(),
                        PacketDistributor.SERVER.noArg()
                );
                break;
            case 6:
                PacketHandler.CHANNEL.send(
                        new SlowTorturePacket(),
                        PacketDistributor.SERVER.noArg()
                );
                break;
            case 7:
                PacketHandler.CHANNEL.send(
                        new TowerPacket(),
                        PacketDistributor.SERVER.noArg()
                );
                break;
            case 8:
                PacketHandler.CHANNEL.send(
                        new PumpkinCursePacket(),
                        PacketDistributor.SERVER.noArg()
                );
                break;
            case 9:
                PacketHandler.CHANNEL.send(
                        new SpawnCreepersPacket(),
                        PacketDistributor.SERVER.noArg()
                );
                break;
            case 10:
                PacketHandler.CHANNEL.send(
                        new SpawnBatsPacket(),
                        PacketDistributor.SERVER.noArg()
                );
            case 11:
                PacketHandler.CHANNEL.send(
                        new LightningStrikePacket(),
                        PacketDistributor.SERVER.noArg()
                );
                break;
            case 12:
                PacketHandler.CHANNEL.send(
                        new DeleteRandomBlockTypePacket(),
                        PacketDistributor.SERVER.noArg()
                );
                break;
        }
    }

    // Этот метод остается без изменений
    public static void SendPlayerFlying(LocalPlayer localPlayer) {
        localPlayer.setDeltaMovement(
                random.nextDouble() * random.nextInt(1,  8) - 1,
                random.nextDouble() * random.nextInt(1,  21),
                random.nextDouble() * random.nextInt(1,  8) - 1
        );
    }
}