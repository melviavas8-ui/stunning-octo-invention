package klodovka.daamky.client.events;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;
import klodovka.daamky.base.bot.client.BotClient;
import klodovka.daamky.base.bot.world.BotPlayer;
import klodovka.daamky.base.bot.world.BotWorld;

public class BotRespawnEvent implements Event {
   private final BotClient botClient;
   private final BotWorld botWorld;
   private final BotPlayer botPlayer;

   @Generated
   public BotClient getBot() {
      return this.botClient;
   }

   @Generated
   public BotWorld getWorld() {
      return this.botWorld;
   }

   @Generated
   public BotPlayer getPlayer() {
      return this.botPlayer;
   }

   @Generated
   public BotRespawnEvent(BotClient var1, BotWorld var2, BotPlayer var3) {
      this.botClient = var1;
      this.botWorld = var2;
      this.botPlayer = var3;
   }
}
