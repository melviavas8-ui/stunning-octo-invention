package klodovka.daamky.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import lombok.Generated;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.DaamkyColor;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.events.LivingRenderColorEvent;
import klodovka.daamky.client.settings.ColorSetting;

@ModuleInfo(
   name = "AntiInvisible",
   category = ModuleCategory.RENDER,
   description = "module.antiinvisible.description"
)
public final class AntiInvisibleModule extends Module {
   public static final AntiInvisibleModule INSTANCE = new AntiInvisibleModule();
   private final ColorSetting colorSetting = new ColorSetting(
      "module.antiInvisible.colorSetting", "module.antiInvisible.colorSetting.desc", DaamkyColor.INSTANCE.method7294(0.5F)
   );

   private AntiInvisibleModule() {
   }

   @EventTarget
   public void method5168(LivingRenderColorEvent var1) {
      var1.setColor(this.colorSetting.getDaamkyColor().method7287());
      var1.cancel();
   }

   @Generated
   public ColorSetting getColorSetting3() {
      return this.colorSetting;
   }
}
