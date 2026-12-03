package klodovka.daamky.utility.mixin.optimization;

import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import klodovka.daamky.utility.misc.Util20;

@Mixin({BlockEntity.class})
public class MixinOptBlockEntity implements Util20.Handler {
   @Unique
   private Util20.Entry daamky$optData;

   @Override
   public Util20.Entry daamky$optData() {
      Util20.Entry var1 = this.daamky$optData;
      if (var1 == null) {
         var1 = new Util20.Entry();
         this.daamky$optData = var1;
      }

      return var1;
   }
}
