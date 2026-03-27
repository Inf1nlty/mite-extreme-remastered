package net.xiaoyu233.mitemod.miteite.mixin.block;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BlockAnvil.class)
public class BlockAnvilMixin extends BlockFalling {
   public BlockAnvilMixin(int par1, Material material, BlockConstants constants) {
      super(par1, material, constants);
   }

   public float getCraftingDifficultyAsComponent(int metadata) {
      return this.blockMaterial.isMetal() ? ItemIngot.getCraftingDifficultyAsComponent(this.blockMaterial) * 31.0F : ItemRock.getCraftingDifficultyAsComponent(this.blockMaterial) * (float) (this.blockMaterial == Material.quartz ? 16 : 31);
   }
}
