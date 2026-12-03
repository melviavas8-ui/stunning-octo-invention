package klodovka.daamky.utility.mixin.screen;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.BossHealthOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import klodovka.daamky.client.hud.WatermarkIslandHud;

@Mixin({BossHealthOverlay.class})
public class MixinBossBarHud {
   @Inject(
      method = {"extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void daamky$islandTakesOver(GuiGraphicsExtractor var1, CallbackInfo var2) {
      if (WatermarkIslandHud.method5669()) {
         var2.cancel();
      }
   }
}
