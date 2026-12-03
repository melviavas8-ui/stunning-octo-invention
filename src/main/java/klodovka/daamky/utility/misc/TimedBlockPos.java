package klodovka.daamky.utility.misc;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import klodovka.daamky.Daamky;
import klodovka.daamky.client.events.WorldRenderEvent;
import klodovka.daamky.utility.render.GlowUtil;

public class TimedBlockPos {
   private BlockPos blockPos;
   private BlockPos blockPos2;
   private final klodovka.daamky.StopWatch stopWatch = new klodovka.daamky.StopWatch();

   public TimedBlockPos() {
      EventManager.register(this);
   }

   public void method474(BlockPos var1) {
      this.blockPos = var1;
      this.stopWatch.reset();
   }

   public void method475(BlockPos var1) {
      this.blockPos2 = var1;
      this.stopWatch.reset();
   }

   @EventTarget
   public void method476(WorldRenderEvent var1) {
      if (this.blockPos != null && this.blockPos2 != null && !this.stopWatch.method7546(5000L)) {
         GlowUtil.method2230(
            new AABB(new Vec3(this.blockPos), new Vec3(this.blockPos2)).inflate(1.5, 0.0, 1.5),
            Daamky.getInstance().getStyleManager().getClientColor(90).method7287(),
            1.0F
         );
      } else {
         if (this.blockPos != null) {
            GlowUtil.method2230(new AABB(this.blockPos), Daamky.getInstance().getStyleManager().getClientColor(90).method7287(), 1.0F);
         }

         if (this.blockPos2 != null) {
            GlowUtil.method2230(new AABB(this.blockPos2), Daamky.getInstance().getStyleManager().getClientColor(90).method7287(), 1.0F);
         }
      }
   }

   public void clear() {
      this.blockPos = null;
      this.blockPos2 = null;
   }

   @Generated
   public BlockPos getBlockPos() {
      return this.blockPos;
   }

   @Generated
   public BlockPos getBlockPos2() {
      return this.blockPos2;
   }

   @Generated
   public klodovka.daamky.StopWatch getStopWatch() {
      return this.stopWatch;
   }
}
