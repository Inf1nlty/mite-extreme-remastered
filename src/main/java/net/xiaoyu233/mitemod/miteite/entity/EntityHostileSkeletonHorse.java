package net.xiaoyu233.mitemod.miteite.entity;

import net.minecraft.*;
import net.xiaoyu233.mitemod.miteite.util.Constant;

public class EntityHostileSkeletonHorse extends EntityHorse implements IMob {
   private final EntityAIAttackOnCollide aiAttackOnCollide = new EntityAIAttackOnCollide(this, (double) 1.95F, true);
   private final EntityAILeapAtTarget aiLeapAtTarget = new EntityAILeapAtTarget(this, 0.4F);
   private final EntityAIAvoidEntity aiAvoidPlayer = new EntityAIAvoidEntity(this, EntityPlayer.class, 12.0F, 1.3, 1.6);

   public EntityHostileSkeletonHorse(World par1World) {
      super(par1World);
      this.setHorseType(4);
      this.tasks.clear();
      this.targetTasks.clear();
      this.tasks.addTask(1, new EntityAISwimming(this));
      this.tasks.addTask(6, new EntityAIWander(this, 1.0D));
      this.tasks.addTask(7, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
      this.tasks.addTask(7, new EntityAILookIdle(this));
      this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
      this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityPlayer.class, 0, true));
      this.tasks.addTask(3, new EntityAIGetOutOfWater(this, 1.0F));
      this.tasks.addTask(4, new EntityAIGetOutOfLava(this, 1.0F));
      this.setCombatTask();
   }

   public void onUpdate() {
      super.onUpdate();
      if(this.onServer()){
         if (this.getTicksExistedWithOffset() % 100 == 0) {
            this.setCombatTask();
            if (this.riddenByEntity == null) {
               if (this.deathTime <= 0) {
                  this.attackEntityFrom(new Damage(DamageSource.absolute, 1000F));
               }
            } else {
               if (this.riddenByEntity instanceof EntityMob) {
                  ((EntityMob) this.riddenByEntity).addPotionEffect(new PotionEffect(Potion.damageBoost.id, 120, 0));
               }
            }
         }
      }
   }

   public EntityLivingData onSpawnWithEgg(EntityLivingData par1EntityLivingData) {
      this.setHorseType(4);
      EntityLivingData par1EntityLivingData1 = new EntityHorseGroupData(4, 0);
      return par1EntityLivingData1;
   }

   private void setCombatTask() {
      this.tasks.removeTask(this.aiAvoidPlayer);
      this.tasks.removeTask(this.aiLeapAtTarget);
      this.tasks.removeTask(this.aiAttackOnCollide);
      if (this.riddenByEntity != null && this.riddenByEntity instanceof EntityLongdead) {
         if (((EntityLongdead) this.riddenByEntity).getSkeletonType() == 0) {
            this.tasks.addTask(2, this.aiAvoidPlayer);
         } else {
            this.tasks.addTask(3, this.aiLeapAtTarget);
            this.tasks.addTask(4, this.aiAttackOnCollide);
         }
      }
   }

   protected void applyEntityAttributes() {
      super.applyEntityAttributes();
      int day = this.getWorld() != null ? this.getWorld().getDayOfWorld() : 0;
      this.setEntityAttribute(SharedMonsterAttributes.followRange, 40.0F);
      this.setEntityAttribute(SharedMonsterAttributes.maxHealth, (double) 30.0F * Constant.getNormalMobModifier("Damage", day));
      this.setEntityAttribute(SharedMonsterAttributes.attackDamage, (double) 9.0F * Constant.getNormalMobModifier("Health", day));
   }

   public boolean isEntityBiologicallyAlive() {
      return false;
   }

   public boolean isFoodItem(ItemStack item_stack) {
      return false;
   }

   protected boolean isValidLightLevel() {
      return EntityMob.isValidLightLevel(this);
   }

   public boolean canMateWith(EntityAnimal par1EntityAnimal) {
      return false;
   }

   public boolean isTame() {
      return false;
   }

   public int getExperienceValue() {
      return super.getExperienceValue() * 3;
   }

   @Override
   public boolean canSpawnInShallowWater() {
      return false;
   }
}
