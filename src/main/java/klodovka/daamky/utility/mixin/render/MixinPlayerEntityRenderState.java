package klodovka.daamky.utility.mixin.render;

import java.util.List;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import klodovka.daamky.utility.misc.Handler4;
import klodovka.daamky.utility.misc.HoveredData;

@Mixin({AvatarRenderState.class})
public class MixinPlayerEntityRenderState implements Handler4 {
   @Unique
   private String daamky$profileName;
   @Unique
   private List<HoveredData> daamky$wardrobeLoadout;

   @Override
   public String daamky$profileName() {
      return this.daamky$profileName;
   }

   @Override
   public void daamky$setProfileName(String var1) {
      this.daamky$profileName = var1;
   }

   @Override
   public List<HoveredData> daamky$wardrobeLoadout() {
      return this.daamky$wardrobeLoadout;
   }

   @Override
   public void daamky$setWardrobeLoadout(List<HoveredData> var1) {
      this.daamky$wardrobeLoadout = var1;
   }
}
