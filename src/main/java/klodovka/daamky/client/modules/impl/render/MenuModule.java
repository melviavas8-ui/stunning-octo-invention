package klodovka.daamky.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonObject;
import java.util.List;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.Screen;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.Daamky;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.events.ScreenRenderEvent;
import klodovka.daamky.client.screens.csgui.CsClickGui;
import klodovka.daamky.client.settings.BooleanSetting;
import klodovka.daamky.client.settings.ModeSetting;
import klodovka.daamky.client.settings.Setting;
import klodovka.daamky.client.settings.SliderSetting;
import klodovka.daamky.utility.render.display.base.MenuDrawContext;

/**
 * Blade-style overlay menu: does NOT call setScreen.
 * Renders on top of the world via ScreenRenderEvent and releases the mouse.
 * This is the reliable open path on MC 26.3 (SDL).
 */
@ModuleInfo(
   name = "Menu",
   category = ModuleCategory.RENDER,
   description = "module.menu.description",
   method896 = true
)
public final class MenuModule extends Module {
   public static final MenuModule INSTANCE = new MenuModule();
   private final ModeSetting animation = new ModeSetting(
      "module.menu.animation", "module.menu.animation.desc", "module.menu.animation.normal", "module.menu.animation.blur"
   );
   private final SliderSetting closeAnimationSpeed = new SliderSetting(
      "module.menu.closeAnimationSpeed", 300.0F, 100.0F, 500.0F, 10.0F, "module.menu.closeAnimationSpeed.desc", "ms"
   );
   private final SliderSetting elementSwitchSpeed = new SliderSetting(
      "module.menu.elementSwitchSpeed", 250.0F, 100.0F, 500.0F, 10.0F, "module.menu.elementSwitchSpeed.desc", "ms"
   );
   private final BooleanSetting moveGui = new BooleanSetting("module.menu.moveGui", "module.menu.moveGui.desc", false);
   private boolean flag;
   private float floatValue;
   private float floatValue2;
   private CsClickGui gui;
   private boolean overlayOpen;
   private boolean grabbedMouseBeforeOpen;

   private MenuModule() {
      this.setKeyCode(344); // Right Shift
   }

   public boolean isOverlayOpen() {
      return this.overlayOpen && this.gui != null && !this.gui.isClosed();
   }

   @Override
   public void onEnable() {
      if (mc.mouseHandler == null) {
         this.setEnabled(false);
         return;
      }
      if (this.overlayOpen && this.gui != null && !this.gui.isClosed()) {
         // already open
         return;
      }
      this.gui = new CsClickGui();
      this.overlayOpen = true;
      this.grabbedMouseBeforeOpen = mc.mouseHandler.isMouseGrabbed();
      try {
         // free cursor like Blade MenuOverlay.open
         KeyMapping.releaseAll();
         mc.mouseHandler.releaseMouse();
      } catch (Throwable ignored) {}
      try {
         Daamky.getInstance().getClientSounds().method1561(Daamky.getInstance().getClientSounds().soundEvent);
      } catch (Throwable ignored) {}
      super.onEnable();
   }

   @Override
   public void onDisable() {
      closeOverlay(true);
      super.onDisable();
   }

   public void forceClose() {
      closeOverlay(true);
      this.setEnabled(false);
   }

   private void closeOverlay(boolean restoreMouse) {
      this.overlayOpen = false;
      if (this.gui != null) {
         try { this.gui.markClosed(); } catch (Throwable ignored) {}
         this.gui = null;
      }
      if (restoreMouse && this.grabbedMouseBeforeOpen) {
         try {
            if (mc.gui.screen() == null) {
               mc.mouseHandler.grabMouse();
            }
         } catch (Throwable ignored) {}
      }
      this.grabbedMouseBeforeOpen = false;
   }

   @Override
   public void setKeyCode(int var1) {
      if (var1 != -1) {
         super.setKeyCode(var1);
      }
   }

   @EventTarget(3)
   public void method5343(ScreenRenderEvent var1) {
      if (!this.overlayOpen || this.gui == null || this.gui.isClosed()) {
         return;
      }
      MenuDrawContext ctx = var1.getMenuDrawContext();
      try {
         // Ensure gui has screen size even without being a real Screen
         this.gui.ensureSize(
            mc.getWindow().getGuiScaledWidth(),
            mc.getWindow().getGuiScaledHeight()
         );
         this.gui.renderTop(ctx, ctx.getMouseX(), ctx.getMouseY());
      } catch (Throwable ignored) {}
   }

   public boolean method5344() {
      return this.animation.isSelected(1);
   }

   public long method5345() {
      return (long)this.closeAnimationSpeed.getValue3();
   }

   public long method5346() {
      return (long)this.elementSwitchSpeed.getValue3();
   }

   public long method5347() {
      return (long)this.elementSwitchSpeed.getValue3();
   }

   public boolean method5348() {
      return this.moveGui.isEnabled();
   }

   public List<Setting> method5349() {
      return List.of(this.moveGui);
   }

   public List<Setting> method5350() {
      return List.of(this.animation, this.closeAnimationSpeed, this.elementSwitchSpeed);
   }

   public float method5351(float var1) {
      return this.flag ? this.floatValue : var1;
   }

   public float method5352(float var1) {
      return this.flag ? this.floatValue2 : var1;
   }

   public void method5353(float var1, float var2) {
      this.floatValue = var1;
      this.floatValue2 = var2;
      this.flag = true;
   }

   @Override
   public JsonObject save() {
      JsonObject var1 = super.save();
      JsonObject var2 = new JsonObject();
      var2.addProperty("saved", this.flag);
      var2.addProperty("x", this.floatValue);
      var2.addProperty("y", this.floatValue2);
      var1.add("GuiPosition", var2);
      return var1;
   }

   @Override
   public void load(JsonObject var1) {
      super.load(var1);
      if (var1 != null && var1.has("GuiPosition") && var1.get("GuiPosition").isJsonObject()) {
         JsonObject var2 = var1.getAsJsonObject("GuiPosition");
         if (var2.has("saved")) {
            this.flag = var2.get("saved").getAsBoolean();
         }
         if (var2.has("x")) {
            this.floatValue = var2.get("x").getAsFloat();
         }
         if (var2.has("y")) {
            this.floatValue2 = var2.get("y").getAsFloat();
         }
      }
   }
}
