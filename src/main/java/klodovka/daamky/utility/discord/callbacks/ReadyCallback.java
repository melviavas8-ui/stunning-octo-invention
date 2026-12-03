package klodovka.daamky.utility.discord.callbacks;

import com.sun.jna.Callback;
import klodovka.daamky.utility.discord.utils.DiscordUser;

public interface ReadyCallback extends Callback {
   void apply(DiscordUser var1);
}
