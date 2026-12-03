package klodovka.daamky.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.Rotation;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.events.Event5;
import klodovka.daamky.client.events.MoveInputEvent;
import klodovka.daamky.client.events.UpdateEvent;
import klodovka.daamky.utility.misc.RotationRequest;
import klodovka.daamky.utility.network.UseItemUtils;

@ModuleInfo(
   name = "ElytraFly",
   category = ModuleCategory.MOVEMENT,
   description = "module.elytrafly.description"
)
public final class ElytraFlyModule extends Module {
   public static final ElytraFlyModule INSTANCE = new ElytraFlyModule();
   public boolean flag = false;

   private ElytraFlyModule() {
   }

   @Override
   public void onDisable() {
      this.flag = false;
      super.onDisable();
   }

   @EventTarget
   public void method2257(MoveInputEvent var1) {
      if (mc.player != null) {
         ItemStack var2 = mc.player.getItemBySlot(EquipmentSlot.CHEST);
         if (var2.is(Items.ELYTRA)) {
            if (mc.player.onGround()) {
               var1.method3041(true);
               this.flag = true;
            } else if (!mc.player.isFallFlying()) {
               if (!this.flag) {
                  UseItemUtils.method6503();
               } else {
                  this.flag = false;
               }
            } else {
               this.flag = false;
            }
         }
      }
   }

   @EventTarget
   public void method2258(Event5 var1) {
      daamky.getRotationManager()
         .method7849(
            new RotationRequest(new Rotation(mc.player.getYRot(), 0.0F), () -> new Rotation(mc.player.getYRot(), 0.0F), bcCameraTestnerv.getRotationConfig()),
            2,
            this
         );
   }

   @EventTarget
   public void method2259(UpdateEvent var1) {
      if (mc.player != null && mc.level != null) {
         ItemStack var2 = mc.player.getItemBySlot(EquipmentSlot.CHEST);
         if (var2.is(Items.ELYTRA)) {
            if (mc.player.isFallFlying()) {
               mc.player.setDeltaMovement(mc.player.getDeltaMovement().x, mc.player.getDeltaMovement().y + 0.0305, mc.player.getDeltaMovement().z);
            }
         }
      }
   }
}
