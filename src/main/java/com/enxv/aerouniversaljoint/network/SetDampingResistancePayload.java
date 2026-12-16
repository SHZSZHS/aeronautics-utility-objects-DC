package com.enxv.aerouniversaljoint.network;

import com.enxv.aerouniversaljoint.content.DampingStressBearingBlockEntity;
import com.enxv.aerouniversaljoint.content.DampingStressBearingMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;

public record SetDampingResistancePayload(BlockPos pos, int value) {

    public static void encode(SetDampingResistancePayload payload, FriendlyByteBuf buffer) {
        buffer.writeBlockPos(payload.pos());
        buffer.writeVarInt(payload.value());
    }

    public static SetDampingResistancePayload decode(FriendlyByteBuf buffer) {
        return new SetDampingResistancePayload(buffer.readBlockPos(), buffer.readVarInt());
    }

    public static void handleServer(SetDampingResistancePayload payload, java.util.function.Supplier<net.minecraftforge.network.NetworkEvent.Context> ctxSupplier) {
        final net.minecraftforge.network.NetworkEvent.Context context = ctxSupplier.get();
        context.enqueueWork(() -> {
            Player player = context.getSender();
            if (!(player.containerMenu instanceof DampingStressBearingMenu menu) || !menu.getBlockPos().equals(payload.pos())) {
                return;
            }

            if (player.level().getBlockEntity(payload.pos()) instanceof DampingStressBearingBlockEntity bearing) {
                bearing.setResistanceValue(payload.value());
            }
        });
        context.setPacketHandled(true);
    }
}
