package net.xiaoyu233.mitemod.miteite.creativetab;

import huix.glacier.api.extension.creativetab.GlacierCreativeTabs;
import net.xiaoyu233.mitemod.miteite.block.Blocks;
import net.xiaoyu233.mitemod.miteite.item.Items;

public class ExtremeRemasteredCreativeTabs {

    public static CreativeTabsExtremeRemasteredBlock tabBlock = new CreativeTabsExtremeRemasteredBlock();
    public static CreativeTabsExtremeRemasteredItem tabItem = new CreativeTabsExtremeRemasteredItem();

    public static class CreativeTabsExtremeRemasteredBlock extends GlacierCreativeTabs {
        public CreativeTabsExtremeRemasteredBlock() {
            super("extremeBlock");
        }

        @Override
        public int getTabIconItemIndex() {
            return Blocks.blockLantern.blockID;
        }
    }

    public static class CreativeTabsExtremeRemasteredItem extends GlacierCreativeTabs {
        public CreativeTabsExtremeRemasteredItem() {
            super("extremeItem");
        }

        @Override
        public int getTabIconItemIndex() {
            return Items.fancyRed.itemID;
        }
    }
}
