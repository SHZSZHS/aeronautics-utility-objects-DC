package com.enxv.aerouniversaljoint.network;

import com.enxv.aerouniversaljoint.content.HydraulicConnectionHeadBlockEntity;
import com.enxv.aerouniversaljoint.content.HydraulicConnectionHeadMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;

public record SetHydraulicSettingsPayload(BlockPos pos, int stretchResistance, boolean freeMode,
                                           int expectedLengthTenths, int returnForce,
                                           int redstoneMinLengthTenths,
                                           int redstoneMaxLengthTenths) {

    public static void encode(SetHydraulicSettingsPayload payload, FriendlyByteBuf buffer) {
        buffer.writeBlockPos(payload.pos());
        buffer.writeVarInt(payload.stretchResistance());
        buffer.writeBoolean(payload.freeMode());
        buffer.writeVarInt(payload.expectedLengthTenths());
        buffer.writeVarInt(payload.returnForce());
        buffer.writeVarInt(payload.redstoneMinLengthTenths());
        buffer.writeVarInt(payload.redstoneMaxLengthTenths());
    }

    public static SetHydraulicSettingsPayload decode(FriendlyByteBuf buffer) {
        return new SetHydraulicSettingsPayload(
                buffer.readBlockPos(),
                buffer.readVarInt(),
                buffer.readBoolean(),
                buffer.readVarInt(),
                buffer.readVarInt(),
                buffer.readVarInt(),
                buffer.readVarInt());
    }

    public static void handleServer(SetHydraulicSettingsPayload payload, java.util.function.Supplier<net.minecraftforge.network.NetworkEvent.Context> ctxSupplier) {
        final net.minecraftforge.network.NetworkEvent.Context context = ctxSupplier.get();
        context.enqueueWork(() -> {
            Player player = context.getSender();
            if (!(player.containerMenu instanceof HydraulicConnectionHeadMenu menu)
                    || !menu.isRodSettingsMode() || !menu.getBlockPos().equals(payload.pos())) {
                return;
            }

            HydraulicConnectionHeadBlockEntity head = menu.getBlockEntity();
            if (head != null) {
                if (head.isCreativeLink()) {
                    head.setSettingsAndMirror(0, false, payload.expectedLengthTenths(), 0);
                    head.setRedstoneLengthRangeAndMirror(payload.redstoneMinLengthTenths(), payload.redstoneMaxLengthTenths());
                    return;
                }
                if (head.isExpectedLengthControlledByRegulator()) {
                    head.setSettingsAndMirror(payload.stretchResistance(), false,
                            head.getExpectedLengthTenths(), payload.returnForce());
                    head.setRedstoneLengthRangeAndMirror(payload.redstoneMinLengthTenths(), payload.redstoneMaxLengthTenths());
                    return;
                }

                head.setSettingsAndMirror(payload.stretchResistance(), payload.freeMode(),
                        payload.expectedLengthTenths(), payload.returnForce());
                head.setRedstoneLengthRangeAndMirror(payload.redstoneMinLengthTenths(), payload.redstoneMaxLengthTenths());
            }
        });
        context.setPacketHandled(true);
    }
}
