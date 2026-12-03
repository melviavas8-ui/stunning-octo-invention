package klodovka.daamky.client.events;

import lombok.Generated;
import klodovka.daamky.CancellableEvent;

public class FovEvent extends CancellableEvent {
   private int intValue;

   @Generated
   public int getIntValue() {
      return this.intValue;
   }

   @Generated
   public void setIntValue(int var1) {
      this.intValue = var1;
   }
}
