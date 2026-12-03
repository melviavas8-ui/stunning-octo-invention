package klodovka.daamky.utility.misc;

import net.minecraft.world.phys.Vec3;

public interface Handler6 {
   double daamkyDLC$getPrevServerX();

   double daamkyDLC$getPrevServerY();

   double daamkyDLC$getPrevServerZ();

   void daamkyDLC$trackServerPos(double var1, double var3, double var5);

   Vec3 daamkyDLC$getServerDelta();
}
