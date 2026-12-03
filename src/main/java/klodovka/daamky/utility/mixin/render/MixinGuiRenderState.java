package klodovka.daamky.utility.mixin.render;

import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.client.renderer.state.gui.GuiItemRenderState;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import klodovka.daamky.utility.render.GuiVertexBatch;
import klodovka.daamky.utility.render.ScissorFlusher;

@Mixin({GuiRenderState.class})
public class MixinGuiRenderState implements ScissorFlusher.Handler {
   @Unique
   private boolean daamky$pending;

   @Inject(
      method = {"addItem(Lnet/minecraft/client/renderer/state/gui/GuiItemRenderState;)V", "addText(Lnet/minecraft/client/renderer/state/gui/GuiTextRenderState;)V", "addPicturesInPictureState(Lnet/minecraft/client/renderer/state/gui/pip/PictureInPictureRenderState;)V", "addGuiElement(Lnet/minecraft/client/renderer/state/gui/GuiElementRenderState;)V", "addBlitToCurrentLayer(Lnet/minecraft/client/renderer/state/gui/BlitRenderState;)V", "addGlyphToCurrentLayer(Lnet/minecraft/client/renderer/state/gui/GuiElementRenderState;)V"},
      at = {@At("HEAD")}
   )
   private void daamky$markPending(CallbackInfo var1) {
      this.daamky$pending = true;
   }

   @Inject(
      method = {"reset()V"},
      at = {@At("HEAD")}
   )
   private void daamky$clearPending(CallbackInfo var1) {
      this.daamky$pending = false;
      GuiVertexBatch.clear();
   }

   @ModifyVariable(
      method = {"addGuiElement(Lnet/minecraft/client/renderer/state/gui/GuiElementRenderState;)V"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private GuiElementRenderState daamky$tintSimple(GuiElementRenderState var1) {
      return GuiVertexBatch.method102(var1);
   }

   @Inject(
      method = {"addItem(Lnet/minecraft/client/renderer/state/gui/GuiItemRenderState;)V"},
      at = {@At("HEAD")}
   )
   private void daamky$tintItem(GuiItemRenderState var1, CallbackInfo var2) {
      GuiVertexBatch.method98(var1);
   }

   @Inject(
      method = {"addPicturesInPictureState(Lnet/minecraft/client/renderer/state/gui/pip/PictureInPictureRenderState;)V"},
      at = {@At("HEAD")}
   )
   private void daamky$tintSpecial(PictureInPictureRenderState var1, CallbackInfo var2) {
      GuiVertexBatch.method98(var1);
   }

   @Override
   public boolean daamky$pending() {
      return this.daamky$pending;
   }
}
