package klodovka.daamky.base.comand.impl;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.SharedSuggestionProvider;
import klodovka.daamky.ChatLogger;
import klodovka.daamky.base.comand.api.CommandAbstract;

public class GpsCommand extends CommandAbstract {
   public GpsCommand() {
      super("gps");
   }

   @Override
   public void execute(LiteralArgumentBuilder<SharedSuggestionProvider> var1) {
      var1.executes(var0 -> {
         ChatLogger.method2019("Используй .way");
         return 1;
      });
      var1.then(literal("help").executes(var0 -> {
         ChatLogger.method2019("Используй .way");
         return 1;
      }));
   }
}
