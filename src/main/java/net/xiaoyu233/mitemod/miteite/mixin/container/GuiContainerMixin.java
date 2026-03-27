package net.xiaoyu233.mitemod.miteite.mixin.container;

import net.minecraft.*;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

@Mixin(GuiContainer.class)
public abstract class GuiContainerMixin extends GuiScreen {

   @Shadow
   protected static RenderItem itemRenderer = new RenderItem();
   @Shadow
   public Container inventorySlots;
   @Shadow
   protected int guiLeft;
   @Shadow
   protected int guiTop;
   @Shadow
   private Slot theSlot;
   @Shadow
   private Slot clickedSlot;
   @Shadow
   private boolean isRightMouseClick;
   @Shadow
   private ItemStack draggedStack;
   @Shadow
   private int field_85049_r;
   @Shadow
   private int field_85048_s;
   @Shadow
   private Slot returningStackDestSlot;
   @Shadow
   private long returningStackTime;
   @Shadow
   private ItemStack returningStack;
   @Shadow
   protected final Set field_94077_p = new HashSet();
   @Shadow
   protected boolean field_94076_q;
   @Shadow
   private int field_94071_C;
   @Shadow
   private int field_94069_F;

   @Shadow
   protected abstract void drawGuiContainerBackgroundLayer(float var1, int var2, int var3);

   @Shadow
   protected void drawGuiContainerForegroundLayer(int par1, int par2) {
   }

   @Shadow
   public boolean isMouseOverSlot(Slot par1Slot, int par2, int par3) {
      return false;
   }

   @Shadow
   private void drawItemStack(ItemStack par1ItemStack, int par2, int par3, String par4Str) {
   }

   @Shadow
   protected void drawItemStackTooltip(ItemStack par1ItemStack, int par2, int par3, Slot slot) {
   }

   @Shadow
   private void func_94066_g() {
   }

   @Overwrite
   private void drawSlotInventory(Slot par1Slot) {
      int var2 = par1Slot.xDisplayPosition;
      int var3 = par1Slot.yDisplayPosition;
//        this.mc.thePlayer.addChatMessage("x:" + var2 + "y:" + var3);
      ItemStack var4 = par1Slot.getStack();
      boolean var5 = false;
      boolean var6 = par1Slot == this.clickedSlot && this.draggedStack != null && !this.isRightMouseClick;
      ItemStack var7 = this.mc.thePlayer.inventory.getItemStack();
      String var8 = null;
      if (par1Slot == this.clickedSlot && this.draggedStack != null && this.isRightMouseClick && var4 != null) {
         var4 = var4.copy();
         var4.stackSize /= 2;
      } else if (this.field_94076_q && this.field_94077_p.contains(par1Slot) && var7 != null) {
         if (this.field_94077_p.size() == 1) {
            return;
         }

         if (Container.func_94527_a(par1Slot, var7, true) && this.inventorySlots.canDragIntoSlot(par1Slot)) {
            var4 = var7.copy();
            var5 = true;
            Container.func_94525_a(this.field_94077_p, this.field_94071_C, var4, par1Slot.getStack() == null ? 0 : par1Slot.getStack().stackSize);
            if (var4.stackSize > var4.getMaxStackSize()) {
               var8 = EnumChatFormatting.YELLOW + "" + var4.getMaxStackSize();
               var4.stackSize = var4.getMaxStackSize();
            }

            if (var4.stackSize > par1Slot.getSlotStackLimit()) {
               var8 = EnumChatFormatting.YELLOW + "" + par1Slot.getSlotStackLimit();
               var4.stackSize = par1Slot.getSlotStackLimit();
            }
         } else {
            this.field_94077_p.remove(par1Slot);
            this.func_94066_g();
         }
      }

      this.zLevel = 100.0F;
      itemRenderer.zLevel = 100.0F;
      if (var4 == null) {
         Icon var9 = par1Slot.getBackgroundIconIndex();
         if (var9 != null) {
            GL11.glDisable(2896);
            this.mc.getTextureManager().bindTexture(TextureMap.locationItemsTexture);
            this.drawTexturedModelRectFromIcon(var2, var3, var9, 16, 16);
            GL11.glEnable(2896);
            var6 = true;
         }
      }

      if (!var6) {
         if (var5) {
            drawRect(var2, var3, var2 + 16, var3 + 16, -2130706433);
         }

         GL11.glEnable(2929);
         itemRenderer.renderItemAndEffectIntoGUI(this.fontRenderer, this.mc.getTextureManager(), var4, var2, var3);
         itemRenderer.renderItemOverlayIntoGUI(this.fontRenderer, this.mc.getTextureManager(), var4, var2, var3, var8);
      }

      itemRenderer.zLevel = 0.0F;
      this.zLevel = 0.0F;
   }

   @Overwrite
   protected void func_102021_a(List par1List, int par2, int par3, boolean has_title) {
      if (!par1List.isEmpty()) {
         GL11.glDisable(32826);
         RenderHelper.disableStandardItemLighting();
         GL11.glDisable(2896);
         GL11.glDisable(2929);
         int var4 = 0;
         Iterator var5 = par1List.iterator();

         int var15;
         while (var5.hasNext()) {
            String var6 = (String) var5.next();
            var15 = this.fontRenderer.getStringWidth(var6);
            if (var15 > var4) {
               var4 = var15;
            }
         }

         int var14 = par2 + 12;
         var15 = par3 - 12;
         int var8 = 8;
         if (par1List.size() > 1) {
            var8 += 2 + (par1List.size() - 1) * 10;
         }

         if (!has_title) {
            var8 -= 2;
         }

         if (var14 + var4 > this.width) {
            var14 -= 28 + var4;
         }

         if (var15 + var8 + 6 > this.height) {
            var15 = this.height - var8 - 6;
         }

         this.zLevel = 300.0F;
         itemRenderer.zLevel = 300.0F;
         int var9 = -267386864;
         var9 = var9 & 16777215 | -369098752;
         this.drawGradientRect(var14 - 3, var15 - 4, var14 + var4 + 3, var15 - 3, var9, var9);
         this.drawGradientRect(var14 - 3, var15 + var8 + 3, var14 + var4 + 3, var15 + var8 + 4, var9, var9);
         this.drawGradientRect(var14 - 3, var15 - 3, var14 + var4 + 3, var15 + var8 + 3, var9, var9);
         this.drawGradientRect(var14 - 4, var15 - 3, var14 - 3, var15 + var8 + 3, var9, var9);
         this.drawGradientRect(var14 + var4 + 3, var15 - 3, var14 + var4 + 4, var15 + var8 + 3, var9, var9);
         int var10 = 1347420415;
         int var11 = (var10 & 16711422) >> 1 | var10 & -16777216;
         this.drawGradientRect(var14 - 3, var15 - 3 + 1, var14 - 3 + 1, var15 + var8 + 3 - 1, var10, var11);
         this.drawGradientRect(var14 + var4 + 2, var15 - 3 + 1, var14 + var4 + 3, var15 + var8 + 3 - 1, var10, var11);
         this.drawGradientRect(var14 - 3, var15 - 3, var14 + var4 + 3, var15 - 3 + 1, var10, var10);
         this.drawGradientRect(var14 - 3, var15 + var8 + 2, var14 + var4 + 3, var15 + var8 + 3, var11, var11);

         for (int var12 = 0; var12 < par1List.size(); ++var12) {
            String var13 = (String) par1List.get(var12);
            this.fontRenderer.drawStringWithShadow(var13, var14, var15, -1);
            if (var12 == 0 && has_title) {
               var15 += 2;
            }

            var15 += 10;
         }

         this.zLevel = 0.0F;
         itemRenderer.zLevel = 0.0F;
         GL11.glEnable(2896);
         GL11.glEnable(2929);
         RenderHelper.enableStandardItemLighting();
         GL11.glEnable(32826);
      }

   }

   @Overwrite
   public void drawScreen(int par1, int par2, float par3) {
      this.drawDefaultBackground();
      int var4 = this.guiLeft;
      int var5 = this.guiTop;
      this.drawGuiContainerBackgroundLayer(par3, par1, par2);
      GL11.glDisable(32826);
      RenderHelper.disableStandardItemLighting();
      GL11.glDisable(2896);
      GL11.glDisable(2929);
      super.drawScreen(par1, par2, par3);
      RenderHelper.enableGUIStandardItemLighting();
      GL11.glPushMatrix();
      GL11.glTranslatef((float) var4, (float) var5, 0.0F);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glEnable(32826);
      this.theSlot = null;
      short var6 = 240;
      short var7 = 240;
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, (float) var6 / 1.0F, (float) var7 / 1.0F);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);

      int var9;
//        this.mc.thePlayer.addChatMessage("Class:" + this.drawDefaultBackground.toString());
      for (int var13 = 0; var13 < this.inventorySlots.inventorySlots.size(); ++var13) {
         Slot var14 = (Slot) this.inventorySlots.inventorySlots.get(var13);
         this.drawSlotInventory(var14);
         if (this.isMouseOverSlot(var14, par1, par2) && var14.func_111238_b()) {
            this.theSlot = var14;
            GL11.glDisable(2896);
            GL11.glDisable(2929);
            int var8 = var14.xDisplayPosition;
            var9 = var14.yDisplayPosition;
//                this.mc.thePlayer.addChatMessage("X:" +var8+" Y:" +var9);
            this.drawGradientRect(var8, var9, var8 + 16, var9 + 16, -2130706433, -2130706433);
            GL11.glEnable(2896);
            GL11.glEnable(2929);
         }
      }

      boolean lighting_enabled = GL11.glGetBoolean(2896);
      if (lighting_enabled) {
         GL11.glDisable(2896);
      }

      this.drawGuiContainerForegroundLayer(par1, par2);
      if (lighting_enabled) {
         GL11.glEnable(2896);
      }

      InventoryPlayer var15 = this.mc.thePlayer.inventory;
      ItemStack var16 = this.draggedStack == null ? var15.getItemStack() : this.draggedStack;
      if (var16 != null) {
//            this.mc.thePlayer.addChatMessage(var16.toString());
         byte var18 = 8;
         var9 = this.draggedStack == null ? 8 : 16;
         String var10 = null;
         if (this.draggedStack != null && this.isRightMouseClick) {
            var16 = var16.copy();
            var16.stackSize = MathHelper.ceiling_float_int((float) var16.stackSize / 2.0F);
         } else if (this.field_94076_q && this.field_94077_p.size() > 1) {
            var16 = var16.copy();
            var16.stackSize = this.field_94069_F;
            if (var16.stackSize == 0) {
               var10 = "" + EnumChatFormatting.YELLOW + "0";
            }
         }

         this.drawItemStack(var16, par1 - var4 - var18, par2 - var5 - var9, var10);
      }

      if (this.returningStack != null) {
         float var17 = (float) (Minecraft.getSystemTime() - this.returningStackTime) / 100.0F;
         if (var17 >= 1.0F) {
            var17 = 1.0F;
            this.returningStack = null;
         }

         var9 = this.returningStackDestSlot.xDisplayPosition - this.field_85049_r;
         int var20 = this.returningStackDestSlot.yDisplayPosition - this.field_85048_s;
         int var11 = this.field_85049_r + (int) ((float) var9 * var17);
         int var12 = this.field_85048_s + (int) ((float) var20 * var17);
         this.drawItemStack(this.returningStack, var11, var12, (String) null);
      }

      GL11.glPopMatrix();
      if (this.theSlot != null && this.theSlot.getHasStack() && (var15.getItemStack() == null || this.theSlot instanceof SlotCrafting)) {
         ItemStack var19 = this.theSlot.getStack();
         this.drawItemStackTooltip(var19, par1, par2, this.theSlot);
      }

      GL11.glEnable(2896);
      GL11.glEnable(2929);
      RenderHelper.enableStandardItemLighting();
   }
}
