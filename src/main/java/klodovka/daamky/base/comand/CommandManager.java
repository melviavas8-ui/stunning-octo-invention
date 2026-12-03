package klodovka.daamky.base.comand;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.tree.CommandNode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.server.permissions.PermissionSet;
import klodovka.daamky.Daamky;
import klodovka.daamky.base.comand.api.CommandAbstract;
import klodovka.daamky.base.comand.impl.BindsCommand;
import klodovka.daamky.base.comand.impl.CalcCommand;
import klodovka.daamky.base.comand.impl.ClipCommand;
import klodovka.daamky.base.comand.impl.ConfigCommand;
import klodovka.daamky.base.comand.impl.EmoteCommand;
import klodovka.daamky.base.comand.impl.ExchangeCommand;
import klodovka.daamky.base.comand.impl.FriendCommand;
import klodovka.daamky.base.comand.impl.GpsCommand;
import klodovka.daamky.base.comand.impl.HBotCommand;
import klodovka.daamky.base.comand.impl.JoinCommand;
import klodovka.daamky.base.comand.impl.JsCommand;
import klodovka.daamky.base.comand.impl.MacroCommand;
import klodovka.daamky.base.comand.impl.NameProtectCommand;
import klodovka.daamky.base.comand.impl.NeuroCommand;
import klodovka.daamky.base.comand.impl.NpcCommand;
import klodovka.daamky.base.comand.impl.RCTCommand;
import klodovka.daamky.base.comand.impl.RegionCommand;
import klodovka.daamky.base.comand.impl.RouteCommand;
import klodovka.daamky.base.comand.impl.SnowCommand;
import klodovka.daamky.base.comand.impl.SortCommand;
import klodovka.daamky.base.comand.impl.StaffCommand;
import klodovka.daamky.base.comand.impl.StreamerModeCommand;
import klodovka.daamky.base.comand.impl.TPCommand;
import klodovka.daamky.base.comand.impl.WardenCommand;
import klodovka.daamky.base.comand.impl.WayCommand;
import klodovka.daamky.base.comand.impl.WprofCommand;

public class CommandManager {
   private String prefix = ".";
   private final CommandDispatcher<SharedSuggestionProvider> dispatcher = new CommandDispatcher();
   private final SharedSuggestionProvider source = new ClientSuggestionProvider(null, Minecraft.getInstance(), PermissionSet.ALL_PERMISSIONS);
   private final List<CommandAbstract> commands = new ArrayList<>();

   public CommandManager() {
      this.init();
   }

   private void init() {
      this.registerCommand(new FriendCommand());
      this.registerCommand(new MacroCommand());
      this.registerCommand(new ClipCommand());
      this.registerCommand(new TPCommand());
      this.registerCommand(new ConfigCommand());
      this.registerCommand(new RCTCommand());
      this.registerCommand(new JoinCommand());
      this.registerCommand(new WayCommand());
      this.registerCommand(new GpsCommand());
      this.registerCommand(new BindsCommand());
      this.registerCommand(new NameProtectCommand());
      this.registerCommand(new StreamerModeCommand());
      this.registerCommand(new RegionCommand());
      this.registerCommand(new StaffCommand());
      this.registerCommand(new CalcCommand());
      this.registerCommand(new JsCommand());
      this.registerCommand(new ExchangeCommand());
      this.registerCommand(new RouteCommand());
      this.registerCommand(new HBotCommand());
      this.registerCommand(new SortCommand());
      this.registerCommand(new EmoteCommand());
      this.registerCommand(new WardenCommand());
      if (Daamky.method1502()) {
         this.registerCommand(new NeuroCommand());
         this.registerCommand(new SnowCommand());
         this.registerCommand(new NpcCommand());
      }

      if (Daamky.method1502() || System.getProperty("daamky.wprof") != null) {
         this.registerCommand(new WprofCommand());
      }
   }

   public Set<String> commandNames() {
      HashSet<String> var1 = new HashSet<>();

      for (CommandNode var3 : this.dispatcher.getRoot().getChildren()) {
         var1.add(var3.getName().toLowerCase(Locale.ROOT));
      }

      return var1;
   }

   public void registerCommand(CommandAbstract var1) {
      if (var1 != null) {
         var1.register(this.dispatcher);
         this.commands.add(var1);
      }
   }

   @Generated
   public String getPrefix() {
      return this.prefix;
   }

   @Generated
   public CommandDispatcher<SharedSuggestionProvider> getDispatcher() {
      return this.dispatcher;
   }

   @Generated
   public SharedSuggestionProvider getSource() {
      return this.source;
   }

   @Generated
   public List<CommandAbstract> getCommands() {
      return this.commands;
   }
}
