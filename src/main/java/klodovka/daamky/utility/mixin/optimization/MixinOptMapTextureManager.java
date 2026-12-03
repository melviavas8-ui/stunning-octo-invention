package klodovka.daamky.utility.mixin.optimization;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.MapTextureManager;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import klodovka.daamky.utility.misc.MapAtlas;
import klodovka.daamky.utility.misc.Util30;

@Mixin({MapTextureManager.class})
public abstract class MixinOptMapTextureManager implements Util30.Handler {
   @Shadow
   @Final
   private Int2ObjectMap<?> maps;
   @Shadow
   @Final
   public TextureManager textureManager;
   @Unique
   private MapAtlas daamky$atlasPool;

   @Override
   public MapAtlas daamky$getAtlasPool() {
      if (this.daamky$atlasPool == null) {
         this.daamky$atlasPool = new MapAtlas();
      }

      return this.daamky$atlasPool;
   }

   @Override
   public TextureManager daamky$getTextureManager() {
      return this.textureManager;
   }

   @Nullable
   @Override
   public MapAtlas.Data daamky$getAtlasSlot(int var1) {
      if (this.daamky$atlasPool != null && !this.daamky$atlasPool.isEmpty()) {
         return this.maps.get(var1) instanceof Util30.Handler2 var3 ? var3.daamky$getAtlasSlot() : null;
      } else {
         return null;
      }
   }

   @Inject(
      method = {"resetData()V"},
      at = {@At("RETURN")}
   )
   private void daamky$clearMapAtlas(CallbackInfo var1) {
      if (this.daamky$atlasPool != null) {
         this.daamky$atlasPool.method6152(this.textureManager);
      }
   }
}
