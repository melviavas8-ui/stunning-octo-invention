package klodovka.daamky.client.screens.nlgui.elements.setting;

import net.minecraft.util.Mth;
import klodovka.daamky.Animation;
import klodovka.daamky.Easing;
import klodovka.daamky.Daamky;
import klodovka.daamky.DaamkyColor;
import klodovka.daamky.base.font.Font;
import klodovka.daamky.base.font.Fonts;
import klodovka.daamky.client.screens.nlgui.elements.api.GuiSetting;
import klodovka.daamky.client.screens.nlgui.style.GuiStyle;
import klodovka.daamky.client.screens.nlgui.style.DaamkyStyle;
import klodovka.daamky.client.settings.BooleanSetting;
import klodovka.daamky.utility.misc.Enum3;
import klodovka.daamky.utility.render.display.base.BoundsData;
import klodovka.daamky.utility.render.display.base.MenuDrawContext;
import klodovka.daamky.utility.render.display.base.ProxyDotRadiusData;

public class GuiBooleanSetting extends GuiSetting<BooleanSetting> {
   private final Animation animationEnable = new Animation(200L, Easing.INSTANCE10);
   private BoundsData bounds;

   public GuiBooleanSetting(BooleanSetting var1) {
      super(166.0F, var1);
   }

   public GuiBooleanSetting(BooleanSetting var1, float var2) {
      super(var2, var1);
   }

   @Override
   public String getName() {
      return this.setting.getName();
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, Enum3 var5) {
      if (this.bounds != null && this.bounds.contains(var1, var3)) {
         this.setting.toggle();
         Daamky.getInstance()
            .getClientSounds()
            .method1561(this.setting.isEnabled() ? Daamky.getInstance().getClientSounds().soundEvent5 : Daamky.getInstance().getClientSounds().soundEvent6);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void render(MenuDrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      DaamkyStyle var7 = Daamky.getInstance().getStyleManager().getCurrentStyle();
      if (var7 != null) {
         this.animationVisible.method2807(this.setting.isVisible());
         var6 *= this.animationVisible.getValue();
         Font var8 = Fonts.NEW_MEDIUM.getFont(5.5F);
         Font var9 = Fonts.NEW_REGULAR.getFont(5.4F);
         float var10 = this.width / 1.4F - GuiStyle.PADDING.intValue();
         DaamkyColor var11 = var7.getTextEnable().getDaamkyColor().method7294(var6);
         DaamkyColor var12 = var7.getTextSecondary().getDaamkyColor().method7294(var6);
         DaamkyColor var13 = var7.getPrimaryColor().getDaamkyColor().method7294(var6);
         this.drawDefault(var1, var2, var3, "t", this.setting.getName(), this.setting.getDescription(), var8, var9, var4, var5, var10, var11, var12, var13);
         this.animationEnable.method2807(this.setting.isEnabled());
         if (!this.isShort()) {
            float var14 = 6.0F;
            float var15 = 6.0F;
            this.bounds = new BoundsData(var4 + this.width - var14, var5 + (this.getHeight() - var15) / 2.0F, var14, var15);
            var1.drawRoundedRectBatched(
               this.bounds.getFloatValue(),
               this.bounds.getFloatValue2(),
               var14,
               var15,
               ProxyDotRadiusData.method8069(1.0F),
               var7.getFieldSurfaceBackground()
                  .getDaamkyColor()
                  .method7294(2.0F)
                  .method7295(var7.getPrimaryColor().getDaamkyColor(), this.animationEnable.getValue())
                  .method7294(var6)
            );
            var1.flushRoundedRects();
            var1.drawRoundedBorder(
               this.bounds.getFloatValue(),
               this.bounds.getFloatValue2(),
               var14,
               var15,
               -0.5F,
               ProxyDotRadiusData.method8069(1.0F),
               var7.getFieldBorder().getDaamkyColor().method7295(DaamkyColor.INSTANCE8, this.animationEnable.getValue()).method7294(var6)
            );
            Font var16 = Fonts.NEW_ICONS.getFont(4.0F);
            var1.drawText(
               var16,
               "<",
               this.bounds.getFloatValue() + 1.5F - 0.8F,
               this.bounds.getFloatValue2() + (var15 - var16.height()) / 2.0F,
               DaamkyColor.INSTANCE8.method7295(var7.getTextEnable().getDaamkyColor(), this.animationEnable.getValue()).method7294(var6)
            );
         } else {
            float var19 = 12.0F;
            float var20 = 7.0F;
            float var21 = var4 + this.width - var19;
            this.bounds = new BoundsData(var21, var5 + (this.getHeight() - var20) / 2.0F, var19, var20);
            var1.drawRoundedRectBatched(
               var21,
               this.bounds.getFloatValue2(),
               var19,
               var20,
               ProxyDotRadiusData.method8069(2.5F),
               var7.getDisableActiveBg().getDaamkyColor().method7295(var7.getPrimaryColor().getDaamkyColor(), this.animationEnable.getValue()).method7294(var6)
            );
            float var17 = Mth.lerp(this.animationEnable.getValue(), 1.0F, var19 - 1.0F - 5.0F);
            var1.drawRoundedRectBatched(
               var21 + var17,
               this.bounds.getFloatValue2() + 1.0F,
               5.0F,
               5.0F,
               ProxyDotRadiusData.method8069(1.5F),
               var7.getTextTertiary().getDaamkyColor().method7295(var7.getTextEnable().getDaamkyColor(), this.animationEnable.getValue()).method7294(var6)
            );
            var1.flushRoundedRects();
         }
      }
   }
}
