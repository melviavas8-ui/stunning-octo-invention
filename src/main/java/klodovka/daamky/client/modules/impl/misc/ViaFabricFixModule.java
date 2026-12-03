package klodovka.daamky.client.modules.impl.misc;

import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.base.Module;

@ModuleInfo(
   name = "ViaFabricFix",
   category = ModuleCategory.MISC,
   description = "module.viafabricfix.description"
)
public final class ViaFabricFixModule extends Module {
   public static final ViaFabricFixModule INSTANCE = new ViaFabricFixModule();

   private ViaFabricFixModule() {
   }
}
