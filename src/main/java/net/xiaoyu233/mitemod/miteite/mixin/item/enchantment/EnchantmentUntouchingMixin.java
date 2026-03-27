package net.xiaoyu233.mitemod.miteite.mixin.item.enchantment;

import net.minecraft.*;
import net.xiaoyu233.mitemod.miteite.item.enchantment.Enchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(EnchantmentUntouching.class)
public class EnchantmentUntouchingMixin extends Enchantment {
   protected EnchantmentUntouchingMixin(int id, EnumRarity rarity, int difficulty) {
      super(id, rarity, difficulty);
   }

   @Overwrite
   public boolean canApplyTogether(Enchantment par1Enchantment) {
      return (super.canApplyTogether(par1Enchantment) && par1Enchantment.effectId != fortune.effectId && par1Enchantment.effectId != Enchantments.enchantmentChain.effectId);
   }

   @Shadow
   public String getNameSuffix() {
      return null;
   }

   @Shadow
   public boolean canEnchantItem(Item item) {
      return false;
   }

   @Shadow
   public boolean isOnCreativeTab(CreativeTabs creativeModeTab) {
      return false;
   }
}
