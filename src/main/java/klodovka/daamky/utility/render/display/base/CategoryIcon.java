package klodovka.daamky.utility.render.display.base;

import lombok.Generated;
import net.minecraft.resources.Identifier;
import klodovka.daamky.Daamky;

public class CategoryIcon {
   private final Identifier identifier;

   public CategoryIcon(String var1) {
      if (var1.contains(":")) {
         this.identifier = Identifier.parse(var1);
      } else if (var1.contains("/")) {
         this.identifier = Daamky.method1501(var1);
      } else {
         this.identifier = Daamky.method1501("icons/category/" + var1);
      }
   }

   @Generated
   public Identifier getIdentifier() {
      return this.identifier;
   }
}
