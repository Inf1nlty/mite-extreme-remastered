package net.xiaoyu233.mitemod.miteite.inventory;

import com.inf1nlty.newshop.ShopItem;
import com.inf1nlty.newshop.util.MoneyManager;
import com.inf1nlty.newshop.util.ShopPlayer;
import com.google.common.collect.ImmutableList;
import net.minecraft.*;
import net.xiaoyu233.mitemod.miteite.item.ItemDynamicCore;
import net.xiaoyu233.mitemod.miteite.item.ItemRingKiller;

import java.util.List;

public class InventoryJewelry extends InventoryBasic {
//    private static final Logger LOGGER = LogUtil.getLogger();

    private final EntityPlayer player;

    public InventoryJewelry(EntityPlayer player) {
        super("", false, 8);
        this.player = player;
    }

    public void dropAll() {
        for (int i = 0; i < this.getSizeInventory(); i++) {
            ItemStack stackInSlot = this.getStackInSlot(i);
            if (stackInSlot != null) {
                this.player.dropPlayerItemWithRandomChoice(stackInSlot, true);
                this.setInventorySlotContents(i, null);
            }
        }
    }

    public List<ItemStack> getJewelry() {
        ImmutableList.Builder<ItemStack> builder = ImmutableList.builder();
        for (int i = 0; i < this.getSizeInventory(); i++) {
            ItemStack stackInSlot = this.getStackInSlot(i);
            if (stackInSlot == null) continue;// empty slot
            if (!(stackInSlot.getItem() instanceof ItemJewelry)) continue;// the slot is not ring killer
            builder.add(stackInSlot);
        }
        return builder.build();
    }

    public boolean hasItem(Item item) {
        for (int i = 0; i < this.getSizeInventory(); i++) {
            ItemStack stackInSlot = this.getStackInSlot(i);
            if (stackInSlot == null) continue;// empty slot
            if (stackInSlot.getItem() == item) return true;
        }
        return false;
    }

    public List<ItemStack> getRingKillers() {
        ImmutableList.Builder<ItemStack> builder = ImmutableList.builder();
        for (int i = 0; i < this.getSizeInventory(); i++) {
            ItemStack stackInSlot = this.getStackInSlot(i);
            if (stackInSlot == null) continue;// empty slot
            if (!(stackInSlot.getItem() instanceof ItemRingKiller)) continue;// the slot is not ring killer
            builder.add(stackInSlot);
        }
        return builder.build();
    }

    public List<ItemStack> getDynamicCore() {
        ImmutableList.Builder<ItemStack> builder = ImmutableList.builder();
        for (int i = 0; i < this.getSizeInventory(); i++) {
            ItemStack stackInSlot = this.getStackInSlot(i);
            if (stackInSlot == null) continue;// empty slot
            if (!(stackInSlot.getItem() instanceof ItemDynamicCore)) continue;// the slot is not dynamic core
            builder.add(stackInSlot);
        }
        return builder.build();
    }

    public void readFromNBT(NBTTagList par1NBTTagList) {
        for (int var2 = 0; var2 < par1NBTTagList.tagCount(); ++var2) {
            NBTTagCompound var3 = (NBTTagCompound) par1NBTTagList.tagAt(var2);
            int var4 = var3.getByte("Slot") & 255;
            ItemStack var5 = ItemStack.loadItemStackFromNBT(var3);
            if (var5 != null) {
                this.setInventorySlotContents(var4, var5);
            }
        }
    }

    public NBTTagList writeToNBT(NBTTagList nbtTagList) {
        NBTTagCompound tag;
        for (int i = 0; i < this.getSizeInventory(); i++) {
            ItemStack stackInSlot = this.getStackInSlot(i);
            if (stackInSlot != null) {
                tag = new NBTTagCompound();
                tag.setByte("Slot", (byte) i);
                stackInSlot.writeToNBT(tag);
                nbtTagList.appendTag(tag);
            }
        }
        return nbtTagList;
    }

    @Override
    public void setInventorySlotContents(int par1, ItemStack par2ItemStack) {
        if (par1 == 7 && par2ItemStack != null) {
//            if (!Configs.wenscConfig.isCloseShop.ConfigValue) {
//                System.out.println(Arrays.toString((Object[]) new Map[]{(par2ItemStack.getItem()).soldPriceArray}));
            double soldPrice = ((ShopItem) par2ItemStack.getItem()).newShop$getSoldPrice(par2ItemStack.getItemSubtype());
            if (soldPrice > 0.0D && !this.player.worldObj.isRemote) {
                MoneyManager manager = ShopPlayer.getMoneyManager(this.player);
                manager.addMoney(par2ItemStack.stackSize * soldPrice);
                manager.sendBalanceHint();
            }
//            }
            this.setInventorySlotContents(par1, null);
            return;
        }
        super.setInventorySlotContents(par1, par2ItemStack);
    }

    public void clone(EntityPlayer oldPlayer) {
        InventoryJewelry oldInventory = IEXPlayer.getInventoryJewelryStatic(oldPlayer);
        for (int i = 0; i < this.getSizeInventory(); i++) {
            this.setInventorySlotContents(i, ItemStack.copyItemStack(oldInventory.getStackInSlot(i)));
        }
    }
}
