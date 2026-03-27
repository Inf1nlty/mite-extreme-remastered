package net.xiaoyu233.mitemod.miteite.api;

import net.minecraft.Damage;
import net.minecraft.EntityDamageResult;
import net.minecraft.EntityPlayer;
import net.xiaoyu233.mitemod.miteite.item.GemModifierTypes;
import net.xiaoyu233.mitemod.miteite.tileentity.TileEntityGemSetting;

public interface IEXPlayer {
    default void displayGUIGemSetting(TileEntityGemSetting tileEntityGemSetting) {
        throw new AssertionError("should impl in mixins");
    }

    default void setOp(boolean op) {
    }

    default boolean isOp() {
        return false;
    }

    default float getGemSumNumeric(GemModifierTypes gemModifierTypes) {
        return 0.0F;
    }

    default int getGemSumLevel(GemModifierTypes gemModifierTypes) {
        return 0;
    }

    default void checkForAfterDamageEX(Damage damage, EntityDamageResult result) {
    }

    default int getSpawnStoneX() {
        return 0;
    }

    default int getSpawnStoneY() {
        return 0;
    }

    default int getSpawnStoneZ() {
        return 0;
    }

    default int getSpawnStoneWorldId() {
        return 0;
    }

    default void setSpawnStoneWorldId(int worldId) {
    }

    default void setSpawnStoneX(int x) {
    }

    default void setSpawnStoneY(int y) {
    }

    default void setSpawnStoneZ(int z) {
    }

    InventoryJewelry getInventoryJewelry();

    static InventoryJewelry getInventoryJewelryStatic(EntityPlayer player) {
        return player.getInventoryJewelry();
    }

    default boolean getOpenFireworkShow() {
        return false;
    }

    default void setOpenFireworkShow(boolean isOpenFireworkShow) {
    }

    default void setBossResetDamageBoostCounter(int bossResetDamageBoostCounter) {
    }

    default int getIsAttackByBossCounter() {
        return 0;
    }

    default void setIsAttackByBossCounter(int isAttackByBossCounter) {
    }

    default int getDynamicCoreLevel() {
        return 0;
    }
}