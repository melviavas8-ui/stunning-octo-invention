package klodovka.daamky.client.events;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;
import net.minecraft.world.entity.LivingEntity;

public class EntityDeathEvent implements Event {
   private final LivingEntity livingEntity;

   @Generated
   public EntityDeathEvent(LivingEntity var1) {
      this.livingEntity = var1;
   }

   @Generated
   public LivingEntity getLivingEntity() {
      return this.livingEntity;
   }
}
