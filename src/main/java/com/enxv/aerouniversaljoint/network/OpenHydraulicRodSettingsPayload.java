package com.enxv.aerouniversaljoint.network;

import com.enxv.aerouniversaljoint.content.HydraulicConnectionHeadBlockEntity;
import com.enxv.aerouniversaljoint.content.HydraulicRodInteraction;
import com.enxv.aerouniversaljoint.util.SubLevelReferenceHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;
import java.util.UUID;

public record OpenHydraulicRodSettingsPayload(BlockPos pos, @Nullable UUID subLevelId) {

    public static void encode(OpenHydraulicRodSettingsPayload payload, FriendlyByteBuf buffer) {
        buffer.writeBlockPos(payload.pos());
        buffer.writeBoolean(payload.subLevelId() != null);
        if (payload.subLevelId() != null) buffer.writeUUID(payload.subLevelId());
    }

    public static OpenHydraulicRodSettingsPayload decode(FriendlyByteBuf buffer) {
        return new OpenHydraulicRodSettingsPayload(buffer.readBlockPos(),
                buffer.readBoolean() ? buffer.readUUID() : null);
    }

    public static void handleServer(OpenHydraulicRodSettingsPayload payload, java.util.function.Supplier<net.minecraftforge.network.NetworkEvent.Context> ctxSupplier) {
        final net.minecraftforge.network.NetworkEvent.Context context = ctxSupplier.get();
        context.enqueueWork(() -> {
            Player player = context.getSender();
            BlockEntity blockEntity = SubLevelReferenceHelper.resolveBlockEntityFast(player.level(), payload.pos(), payload.subLevelId());
            if (!(blockEntity instanceof HydraulicConnectionHeadBlockEntity head)
                    || !head.hasLink()) {
                return;
            }
            if (!HydraulicRodInteraction.isTarget(player, head)) {
                return;
            }
            com.enxv.aerouniversaljoint.content.HydraulicConnectionHeadMenu.open(player, head, true);
        });
        context.setPacketHandled(true);
    }
}
