package com.example.examplemod.network;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.network.CustomPayloadEvent;

import java.util.ArrayList;
import java.util.Random;

public class TowerPacket {
    private static final Random random = new Random();

    public TowerPacket() {}
    public static void encode(TowerPacket pkt, FriendlyByteBuf buf) {}
    public static TowerPacket decode(FriendlyByteBuf buf) { return new TowerPacket(); }

    public static void handle(TowerPacket pkt, CustomPayloadEvent.Context context) {
        ServerPlayer player = context.getSender();

        ArrayList<Block> blockOptions = new ArrayList<>();
        blockOptions.add(Blocks.SAND); blockOptions.add(Blocks.DIRT); blockOptions.add(Blocks.MAGMA_BLOCK);
        blockOptions.add(Blocks.STONE); blockOptions.add(Blocks.DEEPSLATE_LAPIS_ORE);
        Block blockOfChoice = blockOptions.get(random.nextInt(0, blockOptions.size()));
        if (player != null) {
            Level level = player.level();
            BlockPos centerPos = player.getOnPos();
            int towerHeight = random.nextInt(20, 200);

            for (int y = 0; y <= towerHeight; y++) {
                level.destroyBlock(centerPos.offset(centerPos.getX(), centerPos.getY() + y, centerPos.getZ()), false);
            }

            for (int y = 0; y <= towerHeight; y++) {
                BlockPos blockPos = new BlockPos(centerPos.getX(), centerPos.getY() + y, centerPos.getZ());
                FallingBlockEntity.fall(level, blockPos,
                        blockOfChoice.defaultBlockState());
            }
            player.teleportTo(
                    (double)centerPos.getX() + 0.5D,
                    (double)centerPos.getY() + towerHeight + 1,
                    (double)centerPos.getZ() + 0.5D
            );


            PacketHandler.CHANNEL.send(new AnnounceEventPacket(player.getName().toString()), net.minecraftforge.network.PacketDistributor.ALL.noArg());
        }
    }
}