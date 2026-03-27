package net.xiaoyu233.mitemod.miteite.api;

import net.minecraft.BlockBed;

public interface IEXBlockBed {

    default BlockBed setSub(int sub) {
        return null;
    }

    default BlockBed setAttr(float hardness, float cushioning, String unlocalizedName, String textureName) {
        return null;
    }
}
