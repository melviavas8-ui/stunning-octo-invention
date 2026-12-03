package klodovka.daamky.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import lombok.Generated;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import klodovka.daamky.KeyEvent;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.PacketEvent;
import klodovka.daamky.StopWatch;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.events.PlayerMoveEvent;
import klodovka.daamky.client.events.UpdateEvent;
import klodovka.daamky.client.settings.ModeSetting;
import klodovka.daamky.client.settings.SliderSetting;
import klodovka.daamky.utility.network.InventoryUtils;
import klodovka.daamky.utility.network.UseItemUtils;

@ModuleInfo(
   name = "ElytraMotion",
   description = "module.elytramotion.description",
   category = ModuleCategory.MOVEMENT
)
public final class ElytraMotionModule extends Module {
   public static final ElytraMotionModule INSTANCE = new ElytraMotionModule();
   private final ModeSetting mode = new ModeSetting(
      "module.elytraMotion.mode", "module.elytraMotion.mode.desc", "module.elytraMotion.mode.distance", "module.elytraMotion.mode.smart"
   );
   private final SliderSetting distance = new SliderSetting(
      "module.elytraMotion.distance", 0.1F, 0.1F, 4.0F, 1.0F, "module.elytraMotion.distance.desc", "b", () -> this.mode.isSelected(0), null
   );
   private boolean flag = false;
   private final StopWatch stopWatch = new StopWatch();

   private ElytraMotionModule() {
   }

   @Override
   public void onEnable() {
      this.flag = false;
      super.onEnable();
   }

   @Override
   public void onDisable() {
      this.flag = false;
      super.onDisable();
   }

   @EventTarget
   public void method6853(KeyEvent var1) {
   }

   @EventTarget
   public void method6854(UpdateEvent var1) {
      if (!mc.player.isFallFlying()) {
         this.flag = false;
      } else {
         if (this.method6855()) {
            if (UseItemUtils.method6517() != null) {
               this.flag = true;
            } else if (this.stopWatch.method7546(300L) && !this.flag) {
               InventoryUtils.method929(Items.FIREWORK_ROCKET, InteractionHand.OFF_HAND);
               this.stopWatch.reset();
            }
         } else {
            this.flag = false;
         }
      }
   }

   public boolean method6855() {
      AABB var1 = ElytraTargetModule.INSTANCE.getBox();
      if (var1 == null) {
         return false;
      } else {
         return this.mode.isSelected(0)
            ? mc.player.distanceToSqr(var1.getCenter()) <= this.distance.getValue3() * this.distance.getValue3()
            : mc.player.getBoundingBox().intersects(ElytraTargetModule.INSTANCE.getBox());
      }
   }

   @EventTarget
   public void method6856(PlayerMoveEvent var1) {
      if (this.flag) {
         var1.setVec3d(Vec3.ZERO);
      }
   }

   @EventTarget
   public void method6857(PacketEvent var1) {
   }

   @Generated
   public boolean isFlag10() {
      return this.flag;
   }
}
