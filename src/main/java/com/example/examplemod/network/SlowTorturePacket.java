package com.example.examplemod.network;

import com.example.examplemod.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.network.CustomPayloadEvent;
import java.util.Random;

public class SlowTorturePacket {
    public SlowTorturePacket() {}
    public static void encode(SlowTorturePacket packet, FriendlyByteBuf buf) {}
    public static SlowTorturePacket decode(FriendlyByteBuf buf) { return new SlowTorturePacket(); }
    public static void handle(SlowTorturePacket packet, CustomPayloadEvent.Context context) {
        ServerPlayer player = context.getSender();
        if (player != null) {
            Level level = player.level();
            BlockPos centerPos = player.getOnPos();
            Random random = new Random();

            for (int x = -1; x <= 1; x++) {
                for (int z = -1; z <= 1; z++) {
                    level.setBlockAndUpdate(centerPos.offset(x, 0, z), Blocks.COBWEB.defaultBlockState());
                }
            }

            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,
                    random.nextInt(100, 600), random.nextInt(255),
                    false, false));

            PacketHandler.CHANNEL.send(new AnnounceEventPacket(player.getName().toString()), net.minecraftforge.network.PacketDistributor.ALL.noArg());
        }
    }
}