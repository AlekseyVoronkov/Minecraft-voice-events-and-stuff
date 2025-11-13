package com.example.examplemod.network;

import com.example.examplemod.util.ServerTickHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.network.CustomPayloadEvent;

import java.util.Random;

public class LightningStrikePacket {
    public LightningStrikePacket() {}
    public static void encode(LightningStrikePacket packet, FriendlyByteBuf buf) {}
    public static LightningStrikePacket decode(FriendlyByteBuf buf) { return new LightningStrikePacket(); }
    public static void handle(LightningStrikePacket packet, CustomPayloadEvent.Context context) {
        ServerPlayer player = context.getSender();
        if (player != null) {
            ServerLevel level = player.serverLevel();
            Random random = new Random();

            int durationTicks = 60 + random.nextInt(0, 600);
            int intervalTicks = random.nextInt(1,21);

            ServerTickHandler.scheduleTask(intervalTicks, durationTicks, () -> {
                BlockPos playerOnPos = player.getOnPos();
                LightningBolt lightningBolt = new LightningBolt(EntityType.LIGHTNING_BOLT, level);
                lightningBolt.setPos(playerOnPos.getX() + random.nextFloat() * 4 - 2,
                        playerOnPos.getY(),
                        playerOnPos.getZ() + random.nextFloat() * 4 - 2);
                level.addFreshEntity(lightningBolt);
            });
        }
        context.setPacketHandled(true);
    }
}
