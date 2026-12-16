package com.enxv.aerouniversaljoint.network;

import com.enxv.aerouniversaljoint.content.UniversalJointBlockEntity;
import com.enxv.aerouniversaljoint.content.UniversalJointMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;

public record SetJointSpeedRatioPayload(BlockPos pos, float ratio) {

    public static void encode(SetJointSpeedRatioPayload payload, FriendlyByteBuf buffer) {
        buffer.writeBlockPos(payload.pos());
        buffer.writeFloat(payload.ratio());
    }

    public static SetJointSpeedRatioPayload decode(FriendlyByteBuf buffer) {
        return new SetJointSpeedRatioPayload(buffer.readBlockPos(), buffer.readFloat());
    }

    public static void handleServer(SetJointSpeedRatioPayload payload, java.util.function.Supplier<net.minecraftforge.network.NetworkEvent.Context> ctxSupplier) {
        final net.minecraftforge.network.NetworkEvent.Context context = ctxSupplier.get();
        context.enqueueWork(() -> {
            Player player = context.getSender();
            if (!(player.containerMenu instanceof UniversalJointMenu menu) || !menu.getBlockPos().equals(payload.pos())) {
                return;
            }

            if (player.level().getBlockEntity(payload.pos()) instanceof UniversalJointBlockEntity joint) {
                joint.setSpeedRatio(payload.ratio());
            }
        });
        context.setPacketHandled(true);
    }
}
