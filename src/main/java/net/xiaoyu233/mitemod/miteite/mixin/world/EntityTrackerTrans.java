package net.xiaoyu233.mitemod.miteite.mixin.world;

import net.minecraft.*;
import net.xiaoyu233.mitemod.miteite.entity.EntityGrenade;
import net.xiaoyu233.mitemod.miteite.entity.EntityRideMarker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Set;

@Mixin(EntityTracker.class)
public class EntityTrackerMixin {
   @Shadow
   private Set trackedEntities;

   @Shadow
   public void addEntityToTracker(Entity par1Entity, int par2, int par3, boolean par4) {
   }

   @Shadow
   public void addEntityToTracker(Entity par1Entity, int par2, int par3) {
   }

   @Overwrite
   public void trackEntity(Entity par1Entity) {
      if (par1Entity instanceof ServerPlayer) {
         this.addEntityToTracker(par1Entity, 512, 2);
         ServerPlayer var2 = (ServerPlayer) par1Entity;

         for (Object myEntity : this.trackedEntities) {
            EntityTrackerEntry var4 = (EntityTrackerEntry) myEntity;
            if (var4.myEntity != var2) {
               var4.updatePlayerEntity(var2);
            }
         }
      } else if (par1Entity instanceof EntityFishHook) {
         this.addEntityToTracker(par1Entity, 64, 5, true);
      } else if (par1Entity instanceof EntityArrow) {
         this.addEntityToTracker(par1Entity, 64, 20, false);
      } else if (par1Entity instanceof EntitySmallFireball) {
         this.addEntityToTracker(par1Entity, 64, 10, false);
      } else if (par1Entity instanceof EntityFireball) {
         this.addEntityToTracker(par1Entity, 64, 10, false);
      } else if (par1Entity instanceof EntitySnowball) {
         this.addEntityToTracker(par1Entity, 64, 10, true);
      } else if (par1Entity instanceof EntityEnderPearl) {
         this.addEntityToTracker(par1Entity, 64, 10, true);
      } else if (par1Entity instanceof EntityEnderEye) {
         this.addEntityToTracker(par1Entity, 64, 4, true);
      } else if (par1Entity instanceof EntityEgg) {
         this.addEntityToTracker(par1Entity, 64, 10, true);
      } else if (par1Entity instanceof EntityBrick) {
         this.addEntityToTracker(par1Entity, 64, 10, true);
      } else if (par1Entity instanceof EntityWeb) {
         this.addEntityToTracker(par1Entity, 64, 10, true);
      } else if (par1Entity instanceof EntityGelatinousSphere) {
         this.addEntityToTracker(par1Entity, 64, 10, true);
      } else if (par1Entity instanceof EntityGrenade) {
         this.addEntityToTracker(par1Entity, 64, 10, true);
      } else if (par1Entity instanceof EntityPotion) {
         this.addEntityToTracker(par1Entity, 64, 10, true);
      } else if (par1Entity instanceof EntityExpBottle) {
         this.addEntityToTracker(par1Entity, 64, 10, true);
      } else if (par1Entity instanceof EntityFireworkRocket) {
         this.addEntityToTracker(par1Entity, 64, 10, true);
      } else if (par1Entity instanceof EntityItem) {
         this.addEntityToTracker(par1Entity, 64, 20, true);
      } else if (par1Entity instanceof EntityMinecart) {
         this.addEntityToTracker(par1Entity, 80, 3, true);
      } else if (par1Entity instanceof EntityBoat) {
         this.addEntityToTracker(par1Entity, 80, 3, true);
      } else if (par1Entity instanceof EntitySquid) {
         this.addEntityToTracker(par1Entity, 64, 3, true);
      } else if (par1Entity instanceof EntityWither) {
         this.addEntityToTracker(par1Entity, 80, 3, false);
      } else if (par1Entity instanceof EntityBat) {
         this.addEntityToTracker(par1Entity, 80, 3, false);
      } else if (par1Entity instanceof IAnimals) {
         this.addEntityToTracker(par1Entity, 80, 3, true);
      } else if (par1Entity instanceof EntityDragon) {
         this.addEntityToTracker(par1Entity, 160, 3, true);
      } else if (par1Entity instanceof EntityTNTPrimed) {
         this.addEntityToTracker(par1Entity, 160, 10, true);
      } else if (par1Entity instanceof EntityFallingSand) {
         this.addEntityToTracker(par1Entity, 160, 20, true);
      } else if (par1Entity instanceof EntityHanging) {
         this.addEntityToTracker(par1Entity, 160, Integer.MAX_VALUE, false);
      } else if (par1Entity instanceof EntityXPOrb) {
         this.addEntityToTracker(par1Entity, 160, 20, true);
      } else if (par1Entity instanceof EntityEnderCrystal) {
         this.addEntityToTracker(par1Entity, 256, Integer.MAX_VALUE, false);
      } else if (par1Entity instanceof EntityRideMarker) {
         this.addEntityToTracker(par1Entity, 80, 3, true);
      }

   }
}
