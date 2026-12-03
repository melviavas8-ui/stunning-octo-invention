package klodovka.daamky.addon.api;

import klodovka.daamky.addon.api.frontend.ConfigCatalog;
import klodovka.daamky.addon.api.frontend.FriendCatalog;
import klodovka.daamky.addon.api.frontend.ModuleCatalog;

public interface AddonContext {
   String addonId();

   boolean development();

   ModuleRegistrar modules();

   ModuleCatalog moduleCatalog();

   ConfigCatalog configs();

   FriendCatalog friends();
}
