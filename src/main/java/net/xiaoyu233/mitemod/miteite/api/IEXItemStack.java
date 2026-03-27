package net.xiaoyu233.mitemod.miteite.api;

import net.minecraft.ItemStack;
import net.xiaoyu233.mitemod.miteite.item.GemModifierTypes;

public interface IEXItemStack {

    default void setGem(ItemStack gemStack, int index) {
    }

    default int getGemMaxLevel(GemModifierTypes gemModifierTypes) {
        return 0;
    }

    default int getEnhanceTotalLevel() {
        return 0;
    }

    default float getGemMaxNumeric(GemModifierTypes gemModifierTypes) {
        return 0.0F;
    }
}
