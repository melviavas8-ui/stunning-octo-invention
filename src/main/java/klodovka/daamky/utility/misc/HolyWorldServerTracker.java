package klodovka.daamky.utility.misc;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.util.Locale;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.world.inventory.ContainerInput;
import klodovka.daamky.PacketEvent;
import klodovka.daamky.Daamky;
import klodovka.daamky.DaamkyAccess;
import klodovka.daamky.client.events.UpdateEvent;
import klodovka.daamky.utility.network.InventoryUtils;

public class HolyWorldServerTracker implements DaamkyAccess {
   private static final int CONST_intValue = 1;
   private static final int CONST_intValue2 = 10;
   private static final int CONST_intValue3 = 19;
   private static final int CONST_intValue4 = 20;
   private static final int CONST_intValue5 = 29;
   private static final int CONST_intValue6 = 30;
   private static final int CONST_intValue7 = 36;
   private final klodovka.daamky.StopWatch stopWatch = new klodovka.daamky.StopWatch();
   private boolean lobby;
   private int anarchy;

   public HolyWorldServerTracker() {
      EventManager.register(this);
   }

   public boolean isActive() {
      return this.anarchy != 0;
   }

   public boolean isHolyWorldHere() {
      return Daamky.getInstance().getServerDetector().method1642();
   }

   public boolean method6149() {
      return Daamky.getInstance().getServerDetector().method1635();
   }

   public int currentAnarchyHere() {
      return Daamky.getInstance().getServerDetector().getAnarchy();
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (this.anarchy != 0 && var1.method7100()) {
         if (var1.getPacket3() instanceof ClientboundSystemChatPacket var2) {
            String var4 = var2.content().getString().toLowerCase(Locale.ROOT);
            if (!var4.contains("хаб") && var4.contains("не удалось")) {
               mc.execute(() -> {
                  if (this.anarchy != 0) {
                     HudHolder.method6969().method6972("0", Component.literal(" На данную анархию " + ChatFormatting.RED + "нельзя" + ChatFormatting.RESET + " зайти"));
                     this.anarchy = 0;
                     this.lobby = false;
                  }
               });
            }
         }
      }
   }

   @EventTarget
   public void method6150(UpdateEvent var1) {
      if (this.anarchy != 0 && mc.player != null && mc.player.connection != null && mc.level != null) {
         if (this.isHolyWorldHere() && !this.method6149()) {
            int var2 = this.currentAnarchyHere();
            if (this.lobby) {
               if (var2 == -1) {
                  this.lobby = false;
                  this.stopWatch.reset();
               } else if (this.stopWatch.method7544(1500L)) {
                  mc.player.connection.sendCommand("hub");
               }
            } else if (var2 == this.anarchy) {
               this.anarchy = 0;
            } else if (mc.gui.screen() instanceof ContainerScreen var3 && var3.getTitle().getString().toLowerCase(Locale.ROOT).contains("лайт анархии")
               )
             {
               if (System.currentTimeMillis() - ((Handler1)mc.gui.screen()).daamkyDLC$callGetStartTime() > 4000L) {
                  mc.player.closeContainer();
               } else if (this.stopWatch.method7546(500L)) {
                  byte var6 = 0;
                  byte var5 = 1;
                  if (this.anarchy >= 10 && this.anarchy <= 19) {
                     var6 = 1;
                     var5 = 10;
                  } else if (this.anarchy >= 20 && this.anarchy <= 29) {
                     var6 = 2;
                     var5 = 20;
                  } else if (this.anarchy >= 30 && this.anarchy <= 36) {
                     var6 = 3;
                     var5 = 30;
                  }

                  if (var3.getMenu().getContainer().getContainerSize() < 10) {
                     InventoryUtils.method904(var6, 0, ContainerInput.PICKUP, false);
                  } else {
                     InventoryUtils.method904(18 + this.anarchy - var5, 0, ContainerInput.PICKUP, false);
                     mc.player.closeContainer();
                  }
               }
            } else {
               if (this.stopWatch.method7544(3000L)) {
                  mc.player.connection.sendCommand("lite");
               }
            }
         } else {
            this.anarchy = 0;
            this.lobby = false;
         }
      }
   }

   public void reconnect(int var1) {
      if (var1 >= 1 && var1 <= 36) {
         this.anarchy = var1;
         this.lobby = true;
         this.stopWatch.reset();
      } else {
         HudHolder.method6969().method6972("[RCT]", Component.literal(" Не верный " + ChatFormatting.RED + "лайт"));
      }
   }
}
