package klodovka.daamky.base.comand.impl;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import klodovka.daamky.Daamky;
import klodovka.daamky.DaamkyAccess;
import klodovka.daamky.base.comand.api.CommandAbstract;
import klodovka.daamky.utility.misc.HolyWorldServerTracker;
import klodovka.daamky.utility.misc.HudHolder;

public class RCTCommand extends CommandAbstract implements DaamkyAccess {
   public RCTCommand() {
      super("rct");
   }

   @Override
   public void execute(LiteralArgumentBuilder<SharedSuggestionProvider> var1) {
      var1.executes(var1x -> {
         HolyWorldServerTracker var2 = this.repository();
         if (!var2.isHolyWorldHere()) {
            HudHolder.method6969().method6972("0", Component.literal(" Не работает на этом " + ChatFormatting.RED + "сервере"));
            return 1;
         } else if (var2.method6149()) {
            HudHolder.method6969().method6972("️0", Component.literal(" Вы находитесь в режиме " + ChatFormatting.RED + "пвп"));
            return 1;
         } else {
            var2.reconnect(var2.currentAnarchyHere());
            return 1;
         }
      });
      var1.then(CommandAbstract.arg("anarchy", IntegerArgumentType.integer(1, 69)).executes(var1x -> {
         HolyWorldServerTracker var2 = this.repository();
         if (!var2.isHolyWorldHere()) {
            HudHolder.method6969().method6972("0", Component.literal(" Не работает на этом " + ChatFormatting.RED + "сервере"));
            return 1;
         } else if (var2.method6149()) {
            HudHolder.method6969().method6972("0", Component.literal(" Вы находитесь в режиме " + ChatFormatting.RED + "пвп"));
            return 1;
         } else {
            int var3 = (Integer)var1x.getArgument("anarchy", Integer.class);
            var2.reconnect(var3);
            return 1;
         }
      }));
   }

   private HolyWorldServerTracker repository() {
      return Daamky.getInstance().getHolyWorldServerTracker();
   }
}
