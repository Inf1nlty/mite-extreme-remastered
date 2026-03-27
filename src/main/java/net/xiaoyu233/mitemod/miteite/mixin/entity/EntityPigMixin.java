package net.xiaoyu233.mitemod.miteite.mixin.entity;

import net.minecraft.EntityAgeable;
import net.minecraft.EntityPig;
import net.minecraft.World;
import net.xiaoyu233.mitemod.miteite.util.Configs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.SoftOverride;

@Mixin(EntityPig.class)
public class EntityPigMixin extends EntityLivestockMixin {
   public EntityPigMixin(World world) {
      super(world);
   }

   @Shadow
   public EntityAgeable createChild(EntityAgeable var1) {
      return null;
   }

   @SoftOverride
   public int getBreedExp() {
      return Configs.wenscConfig.breedXpPig.ConfigValue;
   }

   @Shadow
   public void produceGoods() {
   }
}
