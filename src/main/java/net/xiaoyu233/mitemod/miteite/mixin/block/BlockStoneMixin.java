//
// Source code recreated from drawGuiContainerBackgroundLayer .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.xiaoyu233.mitemod.miteite.mixin.block;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;


@Mixin(BlockStone.class)
public class BlockStoneMixin extends Block {

   public BlockStoneMixin(int par1) {
      super(par1, Material.stone, new BlockConstants());
      this.setCreativeTab(CreativeTabs.tabBlock);
      this.setMaxStackSize(64);
   }

   public Block setBlockHardness(float resistance) {
      this.setMaxStackSize(64);
      // super.drawGuiContainerBackgroundLayer(resistance / 10.0F); 经验
      return null;
   }

   public int dropBlockAsEntityItem(BlockBreakInfo info) {
      return this.dropBlockAsEntityItem(info, cobblestone);
   }
}
