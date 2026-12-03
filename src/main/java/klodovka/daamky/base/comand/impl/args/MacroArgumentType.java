package klodovka.daamky.base.comand.impl.args;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import klodovka.daamky.utility.misc.KeyName;

public class MacroArgumentType implements ArgumentType<String> {
   private static final Collection<String> EXAMPLES = List.of("b");

   public static MacroArgumentType create() {
      return new MacroArgumentType();
   }

   public String parse(StringReader var1) throws CommandSyntaxException {
      String var2 = var1.readString();
      if (KeyName.method6704(var2) == -1) {
         throw new DynamicCommandExceptionType(var1x -> Component.literal("Нет такой клавиши " + var2)).create(var2);
      } else {
         return var2;
      }
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      return SharedSuggestionProvider.suggest(Arrays.stream(KeyName.values()).map(var0 -> var0.text), var2);
   }

   public Collection<String> getExamples() {
      return EXAMPLES;
   }
}
