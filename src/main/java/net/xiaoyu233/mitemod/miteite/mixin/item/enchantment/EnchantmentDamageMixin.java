package net.xiaoyu233.mitemod.miteite.mixin.item.enchantment;

import net.minecraft.*;
import net.xiaoyu233.mitemod.miteite.item.Materials;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(EnchantmentDamage.class)
public abstract class EnchantmentDamageMixin extends Enchantment {
   protected EnchantmentDamageMixin(int id, EnumRarity rarity, int difficulty) {
      super(id, rarity, difficulty);
   }

   public boolean canEnchantItem(Item item) {
      if (this != Enchantment.sharpness) {
         // 截肢杀手
         if (this == Enchantment.baneOfArthropods) {
            return item instanceof ItemSword;
         } else if (this != Enchantment.smite) {
            return false;
            // 亡灵杀手
         } else {
            return item.getClass() == ItemWarHammer.class || (item.getHardestMetalMaterial() == Materials.vibranium && item instanceof ItemCudgel); // 这里是继承类，不能直接判==
         }
      } else {
         return item instanceof ItemSword || item.getClass() == ItemBattleAxe.class || item instanceof ItemScythe || item instanceof ItemCudgel;
      }
   }

   @Shadow
   public String getNameSuffix() {
      return null;
   }

   public int getNumLevelsForVibranium() {
      return 7;
   }

   public boolean isCompatibleWith(Enchantment enchantment, Item item) {
      return item.getHardestMetalMaterial() == Materials.vibranium ? enchantment != this : !(enchantment instanceof EnchantmentDamage);
   }

   @Shadow
   public boolean isOnCreativeTab(CreativeTabs creativeModeTab) {
      return false;
   }
}
