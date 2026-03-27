package net.xiaoyu233.mitemod.miteite.mixin.block;

import net.minecraft.BlockTallGrass;
import net.minecraft.BlockPlant;
import net.minecraft.Material;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BlockTallGrass.class)
public class BlockLongGrassMixin extends BlockPlant {
   protected BlockLongGrassMixin(int id) {
      super(id, Material.grass);
      float size = 0.4F;
      this.setBlockBoundsForAllThreads((double) (0.5F - size), 0.0D, (double) (0.5F - size), (double) (0.5F + size), 0.800000011920929D, (double) (0.5F + size));
   }
}
