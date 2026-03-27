package net.xiaoyu233.mitemod.miteite.mixin.block;

import net.minecraft.*;
import net.xiaoyu233.fml.util.ReflectHelper;
import net.xiaoyu233.mitemod.miteite.MITEITEMod;
import net.xiaoyu233.mitemod.miteite.api.IEXBlockBed;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(BlockBed.class)
public class BlockBedMixin extends Block implements IEXBlockBed {
   @Unique public int sub;
   @Shadow private Icon[] field_94472_b;
   @Shadow private Icon[] bedSideIcons;
   @Shadow private Icon[] bedTopIcons;

   protected BlockBedMixin(int par1, Material par2Material, BlockConstants constants) {
      super(par1, par2Material, constants);
   }

   @Override
   public BlockBed setSub(int sub) {
      this.sub = sub;
      return ReflectHelper.dyCast(BlockBed.class, this);
   }

   @Override
   public BlockBed setAttr(float hardness, float cushioning, String unlocalizedName, String textureName) {
      this.setHardness(hardness).setCushioning(cushioning).setUnlocalizedName(unlocalizedName);
      this.disableStats();
      this.setTextureName(textureName);
      return ReflectHelper.dyCast(BlockBed.class, this);
   }

   @Overwrite
   public void registerIcons(IconRegister par1IconRegister) {
      this.bedTopIcons = new Icon[]{par1IconRegister.registerIcon(MITEITEMod.NAMESPACE + "bed/" + this.getTextureName() + "/bed_feet_top"), par1IconRegister.registerIcon(MITEITEMod.NAMESPACE + "bed/" + this.getTextureName() + "/bed_head_top")};
      this.field_94472_b = new Icon[]{par1IconRegister.registerIcon(MITEITEMod.NAMESPACE + "bed/" + this.getTextureName() + "/bed_feet_end"), par1IconRegister.registerIcon(MITEITEMod.NAMESPACE + "bed/bed_head_end")};
      this.bedSideIcons = new Icon[]{par1IconRegister.registerIcon(MITEITEMod.NAMESPACE + "bed/" + this.getTextureName() + "/bed_feet_side"), par1IconRegister.registerIcon(MITEITEMod.NAMESPACE + "bed/" + this.getTextureName() + "/bed_head_side")};
   }

   @Shadow
   public static boolean isBlockHeadOfBed(int par0) {
      return (par0 & 8) != 0;
   }

   @Overwrite
   public int dropBlockAsEntityItem(BlockBreakInfo info) {
      if (isBlockHeadOfBed(info.getMetadata())) {
         return 0;
      } else {
         return info.wasExploded() ? this.dropBlockAsEntityItem(info, Item.stick.itemID, 0, 1, 1.5F) | this.dropBlockAsEntityItem(info, Item.silk.itemID, 0, 1, 1.5F) : this.dropBlockAsEntityItem(info, new ItemStack(Item.bed,1, this.sub));
      }
   }
}
