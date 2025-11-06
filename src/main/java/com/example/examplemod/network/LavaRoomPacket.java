package com.example.examplemod.network;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.network.CustomPayloadEvent;
import java.util.Random;

public class LavaRoomPacket {
    private static final Random random = new Random();

    public LavaRoomPacket() {}
    public static void encode(LavaRoomPacket pkt, FriendlyByteBuf buf) {}
    public static LavaRoomPacket decode(FriendlyByteBuf buf) { return new LavaRoomPacket(); }

    public static void handle(LavaRoomPacket pkt, CustomPayloadEvent.Context context) {
        ServerPlayer player = context.getSender();
        if (player != null) {
            Level level = player.level();
            BlockPos centerPos = player.getOnPos();
            Direction playerFacing = player.getDirection();

            // 3x3x7
            for (int y = -3; y <= 3; y++) {
                for (int x = -1; x <= 1; x++) {
                    for (int z = -1; z <= 1; z++) {
                        BlockPos targetPos = centerPos.offset(x, y, z);
                        level.destroyBlock(targetPos, false);
                    }
                }
            }

            for (int y = -3; y <= 2; y++) {
                for (int x = -1; x <= 1; x++) {
                    for (int z = -1; z <= 1; z++) {
                        if (x == 0 && z == 0 || y == 1) continue;

                        BlockPos targetPos = centerPos.offset(x, y, z);
                        level.setBlockAndUpdate(targetPos, Blocks.OBSIDIAN.defaultBlockState());
                    }
                }
            }

            for (int x = -1; x <= 1; x++) {
                for (int z = -1; z <= 1; z++) {
                    level.destroyBlock(centerPos.offset(x, centerPos.getY() + 1, z), false);
                }
            }

            BlockPos webPos = centerPos.below();
            level.setBlockAndUpdate(webPos, Blocks.COBWEB.defaultBlockState());

            BlockPos lavaPos = webPos.below();
            level.setBlockAndUpdate(lavaPos, Blocks.LAVA.defaultBlockState());

            player.teleportTo(
                    (double)centerPos.getX() + 0.5D,
                    (double)centerPos.getY(),
                    (double)centerPos.getZ() + 0.5D
            );

            PacketHandler.CHANNEL.send(new AnnounceEventPacket(player.getName().toString()), net.minecraftforge.network.PacketDistributor.ALL.noArg());
        }
    }
}