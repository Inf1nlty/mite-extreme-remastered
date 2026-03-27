package net.xiaoyu233.mitemod.miteite.mixin.item;

import net.minecraft.ItemWorldMap;
import net.minecraft.ali;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemWorldMap.class)
public class ItemWorldMapMixin {
   @ModifyVariable(method = "updateMapData", at = @At(value = "STORE", ordinal = 0))
   private int[] fixRendering(int[] a){
      return new int[2048];
   }
}
