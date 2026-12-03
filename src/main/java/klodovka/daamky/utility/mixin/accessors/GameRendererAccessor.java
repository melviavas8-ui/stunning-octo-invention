package klodovka.daamky.utility.mixin.accessors;

import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({GameRenderer.class})
public interface GameRendererAccessor {
   @Accessor("screenEffectRenderer")
   ScreenEffectRenderer daamky$overlayRenderer();

   @Accessor("guiRenderer")
   GuiRenderer daamky$guiRenderer();

   @Accessor("fogRenderer")
   FogRenderer daamky$fogRenderer();

   @Accessor("featureRenderDispatcher")
   FeatureRenderDispatcher daamky$entityRenderDispatcher();
}
