package net.xiaoyu233.mitemod.miteite.mixin.render;

import net.minecraft.Minecraft;
import net.minecraft.bfl;
import net.xiaoyu233.mitemod.miteite.block.Blocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(bfl.class)
public class RenderGlobalMixin {
   @Shadow
   private Minecraft t;

   @Inject(method = "drawGuiContainerBackgroundLayer()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/BlockLeaves;drawGuiContainerBackgroundLayer(Z)V", shift = At.Shift.AFTER))
   public void injectLeaves1Render(CallbackInfo callbackInfo) {
      Blocks.leaves1.a(this.t.u.isFancyGraphicsEnabled());
   }
}
