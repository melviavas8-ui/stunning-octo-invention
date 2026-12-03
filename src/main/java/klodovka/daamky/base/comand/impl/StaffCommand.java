package klodovka.daamky.base.comand.impl;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.SharedSuggestionProvider;
import klodovka.daamky.ChatLogger;
import klodovka.daamky.Daamky;
import klodovka.daamky.base.comand.api.CommandAbstract;
import klodovka.daamky.base.comand.impl.args.PlayerArgumentType;
import klodovka.daamky.base.comand.impl.args.StaffArgumentType;

public class StaffCommand extends CommandAbstract {
   public StaffCommand() {
      super("staff");
   }

   @Override
   public void execute(LiteralArgumentBuilder<SharedSuggestionProvider> var1) {
      var1.then(literal("add").then(arg("player", PlayerArgumentType.create()).executes(var0 -> {
         String var1x = (String)var0.getArgument("player", String.class);
         if (Daamky.getInstance().getStaffName().getItems().contains(var1x)) {
            ChatLogger.method2020(ChatLogger.Type.WARN, "Уже добавлен " + var1x);
            return 1;
         } else {
            Daamky.getInstance().getStaffName().add(var1x);
            ChatLogger.method2020(ChatLogger.Type.INFO, "Добавили " + var1x);
            return 1;
         }
      })));
      var1.then(literal("remove").then(arg("player", StaffArgumentType.create()).executes(var0 -> {
         String var1x = (String)var0.getArgument("player", String.class);
         Daamky.getInstance().getStaffName().remove(var1x);
         ChatLogger.method2020(ChatLogger.Type.INFO, var1x + " удален из стаффа");
         return 1;
      })));
      var1.then(literal("list").executes(var0 -> {
         ChatLogger.method2020(ChatLogger.Type.INFO, Daamky.getInstance().getStaffName().getItems().toString());
         return 1;
      }));
   }
}
