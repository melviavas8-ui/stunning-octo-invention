package klodovka.daamky.base.comand.impl.args;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import klodovka.daamky.Daamky;

public class FriendArgumentType implements ArgumentType<String> {
   private static final List<String> EXAMPLES = Daamky.getInstance().getFriends().getItems().stream().limit(5L).toList();

   public static FriendArgumentType create() {
      return new FriendArgumentType();
   }

   public String parse(StringReader var1) throws CommandSyntaxException {
      String var2 = var1.readString();
      if (!Daamky.getInstance().getFriends().method7627(var2)) {
         throw new DynamicCommandExceptionType(var1x -> Component.literal("У тебя нет друга " + var2)).create(var2);
      } else {
         return var2;
      }
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      return SharedSuggestionProvider.suggest(Daamky.getInstance().getFriends().getItems(), var2);
   }

   public Collection<String> getExamples() {
      return EXAMPLES;
   }
}
