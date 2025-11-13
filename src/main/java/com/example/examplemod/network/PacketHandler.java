package com.example.examplemod.network;

import com.example.examplemod.ExampleMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.Channel;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.SimpleChannel;

public class PacketHandler {
    private static final String PROTOCOL_VERSION = "1";

    public static final SimpleChannel CHANNEL = ChannelBuilder
            .named(ResourceLocation.fromNamespaceAndPath(ExampleMod.MOD_ID, "main"))
            .networkProtocolVersion(1)
            .clientAcceptedVersions(Channel.VersionTest.exact(1))
            .serverAcceptedVersions(Channel.VersionTest.exact(1))
            .simpleChannel();

    public static void register() {
        int messageId = 0;

        CHANNEL.messageBuilder(SpawnTntPacket.class, messageId++)
                .encoder(SpawnTntPacket::encode)
                .decoder(SpawnTntPacket::decode)
                .consumerMainThread(SpawnTntPacket::handle)
                .add();

        CHANNEL.messageBuilder(GiveLevitationPacket.class, messageId++)
                .encoder(GiveLevitationPacket::encode)
                .decoder(GiveLevitationPacket::decode)
                .consumerMainThread(GiveLevitationPacket::handle)
                .add();

        CHANNEL.messageBuilder(DigHolePacket.class, messageId++)
                .encoder(DigHolePacket::encode)
                .decoder(DigHolePacket::decode)
                .consumerMainThread(DigHolePacket::handle)
                .add();

        CHANNEL.messageBuilder(AnvilSurprisePacket.class, messageId++)
                .encoder(AnvilSurprisePacket::encode)
                .decoder(AnvilSurprisePacket::decode)
                .consumerMainThread(AnvilSurprisePacket::handle)
                .add();

        CHANNEL.messageBuilder(LavaRoomPacket.class, messageId++)
                .encoder(LavaRoomPacket::encode)
                .decoder(LavaRoomPacket::decode)
                .consumerMainThread(LavaRoomPacket::handle)
                .add();

        CHANNEL.messageBuilder(SlowTorturePacket.class, messageId++)
                .encoder(SlowTorturePacket::encode)
                .decoder(SlowTorturePacket::decode)
                .consumerMainThread(SlowTorturePacket::handle)
                .add();

        CHANNEL.messageBuilder(TowerPacket.class, messageId++)
                .encoder(TowerPacket::encode)
                .decoder(TowerPacket::decode)
                .consumerMainThread(TowerPacket::handle)
                .add();

        CHANNEL.messageBuilder(PumpkinCursePacket.class, messageId++)
                .encoder(PumpkinCursePacket::encode)
                .decoder(PumpkinCursePacket::decode)
                .consumerMainThread(PumpkinCursePacket::handle)
                .add();

        CHANNEL.messageBuilder(SpawnCreepersPacket.class, messageId++)
                .encoder(SpawnCreepersPacket::encode)
                .decoder(SpawnCreepersPacket::decode)
                .consumerMainThread(SpawnCreepersPacket::handle)
                .add();

        CHANNEL.messageBuilder(SpawnBatsPacket.class, messageId++)
                .encoder(SpawnBatsPacket::encode)
                .decoder(SpawnBatsPacket::decode)
                .consumerMainThread(SpawnBatsPacket::handle)
                .add();

        CHANNEL.messageBuilder(LightningStrikePacket.class, messageId++)
                .encoder(LightningStrikePacket::encode)
                .decoder(LightningStrikePacket::decode)
                .consumerMainThread(LightningStrikePacket::handle)
                .add();

        CHANNEL.messageBuilder(DeleteRandomBlockTypePacket.class, messageId++)
                .encoder(DeleteRandomBlockTypePacket::encode)
                .decoder(DeleteRandomBlockTypePacket::decode)
                .consumerMainThread(DeleteRandomBlockTypePacket::handle)
                .add();

        CHANNEL.messageBuilder(AnnounceEventPacket.class, messageId++)
                .encoder(AnnounceEventPacket::encode)
                .decoder(AnnounceEventPacket::decode)
                .consumerMainThread(AnnounceEventPacket::handle)
                .add();

        CHANNEL.messageBuilder(AnnounceTriggerSwapPacket.class, messageId++)
                .encoder(AnnounceTriggerSwapPacket::encode)
                .decoder(AnnounceTriggerSwapPacket::decode)
                .consumerMainThread(AnnounceTriggerSwapPacket::handle)
                .add();

    }

}