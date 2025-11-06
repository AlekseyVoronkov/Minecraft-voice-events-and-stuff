package com.example.examplemod.network;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.network.CustomPayloadEvent;
import java.util.Random;

public class DigHolePacket {
    private static final Random random = new Random();

    public DigHolePacket() {}
    public static void encode(DigHolePacket pkt, FriendlyByteBuf buf) {}
    public static DigHolePacket decode(FriendlyByteBuf buf) { return new DigHolePacket(); }

    public static void handle(DigHolePacket pkt, CustomPayloadEvent.Context context) {
        ServerPlayer player = context.getSender();
        if (player != null) {
            Level level = player.level();
            BlockPos centerPos = player.getOnPos().below();
            int depth = random.nextInt(10, 200);

            for (int y = 0; y < depth; y++) {
                for (int x = -1; x <= 1; x++) {
                    for (int z = -1; z <= 1; z++) {
                        level.destroyBlock(centerPos.offset(x, -y + 2, z), false);
                    }
                }
            }

            PacketHandler.CHANNEL.send(new AnnounceEventPacket(player.getName().toString()), net.minecraftforge.network.PacketDistributor.ALL.noArg());
        }
    }
}