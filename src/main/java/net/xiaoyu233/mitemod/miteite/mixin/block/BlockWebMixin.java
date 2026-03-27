package net.xiaoyu233.mitemod.miteite.mixin.block;

import net.minecraft.*;
import net.xiaoyu233.mitemod.miteite.entity.EntityZombieBoss;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(BlockWeb.class)
public class BlockWebMixin extends Block {
   protected BlockWebMixin(int par1, Material par2Material, BlockConstants constants) {
      super(par1, par2Material, constants);
   }

   @Overwrite
   public void onEntityCollidedWithBlock(World par1World, int par2, int par3, int par4, Entity par5Entity) {
      if (!(par5Entity instanceof EntityZombieBoss)) {
         par5Entity.setInWeb();
      }
   }
}
