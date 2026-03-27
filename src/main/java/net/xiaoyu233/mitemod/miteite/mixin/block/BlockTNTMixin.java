package net.xiaoyu233.mitemod.miteite.mixin.block;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(BlockTNT.class)
public class BlockTNTMixin extends BlockFalling {
   public BlockTNTMixin(int par1, Material material, BlockConstants constants) {
      super(par1, material, constants);
   }

   @Overwrite
   public boolean isPortable(World world, EntityLivingBase entity_living_base, int x, int y, int z) {
      return false;
   }
}
