package net.xiaoyu233.mitemod.miteite;

import net.fabricmc.api.ModInitializer;
import net.xiaoyu233.fml.ModResourceManager;
import net.xiaoyu233.mitemod.miteite.events.EventListeners;
import net.xiaoyu233.mitemod.miteite.util.Configs;

public class MITEITEMod implements ModInitializer {

   public static final String NAME = "Extreme Remastered";
   public static final String NAMESPACE = "extreme-remastered";

   @Override
   public void onInitialize()
   {
      ModResourceManager.addResourcePackDomain(NAMESPACE);
      EventListeners.registerAllEvents();
      Configs.loadConfigs();
   }
}
