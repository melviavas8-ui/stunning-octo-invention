package klodovka.daamky.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Locale;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.PacketEvent;
import klodovka.daamky.Daamky;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.settings.BooleanSetting;

@ModuleInfo(
   name = "AutoAccept",
   category = ModuleCategory.MISC,
   description = "module.autoaccept.description"
)
public final class AutoAcceptModule extends Module {
   public static final AutoAcceptModule INSTANCE = new AutoAcceptModule();
   private final BooleanSetting onlyFriend = new BooleanSetting("module.autoAccept.onlyFriend", "module.autoAccept.onlyFriend.desc", false);

   private AutoAcceptModule() {
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (mc.player != null && mc.level != null) {
         if (var1.method7100()) {
            if (var1.getPacket3() instanceof ClientboundSystemChatPacket var2) {
               String var4 = var2.content().getString().toLowerCase(Locale.ROOT);
               if (var4.contains("телепортироваться") || var4.contains("has requested teleport") || var4.contains("просит к вам телепортироваться")) {
                  mc.execute(() -> this.method7736(var4));
               }
            }
         }
      }
   }

   private void method7736(String var1) {
      if (mc.player != null) {
         if (this.onlyFriend.isEnabled()) {
            boolean var2 = false;

            for (String var4 : Daamky.getInstance().getFriends().getItems()) {
               if (var1.contains(var4.toLowerCase(Locale.ROOT))) {
                  var2 = true;
                  break;
               }
            }

            if (!var2) {
               return;
            }
         }

         mc.player.connection.sendCommand("tpaccept");
      }
   }
}
