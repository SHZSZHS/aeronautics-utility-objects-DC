package com.enxv.aerouniversaljoint.network;

import com.enxv.aerouniversaljoint.content.HydraulicConnectionHeadBlockEntity;
import com.enxv.aerouniversaljoint.content.HydraulicConnectionHeadMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;

/** Dedicated settings packet for the giant hydraulic cylinder. */
public record SetGiantHydraulicSettingsPayload(BlockPos pos, int flowLitresPerMinute, boolean vented,
                                                int targetLengthTenths, int pressureBar,
                                                int redstoneMinLengthTenths,
                                                int redstoneMaxLengthTenths) {

    public static void encode(SetGiantHydraulicSettingsPayload payload, FriendlyByteBuf buffer) {
        buffer.writeBlockPos(payload.pos());
        buffer.writeVarInt(payload.flowLitresPerMinute());
        buffer.writeBoolean(payload.vented());
        buffer.writeVarInt(payload.targetLengthTenths());
        buffer.writeVarInt(payload.pressureBar());
        buffer.writeVarInt(payload.redstoneMinLengthTenths());
        buffer.writeVarInt(payload.redstoneMaxLengthTenths());
    }

    public static SetGiantHydraulicSettingsPayload decode(FriendlyByteBuf buffer) {
        return new SetGiantHydraulicSettingsPayload(buffer.readBlockPos(), buffer.readVarInt(), buffer.readBoolean(),
                buffer.readVarInt(), buffer.readVarInt(), buffer.readVarInt(), buffer.readVarInt());
    }

    public static void handleServer(SetGiantHydraulicSettingsPayload payload, java.util.function.Supplier<net.minecraftforge.network.NetworkEvent.Context> ctxSupplier) {
        final net.minecraftforge.network.NetworkEvent.Context context = ctxSupplier.get();
        context.enqueueWork(() -> {
            Player player = context.getSender();
            if (!(player.containerMenu instanceof HydraulicConnectionHeadMenu menu)
                    || !menu.isRodSettingsMode() || !menu.getBlockPos().equals(payload.pos())) {
                return;
            }
            HydraulicConnectionHeadBlockEntity head = menu.getBlockEntity();
            if (head != null && head.isGiantHydraulicLink()) {
                head.setGiantHydraulicSettingsAndMirror(payload.flowLitresPerMinute(), payload.vented(),
                        payload.targetLengthTenths(), payload.pressureBar(), payload.redstoneMinLengthTenths(),
                        payload.redstoneMaxLengthTenths());
            }
        });
        context.setPacketHandled(true);
    }
}
