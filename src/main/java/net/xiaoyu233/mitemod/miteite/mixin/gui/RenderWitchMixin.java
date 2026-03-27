package net.xiaoyu233.mitemod.miteite.mixin.gui;

import net.minecraft.bhv;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(bhv.class)
public class RenderWitchMixin {
   @ModifyConstant(method = {
           "drawGuiContainerBackgroundLayer(Lnet/minecraft/EntityWitch;F)V",
   }, constant = @Constant(intValue = 256))
   private static int injected(int value) {
      return 1024;
   }
}
