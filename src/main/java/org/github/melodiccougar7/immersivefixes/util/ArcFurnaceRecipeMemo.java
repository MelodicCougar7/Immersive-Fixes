package org.github.melodiccougar7.immersivefixes.util;

import blusunrize.immersiveengineering.api.crafting.cache.CachedRecipeList;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;

public final class ArcFurnaceRecipeMemo {
    private static final int MAX_MISSES = 12;
    private final List<ItemStack> misses = new ArrayList<>();
    private final List<ItemStack> additives = new ArrayList<>();
    private int reloadCount = CachedRecipeList.INVALID_RELOAD_COUNT;

    public boolean knownMiss(ItemStack input, NonNullList<ItemStack> currentAdditives) {
        if (reloadCount != CachedRecipeList.getReloadCount() || !sameAdditives(currentAdditives)) reset(currentAdditives);
        for (ItemStack miss : misses) {
            if (ItemStack.matches(miss, input)) return true;
        }
        return false;
    }

    public void remember(ItemStack input) {
        if (misses.size() == MAX_MISSES) misses.clear();
        misses.add(input.copy());
    }

    private boolean sameAdditives(NonNullList<ItemStack> currentAdditives) {
        if (currentAdditives.size() != additives.size()) return false;
        for (int i = 0; i < additives.size(); i++) {
            if (!ItemStack.matches(additives.get(i), currentAdditives.get(i))) return false;
        }
        return true;
    }

    private void reset(NonNullList<ItemStack> currentAdditives) {
        misses.clear();
        additives.clear();
        for (ItemStack additive : currentAdditives) additives.add(additive.copy());
        reloadCount = CachedRecipeList.getReloadCount();
    }

    public interface Holder {
        ArcFurnaceRecipeMemo immersiveFixes$recipeMemo();
    }
}
