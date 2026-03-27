package net.xiaoyu233.mitemod.miteite.mixin.item.enchantment;

import net.minecraft.*;
import net.xiaoyu233.mitemod.miteite.item.Materials;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(EnchantmentVampiric.class)
public class EnchantmentVampiricMixin {
   @Overwrite
   public boolean canEnchantItem(Item item) {
      if (item instanceof ItemTool) {
         Material material = ((ItemTool) item).getToolMaterial();
         if (material != Materials.vibranium) {
            return false;
         }
      }

      return item instanceof ItemSword || item instanceof ItemScythe || item instanceof ItemCudgel;
   }
}
