package com.example.examplemod.network;

import com.example.examplemod.block.ModBlocks;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.network.CustomPayloadEvent;
import java.util.Random;

public class SpawnBatsPacket {
    public SpawnBatsPacket() {}
    public static void encode(SpawnBatsPacket packet, FriendlyByteBuf buf) {}
    public static SpawnBatsPacket decode(FriendlyByteBuf buf) { return new SpawnBatsPacket(); }
    public static void handle(SpawnBatsPacket packet, CustomPayloadEvent.Context context) {
        ServerPlayer player = context.getSender();
        if (player != null) {
            Level level = player.level();
            Random random = new Random();

            for (int i = 0; i < random.nextInt(20, 60); ++i) {
                Bat bat = new Bat(EntityType.BAT, level);
                bat.setPos(
                        player.getX() + random.nextDouble() * 8 - 4,
                        player.getY() + random.nextDouble(0, 3),
                        player.getZ() + random.nextDouble() * 8 - 4);

                level.addFreshEntity(bat);
            }

            PacketHandler.CHANNEL.send(new AnnounceEventPacket(player.getName().toString()), net.minecraftforge.network.PacketDistributor.ALL.noArg());
        }
    }
}