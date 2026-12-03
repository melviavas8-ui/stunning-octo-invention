package klodovka.daamky.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import klodovka.daamky.KeyEvent;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.Daamky;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.events.ScreenRenderEvent;
import klodovka.daamky.client.screens.bot.BotScreen;
import klodovka.daamky.client.settings.BindSetting;

@ModuleInfo(
   name = "Bot",
   category = ModuleCategory.PLAYER,
   description = "module.bot.description",
   method894 = true
)
public final class BotModule extends Module {
   public static final BotModule INSTANCE = new BotModule();
   private final BindSetting openGui = new BindSetting("module.bot.openGui", 345);

   private void method4084() {
      if (!(mc.gui.screen() instanceof BotScreen)) {
         mc.gui.setScreen(new BotScreen());
         Daamky.getInstance().getClientSounds().method1561(Daamky.getInstance().getClientSounds().soundEvent);
      }
   }

   @EventTarget
   public void method4085(KeyEvent var1) {
      if (var1.isPress(this.openGui.getKeyCode())) {
         this.method4084();
      }
   }

   @EventTarget(3)
   public void method4086(ScreenRenderEvent var1) {
      if (mc.gui.screen() instanceof BotScreen var2) {
         var2.renderTop(var1.getMenuDrawContext(), var1.getMenuDrawContext().getMouseX(), var1.getMenuDrawContext().getMouseY());
      }
   }
}
