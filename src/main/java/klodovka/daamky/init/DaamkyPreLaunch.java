package klodovka.daamky.init;

import java.io.File;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import klodovka.daamky.release.ReleaseStartup;

public final class DaamkyPreLaunch implements PreLaunchEntrypoint {
   private static final String PROPERTY = "jdk.net.unixdomain.tmpdir";

   public void onPreLaunch() {
      ReleaseStartup.configure();
      if (FabricLoader.getInstance().isDevelopmentEnvironment() && System.getProperty("jdk.net.unixdomain.tmpdir") == null) {
         File var1 = FabricLoader.getInstance().getGameDir().resolve(".nio-tmp").toFile();
         if (var1.isDirectory() || var1.mkdirs()) {
            System.setProperty("jdk.net.unixdomain.tmpdir", var1.getAbsolutePath());
         }
      }
   }
}
