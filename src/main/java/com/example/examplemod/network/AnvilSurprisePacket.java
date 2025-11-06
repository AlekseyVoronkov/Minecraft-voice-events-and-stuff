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
import java.util.Random;

public class AnvilSurprisePacket {
    private static final Random random = new Random();

    public AnvilSurprisePacket() {}
    public static void encode(AnvilSurprisePacket pkt, FriendlyByteBuf buf) {}
    public static AnvilSurprisePacket decode(FriendlyByteBuf buf) { return new AnvilSurprisePacket(); }

    public static void handle(AnvilSurprisePacket pkt, CustomPayloadEvent.Context context) {
        ServerPlayer player = context.getSender();
        if (player != null) {
            Level level = player.level();
            BlockPos centerPos = player.getOnPos();

            for (int y = 1; y <= 60; y++) {
                for (int x = -1; x <= 1; x++) {
                    for (int z = -1; z <= 1; z++) {
                        level.destroyBlock(centerPos.offset(x, y, z), false);
                    }
                }
            }


            for (int x = -1; x <= 1; x++) {
                for (int z = -1; z <= 1; z++) {
                    BlockPos anvilSpawnPos = centerPos.offset(x, 60, z);

                    FallingBlockEntity.fall(level, anvilSpawnPos, Blocks.ANVIL.defaultBlockState());
                }
            }

            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,
                    100, 255,
                    false, false));

            PacketHandler.CHANNEL.send(new AnnounceEventPacket(player.getName().toString()), net.minecraftforge.network.PacketDistributor.ALL.noArg());
        }
    }
}