package klodovka.daamky.utility.mixin.render;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import klodovka.daamky.utility.misc.ScissorStack;

@Mixin({GuiGraphicsExtractor.class})
public abstract class MixinDrawContextScissor {
   @Inject(
      method = {"enableScissor(IIII)V"},
      at = {@At("TAIL")}
   )
   private void daamky$pushScissor(int var1, int var2, int var3, int var4, CallbackInfo var5) {
      ScissorStack.method1750(((GuiGraphicsExtractor)(Object)this).scissorStack.peek());
   }

   @Inject(
      method = {"disableScissor()V"},
      at = {@At("TAIL")}
   )
   private void daamky$popScissor(CallbackInfo var1) {
      ScissorStack.method1750(((GuiGraphicsExtractor)(Object)this).scissorStack.peek());
   }
}
