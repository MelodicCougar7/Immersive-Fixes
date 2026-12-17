package org.github.melodiccougar7.immersivefixes.mixin.common;

import blusunrize.immersiveengineering.common.blocks.multiblocks.logic.arcfurnace.ArcFurnaceLogic;
import org.github.melodiccougar7.immersivefixes.util.ArcFurnaceRecipeMemo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value = ArcFurnaceLogic.State.class, remap = false)
public abstract class ArcFurnaceLogicStateMixin implements ArcFurnaceRecipeMemo.Holder {
    @Unique
    private final ArcFurnaceRecipeMemo immersiveFixes$recipeMemo = new ArcFurnaceRecipeMemo();

    @Override
    public ArcFurnaceRecipeMemo immersiveFixes$recipeMemo() {
        return immersiveFixes$recipeMemo;
    }
}
