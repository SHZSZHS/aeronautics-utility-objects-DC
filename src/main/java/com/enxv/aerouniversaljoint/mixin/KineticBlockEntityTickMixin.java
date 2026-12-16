package com.enxv.aerouniversaljoint.mixin;

import com.enxv.aerouniversaljoint.access.DetachedKineticSafetyGuard;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KineticBlockEntity.class)
public abstract class KineticBlockEntityTickMixin {
    @Inject(remap = false, method = "tick", at = @At("HEAD"), cancellable = true)
    private void aeronautics$skipDetachedAtHead(CallbackInfo ci) {
        KineticBlockEntity kinetic = (KineticBlockEntity) (Object) this;
        if (kinetic instanceof DetachedKineticSafetyGuard && kinetic.getLevel() == null) {
            ci.cancel();
        }
    }

    /**
     * {@code BlockEntity#level} is a vanilla field, so its name depends on the mapping set: {@code level} in a
     * development environment and {@code f_58857_} in production. Both variants are declared and made optional
     * ({@code require = 0}) because a Mixin cannot remap a target inside a method whose own name is not mapped
     * ({@code tick} is a Create method, so this injection has to stay {@code remap = false}).
     */
    @Inject(
            remap = false, method = "tick",
            require = 0,
            at = @At(
                    value = "FIELD",
                    target = "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;level:Lnet/minecraft/world/level/Level;",
                    opcode = Opcodes.GETFIELD,
                    ordinal = 1),
            cancellable = true)
    private void aeronautics$skipDetachedBeforeServerBranch(CallbackInfo ci) {
        KineticBlockEntity kinetic = (KineticBlockEntity) (Object) this;
        if (kinetic instanceof DetachedKineticSafetyGuard && kinetic.getLevel() == null) {
            ci.cancel();
        }
    }

    @Inject(
            remap = false, method = "tick",
            require = 0,
            at = @At(
                    value = "FIELD",
                    target = "Lcom/simibubi/create/content/kinetics/base/KineticBlockEntity;f_58857_:Lnet/minecraft/world/level/Level;",
                    opcode = Opcodes.GETFIELD,
                    ordinal = 1),
            cancellable = true)
    private void aeronautics$skipDetachedBeforeServerBranchProduction(CallbackInfo ci) {
        KineticBlockEntity kinetic = (KineticBlockEntity) (Object) this;
        if (kinetic instanceof DetachedKineticSafetyGuard && kinetic.getLevel() == null) {
            ci.cancel();
        }
    }
}
