package klodovka.daamky.utility.mixin.optimization;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.BubbleColumnUpParticle;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import klodovka.daamky.utility.misc.OptimizationFlags;
import klodovka.daamky.utility.render.FluidColorCache;

@Mixin({BubbleColumnUpParticle.class})
public abstract class MixinOptBubbleColumnUpParticle {
   @WrapOperation(
      method = {"tick()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;getFluidState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/material/FluidState;"
      )}
   )
   private FluidState daamky$cachedFluid(ClientLevel var1, BlockPos var2, Operation<FluidState> var3) {
      if (!OptimizationFlags.flag4) {
         return (FluidState)var3.call(new Object[]{var1, var2});
      } else {
         FluidState var4 = FluidColorCache.method7103(var1, var2);
         if (var4 == null) {
            var4 = (FluidState)var3.call(new Object[]{var1, var2});
            FluidColorCache.method7104(var2, var4);
         }

         return var4;
      }
   }
}
