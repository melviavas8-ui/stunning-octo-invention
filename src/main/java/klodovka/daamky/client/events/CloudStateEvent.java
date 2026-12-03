package klodovka.daamky.client.events;

import com.darkmagician6.eventapi.events.Event;
import klodovka.daamky.utility.misc.CloudConnectionState;

public class CloudStateEvent implements Event {
   private final CloudConnectionState.Type type;

   public CloudStateEvent(CloudConnectionState.Type var1) {
      this.type = var1;
   }

   public CloudConnectionState.Type getType() {
      return this.type;
   }

   public boolean method6858() {
      return this.type == CloudConnectionState.Type.ONLINE;
   }
}
