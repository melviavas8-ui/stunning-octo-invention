package klodovka.daamky.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.world.effect.MobEffects;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.Rotation;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.events.Event5;
import klodovka.daamky.client.events.MoveInputEvent;
import klodovka.daamky.utility.misc.RotationRequest;

@ModuleInfo(
   name = "WaterRise",
   category = ModuleCategory.MOVEMENT,
   description = "module.waterrise.description"
)
public final class WaterRiseModule extends Module {
   public static final WaterRiseModule INSTANCE = new WaterRiseModule();
   public static final float CONST_floatValue = 1.0E-4F;
   private int intValue = -1073741824;

   private WaterRiseModule() {
   }

   private boolean active() {
      if (mc.player == null || mc.level == null || mc.gui.screen() != null) {
         return false;
      } else {
         return mc.player.isInWater() && !mc.player.isPassenger() && !mc.player.isFallFlying() && !mc.player.getAbilities().flying
            ? mc.options.keyJump.isDown() || this.method1741()
            : false;
      }
   }

   private boolean method1741() {
      return mc.options.keyShift.isDown() && !mc.options.keyJump.isDown();
   }

   @EventTarget
   public void onMoveInput(MoveInputEvent var1) {
      if (this.active()) {
         if (var1.getPlayerInput().forward()) {
            var1.method3039(true);
         }

         if (var1.getPlayerInput().shift()) {
            var1.method3040(false);
         }
      }
   }

   public void method1742() {
      if (mc.player != null && !mc.player.isSprinting() && this.canStartSprinting()) {
         mc.player.setSprinting(true);
      }
   }

   public boolean method1743() {
      return this.isEnabled() && this.active();
   }

   public float method1744() {
      if (mc.player == null || mc.player.isSprinting() || !this.canStartSprinting() || mc.player.tickCount - this.intValue < 10 && mc.player.tickCount >= this.intValue) {
         return 1.0E-4F;
      } else {
         this.intValue = mc.player.tickCount;
         mc.player.setSprinting(true);
         return 1.0F;
      }
   }

   private boolean canStartSprinting() {
      return mc.player.isUnderWater()
         && (mc.player.getFoodData().getFoodLevel() > 6 || mc.player.getAbilities().mayfly)
         && !mc.player.hasEffect(MobEffects.BLINDNESS)
         && !mc.player.isUsingItem();
   }

   @EventTarget
   public void method1745(Event5 var1) {
      if (this.active()) {
         float var2 = this.method1741() ? -90.0F : 90.0F;
         Rotation var3 = new Rotation(mc.player.getYRot(), var2);
         rotationManager.method7849(new RotationRequest(var3, () -> var3, bcCameraTestnerv.getRotationConfig()), 0, this);
      }
   }
}
