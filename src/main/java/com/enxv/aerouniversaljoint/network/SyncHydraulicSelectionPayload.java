package com.enxv.aerouniversaljoint.network;

import com.enxv.aerouniversaljoint.content.JointBindingData;
import com.enxv.aerouniversaljoint.content.PendingHydraulicSelections;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

public record SyncHydraulicSelectionPayload(@Nullable JointBindingData.Selection selection) {

    public static void encode(SyncHydraulicSelectionPayload payload, FriendlyByteBuf buffer) {
        JointBindingData.Selection selection = payload.selection();
        buffer.writeBoolean(selection != null);
        if (selection == null) {
            return;
        }

        buffer.writeResourceLocation(selection.dimensionId());
        buffer.writeBlockPos(selection.pos());
        buffer.writeBoolean(selection.subLevelId() != null);
        if (selection.subLevelId() != null) {
            buffer.writeUUID(selection.subLevelId());
        }
        buffer.writeBoolean(selection.creativeHydraulic());
        buffer.writeBoolean(selection.giantHydraulic());
    }

    public static SyncHydraulicSelectionPayload decode(FriendlyByteBuf buffer) {
        if (!buffer.readBoolean()) {
            return new SyncHydraulicSelectionPayload(null);
        }

        ResourceLocation dimensionId = buffer.readResourceLocation();
        BlockPos pos = buffer.readBlockPos();
        UUID subLevelId = buffer.readBoolean() ? buffer.readUUID() : null;
        boolean creativeHydraulic = buffer.readBoolean();
        boolean giantHydraulic = buffer.readBoolean();
        return new SyncHydraulicSelectionPayload(
                new JointBindingData.Selection(dimensionId, pos, subLevelId, creativeHydraulic, giantHydraulic));
    }

    public static void handleClient(SyncHydraulicSelectionPayload payload, java.util.function.Supplier<net.minecraftforge.network.NetworkEvent.Context> ctxSupplier) {
        final net.minecraftforge.network.NetworkEvent.Context context = ctxSupplier.get();
        context.enqueueWork(() -> {
            Player player = context.getSender();
            if (player == null) {
                return;
            }
            if (payload.selection() == null) {
                PendingHydraulicSelections.clearClient(player);
            } else {
                PendingHydraulicSelections.writeClient(player, payload.selection());
            }
        });
    }

    public static void send(ServerPlayer player, @Nullable JointBindingData.Selection selection) {
        AeroUniversalJointNetwork.sendToPlayer(player, new SyncHydraulicSelectionPayload(selection));
    }
}
