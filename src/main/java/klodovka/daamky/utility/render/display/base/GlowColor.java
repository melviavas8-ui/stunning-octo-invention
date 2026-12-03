package klodovka.daamky.utility.render.display.base;

import java.util.List;
import lombok.Generated;
import klodovka.daamky.DaamkyColor;

public class GlowColor {
   public final DaamkyColor daamkyColor;
   public final DaamkyColor daamkyColor2;
   public final DaamkyColor daamkyColor3;
   public final DaamkyColor daamkyColor4;

   public GlowColor(DaamkyColor var1, DaamkyColor var2, DaamkyColor var3, DaamkyColor var4) {
      this.daamkyColor = var1;
      this.daamkyColor2 = var2;
      this.daamkyColor3 = var3;
      this.daamkyColor4 = var4;
   }

   public static GlowColor method8096(DaamkyColor var0, DaamkyColor var1, DaamkyColor var2, DaamkyColor var3) {
      return new GlowColor(var0, var1, var2, var3);
   }

   public static GlowColor method8097(DaamkyColor var0) {
      return new GlowColor(var0, var0, var0, var0);
   }

   public static GlowColor method8098(List<DaamkyColor> var0) {
      return new GlowColor((DaamkyColor)var0.get(0), (DaamkyColor)var0.get(1), (DaamkyColor)var0.get(2), (DaamkyColor)var0.get(3));
   }

   public GlowColor method8099() {
      return this;
   }

   public GlowColor method8100(float var1) {
      return new GlowColor(
         this.daamkyColor.method7294(var1), this.daamkyColor2.method7294(var1), this.daamkyColor3.method7294(var1), this.daamkyColor4.method7294(var1)
      );
   }

   @Generated
   public DaamkyColor getDaamkyColor() {
      return this.daamkyColor;
   }

   @Generated
   public DaamkyColor getDaamkyColor2() {
      return this.daamkyColor2;
   }

   @Generated
   public DaamkyColor getDaamkyColor3() {
      return this.daamkyColor3;
   }

   @Generated
   public DaamkyColor getDaamkyColor4() {
      return this.daamkyColor4;
   }
}
