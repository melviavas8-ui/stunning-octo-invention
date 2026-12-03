package klodovka.daamky.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import net.minecraft.world.phys.Vec3;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.PacketEvent;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.events.PlayerMoveEvent;
import klodovka.daamky.client.events.PlayerTickEvent;
import klodovka.daamky.client.events.TickEvent;
import klodovka.daamky.client.events.UpdateEvent;
import klodovka.daamky.client.settings.BooleanSetting;
import klodovka.daamky.client.settings.ModeSetting;
import klodovka.daamky.utility.network.UseItemUtils;

@ModuleInfo(
   name = "AirStuck",
   description = "module.airsuck.description",
   category = ModuleCategory.MOVEMENT
)
public final class AirStuckModule extends Module {
   public static final AirStuckModule INSTANCE = new AirStuckModule();
   private final BooleanSetting onlyFalling = new BooleanSetting("module.airStuck.onlyFalling", "module.airStuck.onlyFalling.desc", false);
   private final ModeSetting mode = new ModeSetting("module.airSuck.mode", "module.airSuck.mode.desc", "1.21.4", "1.17.1");
   private Vec3 vec3d = Vec3.ZERO;
   private boolean frozen;
   private boolean flag;

   private AirStuckModule() {
   }

   @EventTarget
   public void method1577(PlayerMoveEvent var1) {
      if (this.method1581()) {
         var1.setVec3d(Vec3.ZERO);
      }
   }

   @EventTarget
   public void onTick(TickEvent var1) {
      if (mc.player != null) {
         if (!this.method1581()) {
            this.frozen = false;
            mc.player.setNoGravity(false);
         } else {
            if (!this.frozen) {
               this.frozen = true;
               this.flag = mc.player.onGround();
            }

            mc.player.setDeltaMovement(Vec3.ZERO);
            mc.player.setNoGravity(true);
         }
      }
   }

   @EventTarget
   public void method1578(PlayerTickEvent var1) {
      if (mc.player != null && this.frozen && this.flag && this.method1581()) {
         mc.player.setOnGround(true);
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (mc.player != null && this.method1581()) {
         if (this.method1580()) {
            if (var1.getPacket3() instanceof ServerboundMovePlayerPacket) {
               var1.setCancelled(true);
            }
         } else if (var1.getPacket3() instanceof Pos || var1.getPacket3() instanceof PosRot || var1.getPacket3() instanceof StatusOnly) {
            var1.setCancelled(true);
         }
      }
   }

   @EventTarget(0)
   public void method1579(UpdateEvent var1) {
      if (mc.player != null && !this.method1580() && this.method1581()) {
         if (Math.abs(daamky.getRotationManager().method7844().getFloatValue() - mc.player.yRotLast) != 0.0F
            || Math.abs(daamky.getRotationManager().method7844().getFloatValue2() - mc.player.xRotLast) != 0.0F) {
            UseItemUtils.method6533(0.0, daamky.getRotationManager().method7844());
         }
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      if (mc.player != null) {
         this.vec3d = mc.player.getDeltaMovement();
         this.frozen = false;
         if (this.method1581()) {
            mc.player.setNoGravity(true);
         }
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (mc.player != null) {
         if (!mc.player.onGround() && this.method1581() && this.vec3d != null) {
            mc.player.setDeltaMovement(this.vec3d);
         }

         mc.player.setNoGravity(false);
      }
   }

   private boolean method1580() {
      return this.mode.method2101("1.21.4");
   }

   private boolean method1581() {
      return mc.player != null && (!this.onlyFalling.isEnabled() || !mc.player.onGround() && mc.player.fallDistance > 0.0);
   }

   public void method1582() {
      this.onEnable();
   }
}
