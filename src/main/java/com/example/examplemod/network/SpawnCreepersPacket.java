package com.example.examplemod.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.network.CustomPayloadEvent;

import java.util.Random;

public class SpawnCreepersPacket {
    public SpawnCreepersPacket() {}
    public static void encode(SpawnCreepersPacket packet, FriendlyByteBuf buf) {}
    public static SpawnCreepersPacket decode(FriendlyByteBuf buf) { return new SpawnCreepersPacket(); }
    public static void handle(SpawnCreepersPacket packet, CustomPayloadEvent.Context context) {
        ServerPlayer player = context.getSender();
        if (player != null) {
            Level level = player.level();
            Random random = new Random();

            int creeperCount = random.nextInt(13) + 2;
            for (int i = 0; i < creeperCount; ++i) {
                Creeper creeper = new Creeper(EntityType.CREEPER, level);
                creeper.setPos(
                        player.getX() + random.nextDouble() * 8 - 4,
                        player.getY() + 1,
                        player.getZ() + random.nextDouble() * 8 - 4);

                level.addFreshEntity(creeper);
            }

            PacketHandler.CHANNEL.send(new AnnounceEventPacket(player.getName().toString()), net.minecraftforge.network.PacketDistributor.ALL.noArg());
        }
    }
}