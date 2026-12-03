package klodovka.daamky.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Items;
import klodovka.daamky.ChatLogger;
import klodovka.daamky.KeyEvent;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.Daamky;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.events.MoveInputEvent;
import klodovka.daamky.client.settings.BindSetting;
import klodovka.daamky.client.settings.BooleanSetting;
import klodovka.daamky.utility.network.InventoryUtils;

@ModuleInfo(
   name = "ElytraHelper",
   description = "module.elytrahelper.description",
   category = ModuleCategory.MISC
)
public final class ElytraHelperModule extends Module {
   public static final ElytraHelperModule INSTANCE = new ElytraHelperModule();
   private final BindSetting elytraSetting = new BindSetting("module.elytraHelper.elytraSetting", "module.elytraHelper.elytraSetting.desc");
   private final BindSetting fireworkSetting = new BindSetting("module.elytraHelper.fireworkSetting", "module.elytraHelper.fireworkSetting.desc");
   private final BooleanSetting startSetting = new BooleanSetting("module.elytraHelper.startSetting", "module.elytraHelper.startSetting.desc", false);
   private final BooleanSetting sprintSetting = new BooleanSetting(
      "module.elytraHelper.sprintSetting", "module.elytraHelper.sprintSetting.desc", false, this.startSetting::isEnabled
   );
   private final BooleanSetting onlyHotBar = new BooleanSetting("module.elytraHelper.onlyHotBar", "module.elytraHelper.onlyHotBar.desc", false);

   @Override
   public void onEnable() {
      ChatLogger.method2019("Скорость больше с вкл спринтом + надо быть на версии 1.21.1 и ниже но на хв банит");
      super.onEnable();
   }

   private ElytraHelperModule() {
   }

   @EventTarget
   public void method7452(MoveInputEvent var1) {
      if (mc.player.isAlive() && mc.player.containerMenu instanceof InventoryMenu) {
         if (Daamky.getInstance().getTaskScheduler().method5116()
            && this.startSetting.isEnabled()
            && Objects.requireNonNull(mc.player).getItemBySlot(EquipmentSlot.CHEST).getItem().equals(Items.ELYTRA)) {
            if (mc.player.onGround()) {
               var1.method3041(true);
            } else if (!mc.player.isFallFlying()) {
               if (this.sprintSetting.isEnabled()
                  && mc.player.isSprintingPossible(true)
                  && !mc.player.horizontalCollision
                  && !mc.player.isUsingItem()
                  && !mc.player.isUnderWater()) {
                  mc.player.setSprinting(true);
               }

               var1.method3041(!mc.player.lastSentInput.jump());
            } else if (mc.player.isFallFlying() && mc.player.horizontalCollision) {
               var1.setPlayerInput(
                  new Input(
                     false,
                     var1.getPlayerInput().backward(),
                     var1.getPlayerInput().left(),
                     var1.getPlayerInput().right(),
                     var1.getPlayerInput().jump(),
                     var1.getPlayerInput().shift(),
                     var1.getPlayerInput().sprint()
                  )
               );
            }
         }
      }
   }

   @EventTarget
   public void method7453(KeyEvent var1) {
      if (var1.isPress(this.elytraSetting.getKeyCode())) {
         this.method7454();
      } else if (var1.isPress(this.fireworkSetting.getKeyCode()) && mc.player.isFallFlying()) {
         InventoryUtils.method929(Items.FIREWORK_ROCKET, InteractionHand.OFF_HAND);
      }
   }

   public void method7454() {
      Slot var1 = this.method7455();
      if (var1 != null) {
         InventoryUtils.method934(var1, 6, true, false);
      }
   }

   private Slot method7455() {
      return Objects.requireNonNull(mc.player).getItemBySlot(EquipmentSlot.CHEST).getItem().equals(Items.ELYTRA)
         ? InventoryUtils.method916(
            List.of(
               Items.NETHERITE_CHESTPLATE,
               Items.DIAMOND_CHESTPLATE,
               Items.CHAINMAIL_CHESTPLATE,
               Items.IRON_CHESTPLATE,
               Items.GOLDEN_CHESTPLATE,
               Items.LEATHER_CHESTPLATE
            ),
            Comparator.comparingInt(var0 -> var0.index)
         )
         : InventoryUtils.method912(mc.player.inventoryMenu, Items.ELYTRA, Comparator.comparingInt(var0 -> var0.index), var0 -> true);
   }

   public boolean method7456() {
      return this.onlyHotBar.isEnabled();
   }
}
