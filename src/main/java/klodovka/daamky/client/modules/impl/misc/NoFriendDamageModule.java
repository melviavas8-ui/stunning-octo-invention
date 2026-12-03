package klodovka.daamky.client.modules.impl.misc;

import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.base.Module;

@ModuleInfo(
   name = "NoFriendDamage",
   category = ModuleCategory.MISC,
   description = "module.nofrienddamage.description"
)
public final class NoFriendDamageModule extends Module {
   public static final NoFriendDamageModule INSTANCE = new NoFriendDamageModule();

   private NoFriendDamageModule() {
   }
}
