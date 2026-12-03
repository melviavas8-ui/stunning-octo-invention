package klodovka.daamky.utility.mixin.network;

import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.InteractionHand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import klodovka.daamky.Rotation;
import klodovka.daamky.Daamky;

@Mixin({ServerboundUseItemPacket.class})
public class MixinPlayerInteractItemC2SPacket {
   @Shadow
   public float yRot;
   @Shadow
   public float xRot;

   @Inject(
      method = {"<init>(Lnet/minecraft/world/InteractionHand;IFF)V"},
      at = {@At("RETURN")}
   )
   private void modifyRotation(InteractionHand var1, int var2, float var3, float var4, CallbackInfo var5) {
      if (Daamky.getInstance().getRotationManager().getCurrentRotation() != null) {
         Rotation var6 = Daamky.getInstance().getRotationManager().getCurrentRotation();
         this.yRot = var6.getFloatValue();
         this.xRot = var6.getFloatValue2();
      }
   }
}
