package com.example.examplemod.network;

import com.example.examplemod.block.ModBlocks;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.network.CustomPayloadEvent;
import java.util.Random;

public class SpawnTntPacket {
    public SpawnTntPacket() {}
    public static void encode(SpawnTntPacket packet, FriendlyByteBuf buf) {}
    public static SpawnTntPacket decode(FriendlyByteBuf buf) { return new SpawnTntPacket(); }
    public static void handle(SpawnTntPacket packet, CustomPayloadEvent.Context context) {
        ServerPlayer player = context.getSender();
        if (player != null) {
            Level level = player.level();
            Random random = new Random();
            int tntCount = random.nextInt(10) + 5;
            for (int i = 0; i < tntCount; ++i) {
                PrimedTnt tnt = new PrimedTnt(
                        level,
                        player.getX() + random.nextDouble() * 8 - 4,
                        player.getY() + 1,
                        player.getZ() + random.nextDouble() * 8 - 4,
                        player);

                tnt.setFuse(random.nextInt(40) + 20);
                level.addFreshEntity(tnt);
            }

            if(random.nextInt(4) == 3) {
                level.setBlockAndUpdate(player.getOnPos(), ModBlocks.BIG_TNT.get().defaultBlockState());
            }

            PacketHandler.CHANNEL.send(new AnnounceEventPacket(player.getName().toString()), net.minecraftforge.network.PacketDistributor.ALL.noArg());
        }
    }
}