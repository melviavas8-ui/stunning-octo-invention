package klodovka.daamky.utility.mixin.world;

import com.darkmagician6.eventapi.EventManager;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import klodovka.daamky.client.events.EntityAddEvent;
import klodovka.daamky.utility.game.Util11;

@Mixin({ClientLevel.class})
public class MixinClientWorld {
   @Inject(
      method = {"addEntity(Lnet/minecraft/world/entity/Entity;)V"},
      at = {@At("RETURN")}
   )
   public void injectAddEntity(Entity var1, CallbackInfo var2) {
      EventManager.call(new EntityAddEvent(var1));
   }

   @Inject(
      method = {"sendBlockUpdated(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;I)V"},
      at = {@At("RETURN")}
   )
   public void daamky$snowBlockChanged(BlockPos var1, BlockState var2, BlockState var3, int var4, CallbackInfo var5) {
      Util11.method2330((ClientLevel)(Object)this, var1, var2, var3);
   }
}
