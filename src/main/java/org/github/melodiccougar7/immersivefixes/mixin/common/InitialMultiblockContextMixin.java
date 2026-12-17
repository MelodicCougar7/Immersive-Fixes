package org.github.melodiccougar7.immersivefixes.mixin.common;

import blusunrize.immersiveengineering.common.blocks.multiblocks.blockimpl.InitialMultiblockContext;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.github.melodiccougar7.immersivefixes.util.ChunkDirty;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = InitialMultiblockContext.class, remap = false)
public abstract class InitialMultiblockContextMixin {
    @Shadow
    @Final
    private BlockEntity masterBE;

    @Inject(method = "getMarkDirtyRunnable()Ljava/lang/Runnable;", at = @At("HEAD"), cancellable = true)
    private void immersiveFixes$taggedMarkDirty(CallbackInfoReturnable<Runnable> cir) {
        cir.setReturnValue(new ChunkDirty.MasterDirty(masterBE));
    }
}
