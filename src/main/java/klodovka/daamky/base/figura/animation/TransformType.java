package klodovka.daamky.base.figura.animation;

import klodovka.daamky.base.figura.math.vector.FiguraVec3;
import klodovka.daamky.base.figura.model.FiguraModelPart;

public enum TransformType {
   POSITION(FiguraModelPart::animPosition),
   ROTATION(FiguraModelPart::animRotation),
   GLOBAL_ROT(FiguraModelPart::globalAnimRot),
   SCALE(FiguraModelPart::animScale);

   private final TransformType.ITransform function;

   TransformType(TransformType.ITransform function) {
      this.function = function;
   }

   public void apply(FiguraModelPart part, FiguraVec3 vec, boolean merge) {
      this.function.apply(part, vec, merge);
   }

   private interface ITransform {
      void apply(FiguraModelPart var1, FiguraVec3 var2, boolean var3);
   }
}
