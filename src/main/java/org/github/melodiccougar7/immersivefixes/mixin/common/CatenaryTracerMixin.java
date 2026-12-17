package org.github.melodiccougar7.immersivefixes.mixin.common;

import blusunrize.immersiveengineering.api.wires.utils.CatenaryTracer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = CatenaryTracer.class, remap = false)
public abstract class CatenaryTracerMixin {
    @Redirect(method = "calculateIntegerIntersections()V", at = @At(value = "INVOKE", target = "Lcom/google/common/base/Preconditions;checkState(Z)V"))
    private void immersiveFixes$skipCrossingCheck(boolean expression) {}
}
