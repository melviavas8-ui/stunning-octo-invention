package klodovka.daamky.utility.mixin.render;

import net.minecraft.client.renderer.texture.TextureAtlas;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import klodovka.daamky.utility.misc.FoliageSprites;
import klodovka.daamky.utility.render.AtlasProfiler;

@Mixin({TextureAtlas.class})
public class MixinSpriteAtlasTexture {
   @Inject(
      method = {"uploadInitialContents()V"},
      at = {@At("TAIL")}
   )
   private void daamky$applyAnisotropy(CallbackInfo var1) {
      AtlasProfiler.method7952((TextureAtlas)(Object)this);
      LoggerFactory.getLogger("Daamky/Render").info("snow foliage painted: {} sprites", FoliageSprites.intValue);
   }
}
