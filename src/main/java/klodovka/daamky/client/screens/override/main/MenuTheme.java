package klodovka.daamky.client.screens.override.main;

import com.mojang.blaze3d.platform.Window;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import klodovka.daamky.Daamky;
import klodovka.daamky.DaamkyColor;
import klodovka.daamky.base.font.Font;
import klodovka.daamky.base.font.Fonts;
import klodovka.daamky.client.screens.nlgui.style.DaamkyStyle;

public final class MenuTheme {
   public static final float SCALE = 0.5F;

   private MenuTheme() {
   }

   public static float px(float var0) {
      return var0 * 0.5F;
   }

   public static String t(String var0) {
      return Daamky.getInstance().getLocalization().translate(var0);
   }

   public static DaamkyStyle style() {
      return Daamky.getInstance().getStyleManager().getCurrentStyle();
   }

   public static DaamkyColor accent() {
      return style().getPrimaryColor().getDaamkyColor();
   }

   public static DaamkyColor accentSecondary() {
      return style().getSecondaryPrimaryColor().getDaamkyColor();
   }

   public static DaamkyColor panel() {
      return style().getHudBackground().getDaamkyColor();
   }

   public static DaamkyColor plate() {
      return style().getHeaderHudBackground().getDaamkyColor();
   }

   public static DaamkyColor surface() {
      return style().getHudBackground().getDaamkyColor();
   }

   public static DaamkyColor border() {
      return style().getFieldBorder().getDaamkyColor();
   }

   public static DaamkyColor borderSubtle() {
      return border().method7294(0.5F);
   }

   public static DaamkyColor track() {
      return style().getDisableActiveBg().getDaamkyColor();
   }

   public static DaamkyColor text() {
      return style().getTextEnable().getDaamkyColor();
   }

   public static DaamkyColor textSecondary() {
      return style().getTextSecondary().getDaamkyColor();
   }

   public static DaamkyColor textTertiary() {
      return style().getTextTertiary().getDaamkyColor();
   }

   public static DaamkyColor danger() {
      return style().getHeartIcon().getDaamkyColor();
   }

   public static DaamkyColor onAccent() {
      return DaamkyColor.INSTANCE;
   }

   public static Font regular(float var0) {
      return Fonts.NEW_REGULAR.getFont(px(var0));
   }

   public static Font medium(float var0) {
      return Fonts.NEW_MEDIUM.getFont(px(var0));
   }

   public static Font semibold(float var0) {
      return Fonts.NEW_SEMIBOLD.getFont(px(var0));
   }

   public static Font icon(float var0) {
      return Fonts.NEW_ICONS.getFont(px(var0));
   }

   public static Font legacyIcon(float var0) {
      return Fonts.ICONS.getFont(px(var0));
   }

   public static float snap(float var0) {
      Window var1 = Minecraft.getInstance().getWindow();
      if (var1 == null) {
         return var0;
      } else {
         double var2 = var1.getGuiScale();
         return var2 <= 0.0 ? var0 : (float)(Math.round(var0 * var2) / var2);
      }
   }

   public static List<String> wrap(Font var0, String var1, float var2) {
      ArrayList<String> var3 = new ArrayList<>();
      if (var1 != null && !var1.isEmpty()) {
         if (var0.width(var1) <= var2) {
            var3.add(var1);
            return var3;
         } else {
            StringBuilder var4 = new StringBuilder();

            for (String var8 : var1.split(" ")) {
               String var9 = var4.isEmpty() ? var8 : var4 + " " + var8;
               if (var0.width(var9) > var2 && !var4.isEmpty()) {
                  var3.add(var4.toString());
                  var4 = new StringBuilder(var8);
               } else {
                  var4 = new StringBuilder(var9);
               }
            }

            if (!var4.isEmpty()) {
               var3.add(var4.toString());
            }

            return var3;
         }
      } else {
         return var3;
      }
   }
}
