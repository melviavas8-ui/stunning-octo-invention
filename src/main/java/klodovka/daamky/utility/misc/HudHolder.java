package klodovka.daamky.utility.misc;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.chat.Component;
import klodovka.daamky.Daamky;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.events.ModuleToggleEvent;
import klodovka.daamky.client.hud.InterfaceHud;
import klodovka.daamky.client.modules.impl.render.InterfaceModule;
import klodovka.daamky.client.modules.impl.render.MenuModule;
import klodovka.daamky.utility.network.UseItemUtils;

public class HudHolder {
   private static volatile HudHolder INSTANCE;
   private InterfaceHud interfaceHud;

   public HudHolder() {
      INSTANCE = this;
      EventManager.register(this);
   }

   public static HudHolder method6969() {
      Daamky var0 = Daamky.getInstance();
      HudHolder var1 = var0 == null ? null : var0.getHudHolder();
      if (var1 != null) {
         return var1;
      } else {
         HudHolder var2 = INSTANCE;
         if (var2 == null) {
            synchronized (HudHolder.class) {
               var2 = INSTANCE;
               if (var2 == null) {
                  var2 = new HudHolder();
               }
            }
         }

         return var2;
      }
   }

   public void setInterfaceHud(InterfaceHud var1) {
      this.interfaceHud = var1;
   }

   @EventTarget
   public void method6970(ModuleToggleEvent var1) {
      if (var1.getModule() != MenuModule.INSTANCE && !UseItemUtils.method6526()) {
         try {
            Daamky.getInstance().getClientSounds().method1565(var1.isEnabled());
         } catch (Exception var3) {
            var3.printStackTrace();
         }

         if (this.interfaceHud != null && this.interfaceHud.method5083() && InterfaceModule.INSTANCE.isEnabled() && InterfaceModule.INSTANCE.method6814()) {
            this.interfaceHud.method5084(var1.getModule(), var1.isEnabled());
         }
      }
   }

   public void method6971(Module var1, boolean var2) {
      if (this.interfaceHud != null
         && this.interfaceHud.method5083()
         && !UseItemUtils.method6526()
         && InterfaceModule.INSTANCE.isEnabled()
         && InterfaceModule.INSTANCE.method6814()) {
         this.interfaceHud.method5084(var1, var2);
      }
   }

   public void method6972(String var1, Component var2) {
      if (this.interfaceHud != null && !UseItemUtils.method6526() && InterfaceModule.INSTANCE.isEnabled() && InterfaceModule.INSTANCE.method6814()) {
         this.interfaceHud.method5086(var1, var2);
      }
   }

   public void method6973(String var1, Component var2, long var3) {
      if (this.interfaceHud != null && !UseItemUtils.method6526() && InterfaceModule.INSTANCE.isEnabled() && InterfaceModule.INSTANCE.method6814()) {
         this.interfaceHud.method5087(var1, var2, var3);
      }
   }
}
