package klodovka.daamky.utility.misc;

import java.util.List;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.jetbrains.annotations.Nullable;

public interface Handler4 {
   @Nullable
   String daamky$profileName();

   void daamky$setProfileName(@Nullable String var1);

   @Nullable
   List<HoveredData> daamky$wardrobeLoadout();

   void daamky$setWardrobeLoadout(@Nullable List<HoveredData> var1);

   @Nullable
   static String method3142(AvatarRenderState var0) {
      return ((Handler4)var0).daamky$profileName();
   }
}
