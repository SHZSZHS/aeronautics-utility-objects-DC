package com.enxv.aerouniversaljoint.network;

import com.enxv.aerouniversaljoint.AeroUniversalJointMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

/**
 * Forge 1.20.1 packet channel.  1.21.1/NeoForge used {@code RegisterPayloadHandlersEvent} +
 * {@code CustomPacketPayload}; Forge 47.x has no payload registrar, so the same eight packets are
 * registered on a {@link SimpleChannel} with identical payloads and handlers.
 */
public final class AeroUniversalJointNetwork {
    private static final String PROTOCOL = "2";

    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(AeroUniversalJointMod.MOD_ID, "main"),
            () -> PROTOCOL,
            PROTOCOL::equals,
            PROTOCOL::equals);

    private static boolean registered;

    private AeroUniversalJointNetwork() {
    }

    public static void register(final net.minecraftforge.eventbus.api.IEventBus modBus) {
        if (registered) {
            return;
        }
        registered = true;

        int id = 0;
        CHANNEL.registerMessage(id++, SyncHydraulicSelectionPayload.class,
                SyncHydraulicSelectionPayload::encode, SyncHydraulicSelectionPayload::decode,
                SyncHydraulicSelectionPayload::handleClient);
        CHANNEL.registerMessage(id++, SetDampingResistancePayload.class,
                SetDampingResistancePayload::encode, SetDampingResistancePayload::decode,
                SetDampingResistancePayload::handleServer);
        CHANNEL.registerMessage(id++, SetHydraulicSettingsPayload.class,
                SetHydraulicSettingsPayload::encode, SetHydraulicSettingsPayload::decode,
                SetHydraulicSettingsPayload::handleServer);
        CHANNEL.registerMessage(id++, SetGiantHydraulicSettingsPayload.class,
                SetGiantHydraulicSettingsPayload::encode, SetGiantHydraulicSettingsPayload::decode,
                SetGiantHydraulicSettingsPayload::handleServer);
        CHANNEL.registerMessage(id++, SetHydraulicHingeLimitsPayload.class,
                SetHydraulicHingeLimitsPayload::encode, SetHydraulicHingeLimitsPayload::decode,
                SetHydraulicHingeLimitsPayload::handleServer);
        CHANNEL.registerMessage(id++, OpenHydraulicRodSettingsPayload.class,
                OpenHydraulicRodSettingsPayload::encode, OpenHydraulicRodSettingsPayload::decode,
                OpenHydraulicRodSettingsPayload::handleServer);
        CHANNEL.registerMessage(id++, BreakHydraulicRodPayload.class,
                BreakHydraulicRodPayload::encode, BreakHydraulicRodPayload::decode,
                BreakHydraulicRodPayload::handleServer);
        CHANNEL.registerMessage(id++, SetJointSpeedRatioPayload.class,
                SetJointSpeedRatioPayload::encode, SetJointSpeedRatioPayload::decode,
                SetJointSpeedRatioPayload::handleServer);

        System.out.println("[aeronautics_utility_objects] network channel ready: protocol "
                + PROTOCOL + ", " + id + " messages");
    }

    public static void sendToServer(final Object message) {
        CHANNEL.sendToServer(message);
    }

    public static void sendToPlayer(final ServerPlayer player, final Object message) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), message);
    }
}
