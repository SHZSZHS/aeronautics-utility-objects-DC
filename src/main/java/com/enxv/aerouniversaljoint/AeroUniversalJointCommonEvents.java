package com.enxv.aerouniversaljoint;

import com.enxv.aerouniversaljoint.content.PendingRodSelections;
import com.enxv.aerouniversaljoint.content.PendingHydraulicSelections;
import com.enxv.aerouniversaljoint.content.RecentMoveRemapper;
import com.enxv.aerouniversaljoint.content.HingeAssemblyOrphanCleaner;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.TickEvent.ServerTickEvent;

public final class AeroUniversalJointCommonEvents {
    private AeroUniversalJointCommonEvents() {
    }

    public static void register() {
        MinecraftForge.EVENT_BUS.addListener(AeroUniversalJointCommonEvents::onPlayerClone);
        MinecraftForge.EVENT_BUS.addListener(AeroUniversalJointCommonEvents::onPlayerRespawn);
        MinecraftForge.EVENT_BUS.addListener(AeroUniversalJointCommonEvents::onPlayerChangedDimension);
        MinecraftForge.EVENT_BUS.addListener(AeroUniversalJointCommonEvents::onPlayerLoggedOut);
        MinecraftForge.EVENT_BUS.addListener(AeroUniversalJointCommonEvents::onServerTick);
        MinecraftForge.EVENT_BUS.addListener(AeroUniversalJointCommonEvents::onServerStopped);
    }

    private static void onPlayerClone(PlayerEvent.Clone event) {
        clearSelections(event.getOriginal());
        clearSelections(event.getEntity());
    }

    private static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        clearSelections(event.getEntity());
    }

    private static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        clearSelections(event.getEntity());
    }

    private static void onPlayerLoggedOut(PlayerEvent.PlayerLoggedOutEvent event) {
        clearSelections(event.getEntity());
    }

    private static void onServerTick(ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        RecentMoveRemapper.pruneExpired(event.getServer().overworld().getGameTime());
        if (event.getServer().overworld().getGameTime() % 100 == 0) {
            HingeAssemblyOrphanCleaner.cleanup(event.getServer());
        }
    }

    private static void onServerStopped(ServerStoppedEvent event) {
        RecentMoveRemapper.clear();
        HingeAssemblyOrphanCleaner.clear();
    }

    private static void clearSelections(net.minecraft.world.entity.player.Player player) {
        PendingRodSelections.clear(player);
        PendingRodSelections.clearClient(player);
        PendingHydraulicSelections.clear(player);
        PendingHydraulicSelections.clearClient(player);
    }
}
