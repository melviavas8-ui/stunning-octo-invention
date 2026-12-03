package klodovka.daamky.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.events.BlockCollisionEvent;
import klodovka.daamky.client.settings.SliderSetting;

@ModuleInfo(
   name = "NoSweetSlow",
   category = ModuleCategory.MOVEMENT,
   description = "module.nosweetslow.description"
)
public final class NoSweetSlowModule extends Module {
   public static final NoSweetSlowModule INSTANCE = new NoSweetSlowModule();
   private final SliderSetting speed = new SliderSetting("module.noSweetSlow.speed", 1.5F, 0.8F, 1.8F, 0.05F, "module.noSweetSlow.speed.desc", "x");

   private NoSweetSlowModule() {
   }

   @EventTarget
   public void method106(BlockCollisionEvent var1) {
      if (var1.getBlock() == Blocks.SWEET_BERRY_BUSH) {
         var1.setCancelled(true);
         mc.player.makeStuckInBlock(mc.level.getBlockState(var1.getBlockPos()), new Vec3(this.speed.getValue3(), 0.75, this.speed.getValue3()));
      }
   }
}
