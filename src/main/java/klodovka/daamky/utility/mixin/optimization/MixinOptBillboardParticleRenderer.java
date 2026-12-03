package klodovka.daamky.utility.mixin.optimization;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Camera;
import net.minecraft.client.particle.QuadParticleGroup;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import klodovka.daamky.utility.misc.OptimizationFlags;
import klodovka.daamky.utility.render.FluidColorCache;

@Mixin({QuadParticleGroup.class})
public abstract class MixinOptBillboardParticleRenderer {
   @WrapOperation(
      method = {"extractRenderState(Lnet/minecraft/client/renderer/culling/Frustum;Lnet/minecraft/client/Camera;F)Lnet/minecraft/client/renderer/state/level/ParticleGroupRenderState;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/culling/Frustum;pointInFrustum(DDD)Z"
      )}
   )
   private boolean daamky$lod(
      Frustum var1, double var2, double var4, double var6, Operation<Boolean> var8, Frustum var9, Camera var10, float var11, @Local SingleQuadParticle var12
   ) {
      if (!(Boolean)var8.call(new Object[]{var1, var2, var4, var6})) {
         return false;
      } else if (!OptimizationFlags.flag3) {
         return true;
      } else {
         Vec3 var13 = var10.position();
         double var14 = var2 - var13.x;
         double var16 = var4 - var13.y;
         double var18 = var6 - var13.z;
         return FluidColorCache.method7102(var12, var14 * var14 + var16 * var16 + var18 * var18);
      }
   }
}
