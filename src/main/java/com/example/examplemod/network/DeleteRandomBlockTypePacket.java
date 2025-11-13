package com.example.examplemod.network;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraftforge.event.network.CustomPayloadEvent;

public class DeleteRandomBlockTypePacket {
    public DeleteRandomBlockTypePacket() {}
    public static void encode(DeleteRandomBlockTypePacket packet, FriendlyByteBuf buf) {}
    public static DeleteRandomBlockTypePacket decode(FriendlyByteBuf buf) { return new DeleteRandomBlockTypePacket(); }
    public static void handle(DeleteRandomBlockTypePacket packet, CustomPayloadEvent.Context context) {
        ServerPlayer player = context.getSender();
        if (player != null) {
            Block blockToDelete = player.getBlockStateOn().getBlock();
            Level level = player.level();
            ChunkPos chunkPos = level.getChunkAt(player.getOnPos()).getPos();
            for (int x = 0; x < 16; x++) {
                for (int z = 0; z < 16; z++) {
                    for (int y = level.getMinBuildHeight(); y < level.getMaxBuildHeight(); y++) {
                        BlockPos pos = new BlockPos(
                                chunkPos.getMinBlockX() + x,
                                y,
                                chunkPos.getMinBlockZ() + z
                        );

                        // Проверяем блок и заменяем на воздух
                        if (level.getBlockState(pos).getBlock() == blockToDelete) {
                            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
                        }
                    }
                }
            }
        }
    }
}
