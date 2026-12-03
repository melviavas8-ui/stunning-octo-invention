package klodovka.daamky.client.screens.nlgui.elements.setting;

import net.minecraft.client.input.KeyEvent;
import klodovka.daamky.Daamky;
import klodovka.daamky.DaamkyColor;
import klodovka.daamky.base.font.Font;
import klodovka.daamky.base.font.Fonts;
import klodovka.daamky.client.screens.nlgui.BindCapture;
import klodovka.daamky.client.screens.nlgui.MouseBindTarget;
import klodovka.daamky.client.screens.nlgui.elements.BindLabel;
import klodovka.daamky.client.screens.nlgui.elements.api.GuiSetting;
import klodovka.daamky.client.screens.nlgui.style.GuiStyle;
import klodovka.daamky.client.screens.nlgui.style.DaamkyStyle;
import klodovka.daamky.client.settings.BindSetting;
import klodovka.daamky.utility.misc.Enum3;
import klodovka.daamky.utility.misc.KeyName;
import klodovka.daamky.utility.render.display.base.BoundsData;
import klodovka.daamky.utility.render.display.base.MenuDrawContext;

public class GuiKeySetting extends GuiSetting<BindSetting> implements MouseBindTarget {
   private BoundsData bounds;
   private boolean binding;
   private final BindLabel bindLabel = new BindLabel();

   public GuiKeySetting(BindSetting var1) {
      super(166.0F, var1);
   }

   public GuiKeySetting(BindSetting var1, float var2) {
      super(var2, var1);
   }

   @Override
   public String getName() {
      return this.setting.getName();
   }

   @Override
   public boolean onMousePriorityClicked(double var1, double var3, Enum3 var5) {
      return this.bindMouse(var5);
   }

   @Override
   public boolean bindMouse(Enum3 var1) {
      if (this.binding && MouseBindTarget.bindable(var1)) {
         this.setting.setKeyCode(var1.getIntValue());
         this.stopBinding();
         this.bindLabel.set();
         Daamky.getInstance().getClientSounds().method1566();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, Enum3 var5) {
      if (this.bindMouse(var5)) {
         return true;
      } else if (this.bounds != null && this.bounds.contains(var1, var3)) {
         if (var5 == Enum3.RIGHT) {
            this.setting.setKeyCode(-1);
            this.stopBinding();
            this.bindLabel.cleared();
            Daamky.getInstance().getClientSounds().method1567();
         } else {
            this.binding = true;
            this.bindLabel.waiting();
            BindCapture.begin(this);
            Daamky.getInstance().getClientSounds().method1570(false);
         }

         return true;
      } else {
         if (this.binding) {
            this.stopBinding();
         }

         return false;
      }
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      return this.keyPressed(klodovka.daamky.utility.misc.KeyCompat.toGlfw(var1.key()), var1.keycode(), klodovka.daamky.utility.misc.KeyCompat.modsToGlfw(var1.modifiers()));
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      if (this.binding) {
         if (var1 == 256) {
            this.setting.setBind(-1, 0);
            this.bindLabel.cleared();
            Daamky.getInstance().getClientSounds().method1567();
         } else {
            this.setting.setBind(var1, KeyName.method6700(var1, var3));
            this.bindLabel.set();
            Daamky.getInstance().getClientSounds().method1566();
         }

         this.stopBinding();
         return true;
      } else {
         return super.keyPressed(new KeyEvent(klodovka.daamky.utility.misc.KeyCompat.toSdl(var1), var2, klodovka.daamky.utility.misc.KeyCompat.modsToSdl(var3)));
      }
   }

   private void stopBinding() {
      this.binding = false;
      BindCapture.end(this);
   }

   @Override
   public void render(MenuDrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      try {
         DaamkyStyle var7 = Daamky.getInstance().getStyleManager().getCurrentStyle();
         if (var7 == null) {
            return;
         }

         this.animationVisible.method2807(this.setting.isVisible());
         var6 *= this.animationVisible.getValue();
         Font var8 = Fonts.NEW_MEDIUM.getFont(5.5F);
         Font var9 = Fonts.NEW_REGULAR.getFont(5.4F);
         float var10 = this.width / 1.4F - GuiStyle.PADDING.intValue();
         DaamkyColor var11 = var7.getTextEnable().getDaamkyColor().method7294(var6);
         DaamkyColor var12 = var7.getTextSecondary().getDaamkyColor().method7294(var6);
         DaamkyColor var13 = var7.getPrimaryColor().getDaamkyColor().method7294(var6);
         this.drawDefault(var1, var2, var3, "N", this.setting.getName(), this.setting.getDescription(), var8, var9, var4, var5, var10, var11, var12, var13);
         Font var14 = Fonts.NEW_MEDIUM.getFont(5.01F);
         float var15 = var4 + this.width;
         int var16 = var2 >= var4 && var2 <= var15 && var3 >= var5 && var3 <= var5 + this.getHeight() ? 1 : 0;
         this.bindLabel
            .render(
               var1,
               var2,
               var3,
               var5,
               this.getHeight(),
               var15,
               BindLabel.text(this.binding, this.setting.getKeyCode(), this.setting.getModifiers()),
               this.binding,
               var14,
               var4 + var10,
               (var16 != 0),
               var6,
               null,
               var7
            );
         this.bounds = new BoundsData(var4, var5, this.width, this.getHeight());
      } catch (Exception var17) {
         var17.printStackTrace();
      }
   }
}
