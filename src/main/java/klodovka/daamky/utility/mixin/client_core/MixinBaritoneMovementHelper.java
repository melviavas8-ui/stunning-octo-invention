package klodovka.daamky.utility.mixin.client_core;

import baritone.pathing.movement.MovementHelper;
import baritone.pathing.precompute.Ternary;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import klodovka.daamky.Daamky;
import klodovka.daamky.base.Module;

@Mixin(
   value = {MovementHelper.class},
   remap = false
)
public interface MixinBaritoneMovementHelper {
   @Inject(
      method = {"a(Lnet/minecraft/world/level/block/state/BlockState;)Lbaritone/pathing/precompute/Ternary;"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private static void daamky$walkThroughWeb(BlockState var0, CallbackInfoReturnable<Ternary> var1) {
      if (var0.getBlock() == Blocks.COBWEB && daamky$isAutoZamokEnabled()) {
         var1.setReturnValue(Ternary.a);
      }
   }

   @Inject(
      method = {"b(Lnet/minecraft/world/level/block/state/BlockState;)Z"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private static void daamky$walkIntoWeb(BlockState var0, CallbackInfoReturnable<Boolean> var1) {
      if (var0.getBlock() == Blocks.COBWEB && daamky$isAutoZamokEnabled()) {
         var1.setReturnValue(false);
      }
   }

   @Unique
   private static boolean daamky$isAutoZamokEnabled() {
      Module var0 = Daamky.getInstance().getModuleManager().method2484("AutoZamok");
      return var0 != null && var0.isEnabled();
   }
}
