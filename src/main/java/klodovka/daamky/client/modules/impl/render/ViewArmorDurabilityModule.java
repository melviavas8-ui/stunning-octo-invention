package klodovka.daamky.client.modules.impl.render;

import net.minecraft.world.item.ItemStack;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.settings.BooleanSetting;
import klodovka.daamky.utility.game.Util14;
import klodovka.daamky.utility.misc.Util10;

@ModuleInfo(
   name = "View Armor Durability",
   category = ModuleCategory.RENDER,
   description = "module.viewarmordurability.description"
)
public class ViewArmorDurabilityModule extends Module {
   public static final ViewArmorDurabilityModule INSTANCE = new ViewArmorDurabilityModule();
   private final BooleanSetting naSebe = new BooleanSetting("module.viewArmorDurability.naSebe", true);
   private final BooleanSetting naEnemies = new BooleanSetting("module.viewArmorDurability.naEnemies", true);

   private ViewArmorDurabilityModule() {
   }

   public boolean method7550(ItemStack var1, boolean var2) {
      if (var1 == null || var1.isEmpty()) {
         return false;
      } else if (!Util10.method2181(var1)) {
         return false;
      } else if (var2 && !this.naSebe.isEnabled()) {
         return false;
      } else {
         return !var2 && Util14.method2640() ? false : var2 || this.naEnemies.isEnabled();
      }
   }

   public int method7551(ItemStack var1) {
      return var1.getBarColor();
   }
}
