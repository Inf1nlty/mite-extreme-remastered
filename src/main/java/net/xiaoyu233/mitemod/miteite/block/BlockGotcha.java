package net.xiaoyu233.mitemod.miteite.block;

import net.minecraft.*;
import net.xiaoyu233.mitemod.miteite.MITEITEMod;
import net.xiaoyu233.mitemod.miteite.creativetab.ExtremeRemasteredCreativeTabs;

public class BlockGotcha extends BlockBreakable implements IBlockWithSubtypes {
   private BlockSubtypes subtypes = new BlockSubtypes(new String[]{"black", "red", "green", "brown", "blue", "purple", "cyan", "light_gray", "gray", "pink", "lime", "yellow", "light_blue", "magenta", "orange", "white"});
   public Material gotcha_metal;

   public BlockGotcha(int par1, Material par2Material, boolean par3) {
      super(par1, "glass", par2Material, par3, (new BlockConstants()).setNeverHidesAdjacentFaces());
      this.setMaxStackSize(64);
      this.setHardness(0.0F);
      this.setCushioning(1000.0F);
      this.setMinHarvestLevel(0);
      this.setCreativeTab(ExtremeRemasteredCreativeTabs.tabBlock);
      this.setStepSound(Block.soundGlassFootstep);
      this.setLightValue(1.0F);
      this.setResistance(1000F);
   }

   @Override
   public float getCraftingDifficultyAsComponent(int metadata) {
      return 1.0E-11F;
   }

   @Override
   public boolean isAlwaysReplaceable() {
      return false;
   }

   @Override
   public boolean canBeReplacedBy(int metadata, Block other_block, int other_block_metadata) {
      return false;
   }

   @Override
   public int getRenderBlockPass() {
      return 0;
   }

   @Override
   public boolean isValidMetadata(int metadata) {
      return metadata >= 0 && metadata < 16;
   }

   @Override
   public int getBlockSubtypeUnchecked(int metadata) {
      return metadata;
   }

   @Override
   public void registerIcons(IconRegister par1IconRegister) {
      this.subtypes.setIcons(registerIcons(par1IconRegister, getTextures(), MITEITEMod.NAMESPACE + "gotcha_"));
   }

   @Override
   public Icon getIcon(int side, int metadata) {
      return this.subtypes.getIcon(getBlockSubtype(metadata));
   }

   @Override
   public String[] getTextures() {
      return this.subtypes.getTextures();
   }

   @Override
   public String[] getNames() {
      return this.subtypes.getNames();
   }

}
