package klodovka.daamky.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import java.util.Objects;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.events.UpdateEvent;
import klodovka.daamky.client.settings.MultiSelectSetting;

@ModuleInfo(
   name = "NoDelay",
   description = "module.nodelay.description",
   category = ModuleCategory.MOVEMENT
)
public final class NoDelayModule extends Module {
   private final MultiSelectSetting ignoreSetting = MultiSelectSetting.method5224(
      "module.noDelay.ignoreSetting",
      "module.noDelay.ignoreSetting.desc",
      List.of("module.noDelay.ignoreSetting.jump", "module.noDelay.ignoreSetting.use", "module.noDelay.ignoreSetting.break")
   );
   public static final NoDelayModule INSTANCE = new NoDelayModule();

   private NoDelayModule() {
   }

   @EventTarget
   public void method4845(UpdateEvent var1) {
      if (this.ignoreSetting.method5227(2)) {
         mc.gameMode.destroyDelay = 0;
      }

      if (this.ignoreSetting.method5227(0)) {
         Objects.requireNonNull(mc.player).noJumpDelay = 0;
      }

      if (this.ignoreSetting.method5227(1)) {
         mc.rightClickDelay = 0;
      }
   }
}
