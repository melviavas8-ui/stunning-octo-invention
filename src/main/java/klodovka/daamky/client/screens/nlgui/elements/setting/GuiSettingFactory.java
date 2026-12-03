package klodovka.daamky.client.screens.nlgui.elements.setting;

import klodovka.daamky.client.screens.nlgui.elements.api.GuiSetting;
import klodovka.daamky.client.settings.BindSetting;
import klodovka.daamky.client.settings.BooleanSetting;
import klodovka.daamky.client.settings.ButtonSetting;
import klodovka.daamky.client.settings.ColorSetting;
import klodovka.daamky.client.settings.GroupSetting;
import klodovka.daamky.client.settings.ModeSetting;
import klodovka.daamky.client.settings.MultiSelectSetting;
import klodovka.daamky.client.settings.Setting;
import klodovka.daamky.client.settings.SliderSetting;
import klodovka.daamky.client.settings.TextSetting;
import klodovka.daamky.utility.api.BlockListSetting;

public final class GuiSettingFactory {
   private GuiSettingFactory() {
   }

   public static GuiSetting<?> create(Setting var0, float var1) {
      if (var0 instanceof SliderSetting var11) {
         return new GuiNumberSetting(var11, var1);
      } else if (var0 instanceof ModeSetting var10) {
         return new GuiModeSetting(var10, var1);
      } else if (var0 instanceof MultiSelectSetting var9) {
         return new GuiMultiBooleanSetting(var9, var1);
      } else if (var0 instanceof BooleanSetting var8) {
         return new GuiBooleanSetting(var8, var1);
      } else if (var0 instanceof ColorSetting var7) {
         return new GuiColorSetting(var7, var1);
      } else if (var0 instanceof ButtonSetting var6) {
         return new GuiButtonSetting(var6, var1);
      } else if (var0 instanceof BlockListSetting var5) {
         return new GuiItemSelectSetting(var5, var1);
      } else if (var0 instanceof BindSetting var4) {
         return new GuiKeySetting(var4, var1);
      } else if (var0 instanceof TextSetting var3) {
         return new GuiStringSetting(var3, var1);
      } else {
         return var0 instanceof GroupSetting var2 ? new GuiWindowSetting(var2, var1) : null;
      }
   }
}
