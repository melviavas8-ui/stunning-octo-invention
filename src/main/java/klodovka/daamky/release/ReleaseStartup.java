package klodovka.daamky.release;

import java.awt.Desktop;
import java.awt.Desktop.Action;
import java.net.URI;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ReleaseStartup {
   private static final AtomicBoolean opened = new AtomicBoolean();

   private ReleaseStartup() {
   }

   public static void configure() {
      if (System.getProperty("DevMode") == null) {
         System.setProperty("DevMode", "true");
      }

      if (System.getProperty("DevName") == null) {
         System.setProperty("DevName", "GlebVeaneqzhe");
      }
   }

   public static void openLinks() {
      if (opened.compareAndSet(false, true)) {
         Thread var0 = new Thread(() -> {
            if (Desktop.isDesktopSupported()) {
               Desktop var0x = Desktop.getDesktop();
               if (var0x.isSupported(Action.BROWSE)) {
                  for (String var4 : new String[]{"Для югейма - GlebVeaneqzhe", "Для югейма - GlebVeaneqzhe"}) {
                     try {
                        var0x.browse(URI.create(var4));
                     } catch (Exception var6) {
                        System.err.println("[Daamky] Не могу открыть: " + var6.getClass().getSimpleName());
                     }
                  }
               }
            }
         }, "daamky-startup-links");
         var0.setDaemon(true);
         var0.start();
      }
   }
}
