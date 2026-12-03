package klodovka.daamky.utility.game;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.player.Player;
import klodovka.daamky.DaamkyColor;
import klodovka.daamky.client.modules.impl.render.InterfaceModule;
import klodovka.daamky.client.screens.nlgui.style.DaamkyStyle;
import klodovka.daamky.utility.misc.HudListLayout;
import klodovka.daamky.utility.render.display.base.CustomDrawContext;
import klodovka.daamky.utility.render.display.base.ProxyDotRadiusData;

public final class StatusBarColors {
   private static final int CONST_intValue = 10;
   private static final float CONST_floatValue = 8.0F;
   private static final float CONST_floatValue2 = 2.0F;
   private static final float CONST_floatValue3 = 1.0F;
   private static final float CONST_floatValue4 = 3.0F;
   private static final DaamkyColor daamkyColor = new DaamkyColor(255, 193, 74, 255);
   private static final DaamkyColor daamkyColor2 = new DaamkyColor(255, 107, 74, 255);

   private StatusBarColors() {
   }

   public static void method1755(GuiGraphicsExtractor var0, Player var1, int var2, int var3) {
      if (var1 != null && InterfaceModule.INSTANCE.isEnabled() && InterfaceModule.INSTANCE.method6796()) {
         float var4 = Math.max(0.0F, var1.getFoodData().getSaturationLevel());
         float var5 = Math.min(1.0F, var4 / 20.0F);
         DaamkyStyle var6 = HudListLayout.style();
         CustomDrawContext var7 = new CustomDrawContext(var0);
         float var8 = var3;
         float var9 = var2 - 3.0F;
         float var10 = 79.0F;
         float var11 = var8 - 80.0F - 1.0F;
         ProxyDotRadiusData var12 = ProxyDotRadiusData.method8069(1.0F);
         var7.drawRoundedRect(var11, var9, var10, 2.0F, var12, var6.getHeaderHudBackground().getDaamkyColor().method7294(0.85F));
         if (!(var5 <= 0.0F)) {
            DaamkyColor var13 = var5 < 0.15F ? daamkyColor2 : daamkyColor;
            var7.drawRoundedRect(var11, var9, Math.max(2.0F, var10 * var5), 2.0F, var12, var13);
         }
      }
   }
}
