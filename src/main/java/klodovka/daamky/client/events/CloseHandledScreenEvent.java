package klodovka.daamky.client.events;

import lombok.Generated;
import net.minecraft.client.gui.screens.Screen;
import klodovka.daamky.CancellableEvent;

public class CloseHandledScreenEvent extends CancellableEvent {
   private final Screen screen;

   @Generated
   public CloseHandledScreenEvent(Screen var1) {
      this.screen = var1;
   }
}
