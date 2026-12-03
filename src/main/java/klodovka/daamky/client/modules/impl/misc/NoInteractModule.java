package klodovka.daamky.client.modules.impl.misc;

import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.base.Module;

@ModuleInfo(
   name = "NoInteract",
   category = ModuleCategory.MISC,
   description = "module.nointeract.description"
)
public final class NoInteractModule extends Module {
   public static final NoInteractModule INSTANCE = new NoInteractModule();

   private NoInteractModule() {
   }
}
