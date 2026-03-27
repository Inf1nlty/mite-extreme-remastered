package net.xiaoyu233.mitemod.miteite.mixin.entity.ai;

import net.minecraft.EntityLiving;
import net.minecraft.EntityAIArrowAttack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(EntityAIArrowAttack.class)
public class EntityAIArrowAttackMixin {
   @Shadow
   @Final
   private EntityLiving entityHost;

   public EntityLiving getEntityHost() {
      return entityHost;
   }
}
