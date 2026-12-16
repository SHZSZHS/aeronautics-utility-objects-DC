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

/** Server-authoritative instant rod removal from the client-side visual hit target. */
public record BreakHydraulicRodPayload(BlockPos pos, @Nullable UUID subLevelId) {

    public static void encode(BreakHydraulicRodPayload payload, FriendlyByteBuf buffer) {
        buffer.writeBlockPos(payload.pos());
        buffer.writeBoolean(payload.subLevelId() != null);
        if (payload.subLevelId() != null) buffer.writeUUID(payload.subLevelId());
    }

    public static BreakHydraulicRodPayload decode(FriendlyByteBuf buffer) {
        return new BreakHydraulicRodPayload(buffer.readBlockPos(),
                buffer.readBoolean() ? buffer.readUUID() : null);
    }

    public static void handleServer(BreakHydraulicRodPayload payload, java.util.function.Supplier<net.minecraftforge.network.NetworkEvent.Context> ctxSupplier) {
        final net.minecraftforge.network.NetworkEvent.Context context = ctxSupplier.get();
        context.enqueueWork(() -> {
            Player player = context.getSender();
            BlockEntity blockEntity = SubLevelReferenceHelper.resolveBlockEntityFast(player.level(), payload.pos(), payload.subLevelId());
            if (!(blockEntity instanceof HydraulicConnectionHeadBlockEntity head)
                    || !head.hasLink() || !HydraulicRodInteraction.isTarget(player, head)) {
                return;
            }
            head.detachLink();
        });
        context.setPacketHandled(true);
    }
}
