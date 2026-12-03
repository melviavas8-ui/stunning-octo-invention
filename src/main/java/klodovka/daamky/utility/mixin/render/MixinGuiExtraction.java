package klodovka.daamky.utility.mixin.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import klodovka.daamky.base.font.MsdfRenderer;
import klodovka.daamky.utility.misc.ScissorStack;
import klodovka.daamky.utility.render.ImmediateRenderer;

// 26.3 extracts the whole GUI (Gui.extractRenderState) before the world is drawn, then GameRenderer.render() clears the
// frame. Daamky draws its HUD/menus immediately while the GUI is being extracted, so that would be wiped. Keep the
// 1.21.11 order instead: skip the call in extract() and run it in render() right before the vanilla GUI pass, after the
// world. Gui state that the world pass reads (isHudHidden) just lags one frame.
@Mixin({GameRenderer.class})
public class MixinGuiExtraction {
   @Unique
   private static DeltaTracker daamky$tracker;
   @Unique
   private static boolean daamky$renderLevel;
   @Unique
   private static boolean daamky$loaded;
   @Unique
   private static boolean daamky$pending;

   @Redirect(
      method = {"extract(Lnet/minecraft/client/DeltaTracker;Z)V"},
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;extractRenderState(Lnet/minecraft/client/DeltaTracker;ZZ)V")
   )
   private void daamky$deferGui(Gui var1, DeltaTracker var2, boolean var3, boolean var4) {
      daamky$tracker = var2;
      daamky$renderLevel = var3;
      daamky$loaded = var4;
      daamky$pending = true;
   }

   @Inject(method = {"render()V"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;render()V")})
   private void daamky$extractGui(CallbackInfo var1) {
      if (daamky$pending) {
         daamky$pending = false;
         Minecraft var2 = Minecraft.getInstance();
         ImmediateRenderer.method8003();

         try {
            var2.gui.extractRenderState(daamky$tracker, daamky$renderLevel, daamky$loaded);
            // the loading overlay asks for a full-frame clear colour; render() already cleared before it was set
            GuiRenderState var3 = var2.gameRenderer.gameRenderState().guiRenderState;
            if (!daamky$renderLevel && var3.clearColorOverride.w() > 0.0F) {
               RenderSystem.getDevice().createCommandEncoder().clearColorTexture(var2.gameRenderer.mainRenderTarget().getColorTexture(), var3.clearColorOverride);
            }
         } finally {
            MsdfRenderer.flushBatch();
            ImmediateRenderer.method8004();
            ScissorStack.clear();
         }
      }
   }
}
