package klodovka.daamky.client.modules.impl.misc;

import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.base.Module;

@ModuleInfo(
   name = "ContainerHelper",
   description = "module.containerhelper.description",
   category = ModuleCategory.MISC
)
public final class ContainerHelperModule extends Module {
   public static final ContainerHelperModule INSTANCE = new ContainerHelperModule();

   private ContainerHelperModule() {
   }
}
