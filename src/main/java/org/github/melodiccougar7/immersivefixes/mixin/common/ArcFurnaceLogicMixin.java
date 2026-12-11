package org.github.melodiccougar7.immersivefixes.mixin.common;

import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;
import blusunrize.immersiveengineering.common.blocks.multiblocks.logic.arcfurnace.ArcFurnaceLogic;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.github.melodiccougar7.immersivefixes.util.ArcFurnaceRecipeMemo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = ArcFurnaceLogic.class, remap = false)
public abstract class ArcFurnaceLogicMixin {
    @WrapOperation(method = "enqueueProcesses(Lblusunrize/immersiveengineering/common/blocks/multiblocks/logic/arcfurnace/ArcFurnaceLogic$State;Lnet/minecraft/world/level/Level;)V", at = @At(value = "INVOKE", target = "Lblusunrize/immersiveengineering/api/crafting/ArcFurnaceRecipe;findRecipe(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/core/NonNullList;)Lblusunrize/immersiveengineering/api/crafting/ArcFurnaceRecipe;"))
    private ArcFurnaceRecipe immersiveFixes$skipKnownMiss(Level level, ItemStack input, NonNullList<ItemStack> additives, Operation<ArcFurnaceRecipe> original, @Local(argsOnly = true) ArcFurnaceLogic.State state) {
        ArcFurnaceRecipeMemo memo = ((ArcFurnaceRecipeMemo.Holder) state).immersiveFixes$recipeMemo();
        if (memo.knownMiss(input, additives)) return null;
        ArcFurnaceRecipe recipe = original.call(level, input, additives);
        if (recipe == null) memo.remember(input);
        return recipe;
    }
}
