package klodovka.daamky.utility.mixin.optimization;

import net.minecraft.client.renderer.state.MapRenderState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import klodovka.daamky.utility.misc.MapAtlas;
import klodovka.daamky.utility.misc.Util30;

@Mixin({MapRenderState.class})
public abstract class MixinOptMapRenderState implements Util30.Handler3 {
   @Unique
   private MapAtlas.Data daamky$atlasSlot;

   @Override
   public void daamky$setAtlasSlot(@Nullable MapAtlas.Data var1) {
      this.daamky$atlasSlot = var1;
   }

   @Nullable
   @Override
   public MapAtlas.Data daamky$getAtlasSlot() {
      return this.daamky$atlasSlot;
   }
}
