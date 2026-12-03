package klodovka.daamky.utility.mixin.render;

import net.minecraft.client.renderer.state.gui.GuiTextRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import klodovka.daamky.utility.render.GuiVertexBatch;

@Mixin({GuiTextRenderState.class})
public class MixinTextGuiElementTint {
   @Shadow
   @Final
   @Mutable
   public int color;
   @Shadow
   @Final
   @Mutable
   public int backgroundColor;

   @Inject(
      method = {"<init>(Lnet/minecraft/client/gui/Font;Lnet/minecraft/util/FormattedCharSequence;Lorg/joml/Matrix3x2fc;IIIIZZLnet/minecraft/client/gui/navigation/ScreenRectangle;)V"},
      at = {@At("RETURN")}
   )
   private void daamky$tint(CallbackInfo var1) {
      float[] var2 = GuiVertexBatch.method97();
      if (var2 != null) {
         this.color = GuiVertexBatch.method100(this.color, var2, false);
         this.backgroundColor = GuiVertexBatch.method100(this.backgroundColor, var2, false);
      }
   }
}
