package com.enxv.aerouniversaljoint.util;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import java.util.UUID;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

/**
 * Block entity data packets for blocks that live inside a Sable sub-level (a "physics structure").
 *
 * <p>Sub-level blocks are stored in plot chunks roughly 20 million blocks out. Those chunks are created outside the
 * vanilla chunk map, so {@code Level#sendBlockUpdated} and {@code ChunkMap#broadcastChanges} never deliver a
 * {@code ClientboundBlockEntityDataPacket} for them. The client keeps the block state but never learns the machine
 * data, which shows up as "the interaction reports success but nothing actually happened".
 *
 * <p>This mirrors what {@code ServerSubLevel} does for its own traffic: send straight to the players tracking it.
 */
public final class SubLevelSyncHelper {
    private SubLevelSyncHelper() {
    }

    /** Sends the block entity data of {@code blockEntity} to every player tracking its sub-level, if any. */
    public static void syncBlockEntity(final BlockEntity blockEntity) {
        if (!(blockEntity.getLevel() instanceof final ServerLevel serverLevel)) {
            return;
        }

        final SubLevel subLevel = containingSubLevel(blockEntity);
        if (!(subLevel instanceof final ServerSubLevel serverSubLevel)) {
            return;
        }

        final MinecraftServer server = serverLevel.getServer();
        final ClientboundBlockEntityDataPacket packet = ClientboundBlockEntityDataPacket.create(blockEntity);

        for (final UUID trackingPlayer : serverSubLevel.getTrackingPlayers()) {
            final ServerPlayer player = server.getPlayerList().getPlayer(trackingPlayer);
            if (player != null) {
                player.connection.send(packet);
            }
        }
    }

    @Nullable
    private static SubLevel containingSubLevel(final BlockEntity blockEntity) {
        try {
            return Sable.HELPER.getContaining(blockEntity);
        } catch (final Throwable ignored) {
            return null;
        }
    }
}
