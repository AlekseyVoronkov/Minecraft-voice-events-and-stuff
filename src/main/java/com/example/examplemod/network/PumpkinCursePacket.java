package com.example.examplemod.network;

import com.example.examplemod.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.network.CustomPayloadEvent;
import java.util.Random;

public class PumpkinCursePacket {
    public PumpkinCursePacket() {}
    public static void encode(PumpkinCursePacket packet, FriendlyByteBuf buf) {}
    public static PumpkinCursePacket decode(FriendlyByteBuf buf) { return new PumpkinCursePacket(); }
    public static void handle(PumpkinCursePacket packet, CustomPayloadEvent.Context context) {
        ServerPlayer player = context.getSender();
        if (player != null) {
            var registryAccess = player.level().registryAccess();
            var enchantmentRegistry = registryAccess.registryOrThrow(Registries.ENCHANTMENT);

            Holder<Enchantment> bindingCurseHolder = enchantmentRegistry.getHolderOrThrow(Enchantments.BINDING_CURSE);

            ItemStack pumpkin = new ItemStack(Items.CARVED_PUMPKIN);
            pumpkin.enchant(bindingCurseHolder, 1);
            player.setItemSlot(EquipmentSlot.HEAD, pumpkin);

            PacketHandler.CHANNEL.send(new AnnounceEventPacket(player.getName().getString()), net.minecraftforge.network.PacketDistributor.ALL.noArg());        }
    }
}