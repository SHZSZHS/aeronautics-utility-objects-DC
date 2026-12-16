package com.enxv.aerouniversaljoint.network;

import com.enxv.aerouniversaljoint.content.HydraulicConnectionHeadBlockEntity;
import com.enxv.aerouniversaljoint.content.HydraulicConnectionHeadMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;

public record SetHydraulicHingeLimitsPayload(BlockPos pos, int minAngle, int maxAngle) {

    public static void encode(SetHydraulicHingeLimitsPayload payload, FriendlyByteBuf buffer) {
        buffer.writeBlockPos(payload.pos());
        buffer.writeVarInt(payload.minAngle());
        buffer.writeVarInt(payload.maxAngle());
    }

    public static SetHydraulicHingeLimitsPayload decode(FriendlyByteBuf buffer) {
        return new SetHydraulicHingeLimitsPayload(buffer.readBlockPos(), buffer.readVarInt(), buffer.readVarInt());
    }

    public static void handleServer(SetHydraulicHingeLimitsPayload payload, java.util.function.Supplier<net.minecraftforge.network.NetworkEvent.Context> ctxSupplier) {
        final net.minecraftforge.network.NetworkEvent.Context context = ctxSupplier.get();
        context.enqueueWork(() -> {
            Player player = context.getSender();
            if (!(player.containerMenu instanceof HydraulicConnectionHeadMenu menu)
                    || menu.isRodSettingsMode() || !menu.getBlockPos().equals(payload.pos())
                    || !menu.isBrassHingeHead()) {
                return;
            }
            HydraulicConnectionHeadBlockEntity head = menu.getBlockEntity();
            if (head != null) {
                head.setHingeAngleLimits(payload.minAngle(), payload.maxAngle());
            }
        });
        context.setPacketHandled(true);
    }
}
