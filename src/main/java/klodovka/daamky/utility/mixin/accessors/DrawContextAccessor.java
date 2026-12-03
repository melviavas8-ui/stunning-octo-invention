package klodovka.daamky.utility.mixin.accessors;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({GuiGraphicsExtractor.class})
public interface DrawContextAccessor {
   @Accessor("guiRenderState")
   GuiRenderState daamky$state();

   @Accessor("mouseX")
   int daamky$mouseX();

   @Accessor("mouseY")
   int daamky$mouseY();

   @Invoker("itemBar")
   void callDrawItemBar(ItemStack var1, int var2, int var3);

   @Invoker("itemCooldown")
   void callDrawCooldownProgress(ItemStack var1, int var2, int var3);
}
