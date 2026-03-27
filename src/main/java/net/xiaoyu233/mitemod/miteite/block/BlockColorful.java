package net.xiaoyu233.mitemod.miteite.block;

import net.minecraft.*;
import net.xiaoyu233.mitemod.miteite.MITEITEMod;
import net.xiaoyu233.mitemod.miteite.creativetab.ExtremeRemasteredCreativeTabs;

public class BlockColorful extends Blocks implements IBlockWithSubtypes {
   private BlockSubtypes subtypes = new BlockSubtypes(new String[]{"black", "red", "green", "brown", "blue", "purple", "cyan", "light_gray", "gray", "pink", "lime", "yellow", "light_blue", "magenta", "orange", "white"});

   public BlockColorful(int par1, Material par2Material) {
      super(par1, par2Material, new BlockConstants());
      this.setMaxStackSize(64);
      this.setHardness(2.0F);
      this.setCushioning(1000.0F);
      this.setResistance(20F);
      this.setCreativeTab(ExtremeRemasteredCreativeTabs.tabBlock);
      this.setStepSound(Block.soundStoneFootstep);
      this.setLightValue(0.75F);
   }

   public int dropBlockAsEntityItem(BlockBreakInfo info) {
      return this.dropBlockAsEntityItem(info, this.createStackedBlock(info.getMetadata()));
   }

   public boolean isAlwaysReplaceable() {
      return false;
   }

   public boolean canBeReplacedBy(int metadata, Block other_block, int other_block_metadata) {
      return false;
   }

   public int getRenderBlockPass() {
      return 0;
   }

   public boolean isValidMetadata(int metadata) {
      return metadata >= 0 && metadata < 16;
   }

   //    public int getBlockSubtypeUnchecked(int metadata) {
//        return metadata;
//    }
   public int getBlockSubtypeUnchecked(int metadata) {
      return metadata & 15;
   }

   public void registerIcons(IconRegister par1IconRegister) {
      this.subtypes.setIcons(this.registerIcons(par1IconRegister, this.getTextures(), MITEITEMod.NAMESPACE + "colorful/colorful_"));
   }

   public Icon getIcon(int side, int metadata) {
      return this.subtypes.getIcon(this.getBlockSubtype(metadata));
   }

   public String[] getTextures() {
      return this.subtypes.getTextures();
   }

   public String[] getNames() {
      return this.subtypes.getNames();
   }
}
