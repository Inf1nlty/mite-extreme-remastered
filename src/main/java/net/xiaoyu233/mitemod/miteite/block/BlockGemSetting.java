package net.xiaoyu233.mitemod.miteite.block;

import net.minecraft.*;
import net.xiaoyu233.mitemod.miteite.MITEITEMod;
import net.xiaoyu233.mitemod.miteite.tileentity.TileEntityGemSetting;

public class BlockGemSetting extends BlockDirectional implements ITileEntityProvider {

   public Icon iconTop;
   public Icon iconFront;


   public BlockGemSetting(int par1, Material par2Material, BlockConstants constants) {
      super(par1, par2Material, constants);
      this.setHardness(BlockHardness.workbench);
      this.setStepSound(soundWoodFootstep);
      this.setCreativeTab(CreativeTabs.tabDecorations);
      this.setMaxStackSize(1);
      this.setLightOpacity(0);
   }

   public String getMetadataNotes() {
      String[] array = new String[4];

      for (int i = 0; i < array.length; ++i) {
         array[i] = i + 2 + "=" + this.getDirectionFacing(i + 2).getDescriptor(true);
      }

      return StringHelper.implode(array, ", ", true, false);
   }

   public boolean isValidMetadata(int metadata) {
      return metadata > 1 && metadata < 6;
   }

   @Override
   public boolean canBeReplacedBy(int metadata, Block other_block, int other_block_metadata) {
      return false;
   }

   @Override
   public void registerIcons(IconRegister par1IconRegister) {
      this.blockIcon = par1IconRegister.registerIcon(MITEITEMod.NAMESPACE + "gem_setting/tool_armor_setting/side");
      this.iconFront = par1IconRegister.registerIcon(MITEITEMod.NAMESPACE + "gem_setting/tool_armor_setting/front");
      this.iconTop = par1IconRegister.registerIcon(MITEITEMod.NAMESPACE + "gem_setting/tool_armor_setting/top");
   }

   @Override
   public boolean isPortable(World world, EntityLivingBase entity_living_base, int x, int y, int z) {
      return true;
   }


   public float getCraftingDifficultyAsComponent(int metadata) {
      return -1.0F;
   }

   @Override
   public void breakBlock(World world, int x, int y, int z, int block_id, int metadata) {
      super.breakBlock(world, x, y, z, block_id, metadata);
      world.removeBlockTileEntity(x, y, z);
   }

   //    public Icon getIcon(int side, int meta) {
//        return side == 1
//                ? this.iconTop
//                : (side == 0 ? this.iconTop
//                : (side != meta ? this.blockIcon
//                : this.iconFront));
//    }
   public final EnumDirection getDirectionFacing(int metadata) {
      return this.getDirectionFacingStandard6(metadata, false);
   }

   public int getMetadataForDirectionFacing(int metadata, EnumDirection direction) {
      return direction.isNorth() ? 2 : (direction.isSouth() ? 3 : (direction.isWest() ? 4 : (direction.isEast() ? 5 : -1)));
   }

   public Icon getIcon(int side, int meta) {
      return side == 1 ? this.iconTop : (side == 0 ? this.iconTop : (side != meta ? this.blockIcon : this.iconFront));
   }

   public TileEntity createNewTileEntity(World par1World) {
      return new TileEntityGemSetting();
   }

   public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, EnumFace face, float offset_x, float offset_y, float offset_z) {
      if (player.onServer() && world.isAirOrPassableBlock(x, y + 1, z, false)) {
         TileEntityGemSetting tile_entity = (TileEntityGemSetting) world.getBlockTileEntity(x, y, z);
         if (tile_entity != null && !tile_entity.isUsing) {
            tile_entity.isUsing = true;
            ((IEXPlayer) player).displayGUIGemSetting(tile_entity);
         }
      }
      return true;
   }
}
