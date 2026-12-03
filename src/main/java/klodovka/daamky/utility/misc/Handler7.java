package klodovka.daamky.utility.misc;

import net.minecraft.world.phys.Vec3;
import klodovka.daamky.DaamkyColor;

public interface Handler7 {
   Vec3 method1556();

   Vec3 method1557();

   float getSize();

   float getAlpha();

   default float method1449(float var1) {
      return this.getAlpha();
   }

   DaamkyColor method1558();

   String method1559();

   float method1560();

   boolean method1555();
}
