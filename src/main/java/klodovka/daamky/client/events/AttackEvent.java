package klodovka.daamky.client.events;

import lombok.Generated;
import net.minecraft.world.entity.Entity;
import klodovka.daamky.CancellableEvent;

public final class AttackEvent extends CancellableEvent {
   private final Entity entity;
   private final AttackEvent.Type type;

   @Generated
   public Entity getEntity() {
      return this.entity;
   }

   @Generated
   public AttackEvent.Type getType4() {
      return this.type;
   }

   @Generated
   public AttackEvent(Entity var1, AttackEvent.Type var2) {
      this.entity = var1;
      this.type = var2;
   }

   public static enum Type {
      POST,
      PRE;
   }
}
