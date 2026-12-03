package klodovka.daamky.base.comand.api;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import lombok.Generated;
import net.minecraft.commands.SharedSuggestionProvider;
import org.jetbrains.annotations.NotNull;
import klodovka.daamky.DaamkyAccess;

public abstract class CommandAbstract implements DaamkyAccess {
   private final String command;

   public CommandAbstract(String var1) {
      this.command = var1;
   }

   public void register(CommandDispatcher<SharedSuggestionProvider> var1) {
      LiteralArgumentBuilder var2 = LiteralArgumentBuilder.literal(this.command);
      this.execute(var2);
      var1.register(var2);
   }

   public abstract void execute(LiteralArgumentBuilder<SharedSuggestionProvider> var1);

   @NotNull
   public static <T> RequiredArgumentBuilder<SharedSuggestionProvider, T> arg(String var0, ArgumentType<T> var1) {
      return RequiredArgumentBuilder.argument(var0, var1);
   }

   @NotNull
   public static LiteralArgumentBuilder<SharedSuggestionProvider> literal(String var0) {
      return LiteralArgumentBuilder.literal(var0);
   }

   @Generated
   public String getCommand() {
      return this.command;
   }
}
