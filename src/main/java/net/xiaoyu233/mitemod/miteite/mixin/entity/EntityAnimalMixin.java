package net.xiaoyu233.mitemod.miteite.mixin.entity;

import net.minecraft.EntityAgeable;
import net.minecraft.EntityAnimal;
import net.minecraft.World;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(EntityAnimal.class)
public abstract class EntityAnimalMixin extends EntityAgeable {
   public EntityAnimalMixin(World par1World) {
      super(par1World);
   }

   public int getBreedExp() {
      return this.getRNG().nextInt(7) + 1;
   }
}
