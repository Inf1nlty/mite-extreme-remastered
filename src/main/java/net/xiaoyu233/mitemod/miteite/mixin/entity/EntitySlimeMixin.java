package net.xiaoyu233.mitemod.miteite.mixin.entity;

import net.minecraft.EntitySlime;
import net.minecraft.World;
import net.xiaoyu233.mitemod.miteite.util.Configs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(EntitySlime.class)
public abstract class EntitySlimeMixin extends EntityCubicMixin {
   public EntitySlimeMixin(World par1World) {
      super(par1World);
   }

   @Override
   protected float getAttackDamageBonus() {
      return Configs.wenscConfig.slimeAttackDamageBonus.ConfigValue;
   }

   @Override
   @Overwrite
   public int getAttackStrengthMultiplierForType() {
      return Configs.wenscConfig.slimeAttackDamageMultiplier.ConfigValue;
   }
}
