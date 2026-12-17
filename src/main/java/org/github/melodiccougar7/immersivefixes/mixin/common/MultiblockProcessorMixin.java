package org.github.melodiccougar7.immersivefixes.mixin.common;

import blusunrize.immersiveengineering.common.blocks.multiblocks.process.MultiblockProcessor;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.github.melodiccougar7.immersivefixes.util.ChunkDirty;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(value = MultiblockProcessor.class, remap = false)
public abstract class MultiblockProcessorMixin {
    @WrapOperation(method = "tickServer(Lblusunrize/immersiveengineering/common/blocks/multiblocks/process/ProcessContext;Lblusunrize/immersiveengineering/api/multiblocks/blocks/env/IMultiblockLevel;Z)Z", at = @At(value = "INVOKE", target = "Ljava/lang/Runnable;run()V"), slice = @Slice(from = @At(value = "FIELD", opcode = Opcodes.GETFIELD, target = "Lblusunrize/immersiveengineering/common/blocks/multiblocks/process/MultiblockProcessor;markDirty:Ljava/lang/Runnable;")))
    private void immersiveFixes$saveOnlyAfterTick(Runnable markDirty, Operation<Void> original) {
        if (markDirty instanceof ChunkDirty.MasterDirty master) ChunkDirty.mark(master.be());
        else original.call(markDirty);
    }
}
