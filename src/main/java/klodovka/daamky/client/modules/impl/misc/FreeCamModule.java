package klodovka.daamky.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.Daamky;
import klodovka.daamky.base.Module;
import klodovka.daamky.base.font.Fonts;
import klodovka.daamky.client.events.CameraPosEvent;
import klodovka.daamky.client.events.DrawEvent;
import klodovka.daamky.client.events.MoveInputEvent;
import klodovka.daamky.client.events.WorldRenderEvent;
import klodovka.daamky.client.settings.SliderSetting;
import klodovka.daamky.utility.misc.MovementInputUtils;
import klodovka.daamky.utility.render.GlowUtil;
import klodovka.daamky.utility.render.MathUtils;

@ModuleInfo(
   name = "FreeCam",
   description = "module.freecam.description",
   category = ModuleCategory.MISC
)
public final class FreeCamModule extends Module {
   public static final FreeCamModule INSTANCE = new FreeCamModule();
   private final SliderSetting speedSetting = new SliderSetting("module.freeCam.speedSetting", 2.0F, 0.5F, 5.0F, 0.5F, "module.freeCam.speedSetting.desc", "x");
   public Vec3 vec3d;
   public Vec3 vec3d2;

   public Vec3 method1660() {
      return this.isEnabled() && this.vec3d != null ? this.vec3d : mc.getCameraEntity().getEyePosition();
   }

   private FreeCamModule() {
   }

   @Override
   public void onEnable() {
      Camera var1 = mc.getEntityRenderDispatcher() == null ? null : mc.getEntityRenderDispatcher().camera;
      this.vec3d2 = this.vec3d = var1 != null && mc.level != null ? new Vec3(var1.position().toVector3f()) : null;
      super.onEnable();
   }

   @Override
   public void onDisable() {
      mc.options.setCameraType(CameraType.FIRST_PERSON);
      super.onDisable();
   }

   @EventTarget
   public void method1661(WorldRenderEvent var1) {
      GlowUtil.method2230(
         mc.player.getBoundingBox().move(MathUtils.method2656(mc.player).subtract(mc.player.position())),
         daamky.getStyleManager().getClientColor(90).method7287(),
         1.0F
      );
   }

   @EventTarget
   public void method1662(DrawEvent var1) {
      if (this.vec3d != null) {
         String var2 = MathUtils.round((float)this.vec3d.x) + "   " + MathUtils.round((float)this.vec3d.y) + "   " + MathUtils.round((float)this.vec3d.z);
         float var3 = Fonts.MEDIUM.getWidth(var2, 7.0F);
         var1.getCustomDrawContext()
            .drawText(
               Fonts.MEDIUM.getFont(7.0F),
               var2,
               mc.getWindow().getGuiScaledWidth() / 2.0F - var3 / 2.0F,
               10.0F,
               Daamky.getInstance().getStyleManager().getCurrentStyle().getTextEnable().getDaamkyColor()
            );
      }
   }

   @EventTarget
   public void method1663(MoveInputEvent var1) {
      if (this.vec3d == null) {
         Entity var2 = mc.getCameraEntity();
         if (var2 == null) {
            var1.method3044();
            return;
         }

         this.vec3d2 = this.vec3d = var2.getEyePosition();
      }

      float var4 = this.speedSetting.getValue3();
      double[] var3 = MovementInputUtils.method7421(var4);
      this.vec3d2 = this.vec3d;
      this.vec3d = this.vec3d.add(var3[0], var1.getPlayerInput().jump() ? var4 : (var1.getPlayerInput().shift() ? -var4 : 0.0), var3[1]);
      var1.method3044();
   }

   @EventTarget
   public void method1664(CameraPosEvent var1) {
      if (this.vec3d == null && var1.getVec3d() != null) {
         this.vec3d2 = this.vec3d = var1.getVec3d();
      }

      if (this.vec3d2 != null && this.vec3d != null) {
         var1.setVec3d(MathUtils.method2655(this.vec3d2, this.vec3d));
         mc.options.setCameraType(CameraType.THIRD_PERSON_BACK);
      }
   }
}
