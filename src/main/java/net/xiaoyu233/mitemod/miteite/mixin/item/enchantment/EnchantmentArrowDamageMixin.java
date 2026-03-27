package net.xiaoyu233.mitemod.miteite.mixin.item.enchantment;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(EnchantmentArrowDamage.class)
public class EnchantmentArrowDamageMixin extends Enchantment {
   protected EnchantmentArrowDamageMixin(int id, EnumRarity rarity, int difficulty) {
      super(id, rarity, difficulty);
   }

   @Shadow
   public String getNameSuffix() {
      return null;
   }

   @Shadow
   public boolean canEnchantItem(Item item) {
      return false;
   }

   public int getNumLevelsForVibranium() {
      return 7;
   }

   @Shadow
   public boolean isOnCreativeTab(CreativeTabs creativeModeTab) {
      return false;
   }
}
