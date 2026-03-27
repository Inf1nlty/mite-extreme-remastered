package net.xiaoyu233.mitemod.miteite.mixin.entity;

import net.minecraft.EntitySheep;
import net.minecraft.World;
import net.xiaoyu233.mitemod.miteite.util.Configs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.SoftOverride;

@Mixin(EntitySheep.class)
public abstract class EntitySheepMixin extends EntityLivestockMixin {
   public EntitySheepMixin(World world) {
      super(world);
   }

   @SoftOverride
   public int getBreedExp() {
      return Configs.wenscConfig.breedXpSheep.ConfigValue;
   }
}
