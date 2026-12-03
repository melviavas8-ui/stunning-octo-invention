package klodovka.daamky.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.gui.screens.DeathScreen;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.events.UpdateEvent;

@ModuleInfo(
   name = "AutoRespawn",
   category = ModuleCategory.MISC,
   description = "module.autorespawn.description"
)
public final class AutoRespawnModule extends Module {
   public static final AutoRespawnModule INSTANCE = new AutoRespawnModule();

   private AutoRespawnModule() {
   }

   @EventTarget
   public void onUpdate(UpdateEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (mc.gui.screen() instanceof DeathScreen && mc.player.deathTime > 5) {
            mc.player.respawn();
            mc.gui.setScreen(null);
         }
      }
   }
}
