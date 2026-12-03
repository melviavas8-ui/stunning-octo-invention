package klodovka.daamky;

import klodovka.daamky.base.rotation.BcCameraTestnerv;
import klodovka.daamky.utility.api.JointCodebook;
import klodovka.daamky.utility.misc.Handler2;

public interface DaamkyAccess extends Handler2 {
   Daamky daamky = Daamky.getInstance();
   JointCodebook jointCodebook = Daamky.getInstance().getJointCodebook();
   RotationManager rotationManager = Daamky.getInstance().getRotationManager();
   BcCameraTestnerv bcCameraTestnerv = rotationManager.getBcCameraTestnerv();
}
