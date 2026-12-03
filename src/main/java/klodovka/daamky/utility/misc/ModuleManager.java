package klodovka.daamky.utility.misc;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.Generated;
import klodovka.daamky.KeyEvent;
import klodovka.daamky.MinecraftAccess;
import klodovka.daamky.Daamky;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.modules.impl.combat.AimAssistModule;
import klodovka.daamky.client.modules.impl.combat.AimBotModule;
import klodovka.daamky.client.modules.impl.combat.AntiBotModule;
import klodovka.daamky.client.modules.impl.combat.AuraModule;
import klodovka.daamky.client.modules.impl.combat.AutoExplosionModule;
import klodovka.daamky.client.modules.impl.combat.AutoMaceModule;
import klodovka.daamky.client.modules.impl.combat.AutoPotionModule;
import klodovka.daamky.client.modules.impl.combat.AutoSwapModule;
import klodovka.daamky.client.modules.impl.combat.AutoThrowModule;
import klodovka.daamky.client.modules.impl.combat.AutoTotemModule;
import klodovka.daamky.client.modules.impl.combat.AutoTrapModule;
import klodovka.daamky.client.modules.impl.combat.BlinkModule;
import klodovka.daamky.client.modules.impl.combat.BowAimBotModule;
import klodovka.daamky.client.modules.impl.combat.CriticalsModule;
import klodovka.daamky.client.modules.impl.combat.CrystalAuraModule;
import klodovka.daamky.client.modules.impl.combat.FakeLagModule;
import klodovka.daamky.client.modules.impl.combat.OffHandManagerModule;
import klodovka.daamky.client.modules.impl.combat.PvpHelperModule;
import klodovka.daamky.client.modules.impl.combat.ReachModule;
import klodovka.daamky.client.modules.impl.combat.ReachV3Module;
import klodovka.daamky.client.modules.impl.combat.RotationRecorderModule;
import klodovka.daamky.client.modules.impl.combat.TargetPearlModule;
import klodovka.daamky.client.modules.impl.combat.TrapTpModule;
import klodovka.daamky.client.modules.impl.combat.TridentAimbotModule;
import klodovka.daamky.client.modules.impl.combat.TriggerBotModule;
import klodovka.daamky.client.modules.impl.misc.ActionMapModule;
import klodovka.daamky.client.modules.impl.misc.AntiCheatProbeModule;
import klodovka.daamky.client.modules.impl.misc.AuctionScanModule;
import klodovka.daamky.client.modules.impl.misc.AutoAcceptModule;
import klodovka.daamky.client.modules.impl.misc.AutoAuthModule;
import klodovka.daamky.client.modules.impl.misc.AutoCapchaModule;
import klodovka.daamky.client.modules.impl.misc.AutoCraftModule;
import klodovka.daamky.client.modules.impl.misc.AutoDuelsModule;
import klodovka.daamky.client.modules.impl.misc.AutoInventoryModule;
import klodovka.daamky.client.modules.impl.misc.AutoLeaveModule;
import klodovka.daamky.client.modules.impl.misc.AutoPayModule;
import klodovka.daamky.client.modules.impl.misc.AutoRespawnModule;
import klodovka.daamky.client.modules.impl.misc.AutoToolModule;
import klodovka.daamky.client.modules.impl.misc.AutoUseModule;
import klodovka.daamky.client.modules.impl.misc.AutoWebModule;
import klodovka.daamky.client.modules.impl.misc.CameraTweaksModule;
import klodovka.daamky.client.modules.impl.misc.ChestStealerModule;
import klodovka.daamky.client.modules.impl.misc.ClickActionModule;
import klodovka.daamky.client.modules.impl.misc.CommandProbeModule;
import klodovka.daamky.client.modules.impl.misc.ContainerHelperModule;
import klodovka.daamky.client.modules.impl.misc.CrystalOptimizerModule;
import klodovka.daamky.client.modules.impl.misc.ElytraHelperModule;
import klodovka.daamky.client.modules.impl.misc.EmotesModule;
import klodovka.daamky.client.modules.impl.misc.EventTrackerModule;
import klodovka.daamky.client.modules.impl.misc.FakePlayerModule;
import klodovka.daamky.client.modules.impl.misc.FastBreakModule;
import klodovka.daamky.client.modules.impl.misc.FreeCamModule;
import klodovka.daamky.client.modules.impl.misc.InventorySettingModule;
import klodovka.daamky.client.modules.impl.misc.ItemDebugModule;
import klodovka.daamky.client.modules.impl.misc.ItemScrollerModule;
import klodovka.daamky.client.modules.impl.misc.NameProtectModule;
import klodovka.daamky.client.modules.impl.misc.NoFriendDamageModule;
import klodovka.daamky.client.modules.impl.misc.NoInteractModule;
import klodovka.daamky.client.modules.impl.misc.OpenWalsModule;
import klodovka.daamky.client.modules.impl.misc.PacketAuditModule;
import klodovka.daamky.client.modules.impl.misc.PathTeleportModule;
import klodovka.daamky.client.modules.impl.misc.PotionThrowerModule;
import klodovka.daamky.client.modules.impl.misc.PvpSafeModule;
import klodovka.daamky.client.modules.impl.misc.ResourcePackSpoofModule;
import klodovka.daamky.client.modules.impl.misc.SelfFlagModule;
import klodovka.daamky.client.modules.impl.misc.ServerHelperModule;
import klodovka.daamky.client.modules.impl.misc.ServerProbeModule;
import klodovka.daamky.client.modules.impl.misc.ShulkerPreviewModule;
import klodovka.daamky.client.modules.impl.misc.StreamerModeModule;
import klodovka.daamky.client.modules.impl.misc.TapeMouseModule;
import klodovka.daamky.client.modules.impl.misc.ViaFabricFixModule;
import klodovka.daamky.client.modules.impl.movement.AirStuckModule;
import klodovka.daamky.client.modules.impl.movement.AutoElytraArmorModule;
import klodovka.daamky.client.modules.impl.movement.AutoSprintModule;
import klodovka.daamky.client.modules.impl.movement.BoatHighJumpModule;
import klodovka.daamky.client.modules.impl.movement.BoatLongJumpModule;
import klodovka.daamky.client.modules.impl.movement.CastleFlyModule;
import klodovka.daamky.client.modules.impl.movement.ElytraBoosterModule;
import klodovka.daamky.client.modules.impl.movement.ElytraFlyModule;
import klodovka.daamky.client.modules.impl.movement.ElytraMotionModule;
import klodovka.daamky.client.modules.impl.movement.ElytraTargetModule;
import klodovka.daamky.client.modules.impl.movement.GrimGlideModule;
import klodovka.daamky.client.modules.impl.movement.GuiWalkModule;
import klodovka.daamky.client.modules.impl.movement.NoDelayModule;
import klodovka.daamky.client.modules.impl.movement.NoFallModule;
import klodovka.daamky.client.modules.impl.movement.NoPushModule;
import klodovka.daamky.client.modules.impl.movement.NoSlowModule;
import klodovka.daamky.client.modules.impl.movement.NoSweetSlowModule;
import klodovka.daamky.client.modules.impl.movement.NoWebModule;
import klodovka.daamky.client.modules.impl.movement.ShulkerJumpModule;
import klodovka.daamky.client.modules.impl.movement.SlimeFlightModule;
import klodovka.daamky.client.modules.impl.movement.SpeedModule;
import klodovka.daamky.client.modules.impl.movement.SpiderModule;
import klodovka.daamky.client.modules.impl.movement.StrafeModule;
import klodovka.daamky.client.modules.impl.movement.TimerModule;
import klodovka.daamky.client.modules.impl.movement.VelocityModule;
import klodovka.daamky.client.modules.impl.movement.WallBypassModule;
import klodovka.daamky.client.modules.impl.movement.WaterRiseModule;
import klodovka.daamky.client.modules.impl.player.AHHelperModule;
import klodovka.daamky.client.modules.impl.player.AncientFarmModule;
import klodovka.daamky.client.modules.impl.player.AppleFarmModule;
import klodovka.daamky.client.modules.impl.player.AutoBrewingModule;
import klodovka.daamky.client.modules.impl.player.AutoFarmRW;
import klodovka.daamky.client.modules.impl.player.AutoLootModule;
import klodovka.daamky.client.modules.impl.player.AutoMineModule;
import klodovka.daamky.client.modules.impl.player.AutoWardenModule;
import klodovka.daamky.client.modules.impl.player.AutoZamokModule;
import klodovka.daamky.client.modules.impl.player.BaseFinderModule;
import klodovka.daamky.client.modules.impl.player.BotModule;
import klodovka.daamky.client.modules.impl.player.CropFarmerModule;
import klodovka.daamky.client.modules.impl.player.EndLooterModule;
import klodovka.daamky.client.modules.impl.player.TpKeyFinderModule;
import klodovka.daamky.client.modules.impl.player.TpLootModule;
import klodovka.daamky.client.modules.impl.player.WarpFarmModule;
import klodovka.daamky.client.modules.impl.player.XrayBypassModule;
import klodovka.daamky.client.modules.impl.render.AmbientParticlesModule;
import klodovka.daamky.client.modules.impl.render.AntiInvisibleModule;
import klodovka.daamky.client.modules.impl.render.ArrowsModule;
import klodovka.daamky.client.modules.impl.render.BetterMinecraftModule;
import klodovka.daamky.client.modules.impl.render.BlockESPModule;
import klodovka.daamky.client.modules.impl.render.ChamsModule;
import klodovka.daamky.client.modules.impl.render.CloudWaypointsModule;
import klodovka.daamky.client.modules.impl.render.CrimsonEmbersModule;
import klodovka.daamky.client.modules.impl.render.CrosshairModule;
import klodovka.daamky.client.modules.impl.render.ESPModule;
import klodovka.daamky.client.modules.impl.render.EntityESPModule;
import klodovka.daamky.client.modules.impl.render.FireWorkESPModule;
import klodovka.daamky.client.modules.impl.render.HandsModule;
import klodovka.daamky.client.modules.impl.render.HitParticlesModule;
import klodovka.daamky.client.modules.impl.render.InterfaceModule;
import klodovka.daamky.client.modules.impl.render.JumpCircleModule;
import klodovka.daamky.client.modules.impl.render.MenuModule;
import klodovka.daamky.client.modules.impl.render.NoRenderModule;
import klodovka.daamky.client.modules.impl.render.OptimizationModule;
import klodovka.daamky.client.modules.impl.render.ParticlesModule;
import klodovka.daamky.client.modules.impl.render.PartyMarksModule;
import klodovka.daamky.client.modules.impl.render.PredictionsModule;
import klodovka.daamky.client.modules.impl.render.ShaderESPModule;
import klodovka.daamky.client.modules.impl.render.ShaderHandModule;
import klodovka.daamky.client.modules.impl.render.SwingAnimationModule;
import klodovka.daamky.client.modules.impl.render.TargetESPModule;
import klodovka.daamky.client.modules.impl.render.TotemParticlesModule;
import klodovka.daamky.client.modules.impl.render.ViewArmorDurabilityModule;
import klodovka.daamky.client.modules.impl.render.ViewModelModule;
import klodovka.daamky.client.modules.impl.render.WeatherModule;
import klodovka.daamky.client.modules.impl.render.WorldModule;
import klodovka.daamky.client.modules.impl.render.WorldTweaksModule;
import klodovka.daamky.client.screens.nlgui.BindCapture;

public final class ModuleManager implements MinecraftAccess {
   private final List<Module> items = new CopyOnWriteArrayList<>();

   public ModuleManager() {
      this.init();
      EventManager.register(this);
   }

   private void init() {
      this.method2476();
      this.method2477();
      this.method2478();
      this.method2479();
      this.method2480();
      InterfaceModule.INSTANCE.setToggled(true);
   }

   private void method2476() {
      if (Daamky.method1502()) {
         this.method2481(RotationRecorderModule.INSTANCE);
      }

      this.method2481(AimAssistModule.INSTANCE);
      this.method2481(AuraModule.INSTANCE);
      this.method2481(ReachModule.INSTANCE);
      this.method2481(AutoSwapModule.INSTANCE);
      this.method2481(TriggerBotModule.INSTANCE);
      this.method2481(OffHandManagerModule.INSTANCE);
      this.method2481(ElytraTargetModule.INSTANCE);
      this.method2481(CriticalsModule.INSTANCE);
      this.method2481(AutoMaceModule.INSTANCE);
      this.method2481(TargetPearlModule.INSTANCE);
      this.method2481(AutoTrapModule.INSTANCE);
      this.method2481(CrystalAuraModule.INSTANCE);
      this.method2481(AutoTotemModule.INSTANCE);
      this.method2481(AntiBotModule.INSTANCE);
      this.method2481(InventorySettingModule.INSTANCE);
      this.method2481(BlinkModule.INSTANCE);
      this.method2481(TrapTpModule.INSTANCE);
      this.method2481(FakeLagModule.INSTANCE);
      this.method2481(ReachV3Module.INSTANCE);
      this.method2481(AutoThrowModule.INSTANCE);
      this.method2481(AutoPotionModule.INSTANCE);
      this.method2481(PvpHelperModule.INSTANCE);
   }

   private void method2477() {
      this.method2481(AutoSprintModule.INSTANCE);
      this.method2481(ElytraBoosterModule.INSTANCE);
      this.method2481(CastleFlyModule.INSTANCE);
      this.method2481(GrimGlideModule.INSTANCE);
      this.method2481(SlimeFlightModule.INSTANCE);
      this.method2481(ElytraFlyModule.INSTANCE);
      this.method2481(VelocityModule.INSTANCE);
      this.method2481(NoWebModule.INSTANCE);
      this.method2481(GuiWalkModule.INSTANCE);
      this.method2481(NoSlowModule.INSTANCE);
      this.method2481(NoFallModule.INSTANCE);
      this.method2481(WaterRiseModule.INSTANCE);
      this.method2481(SpiderModule.INSTANCE);
      this.method2481(SpeedModule.INSTANCE);
      this.method2481(TimerModule.INSTANCE);
      this.method2481(ElytraMotionModule.INSTANCE);
      this.method2481(AutoElytraArmorModule.INSTANCE);
      this.method2481(BoatHighJumpModule.INSTANCE);
      this.method2481(BoatLongJumpModule.INSTANCE);
      this.method2481(ShulkerJumpModule.INSTANCE);
      this.method2481(StrafeModule.INSTANCE);
      this.method2481(AirStuckModule.INSTANCE);
      this.method2481(WallBypassModule.INSTANCE);
   }

   private void method2478() {
      this.method2481(InterfaceModule.INSTANCE);
      this.method2481(BetterMinecraftModule.INSTANCE);
      this.method2481(OptimizationModule.INSTANCE);
      this.method2481(AntiInvisibleModule.INSTANCE);
      this.method2481(ArrowsModule.INSTANCE);
      this.method2481(MenuModule.INSTANCE);
      this.method2481(NoRenderModule.INSTANCE);
      this.method2481(PredictionsModule.INSTANCE);
      this.method2481(ESPModule.INSTANCE);
      this.method2481(BlockESPModule.INSTANCE);
      this.method2481(HandsModule.INSTANCE);
      this.method2481(SwingAnimationModule.INSTANCE);
      this.method2481(CrosshairModule.INSTANCE);
      this.method2481(ViewModelModule.INSTANCE);
      this.method2481(WorldTweaksModule.INSTANCE);
      this.method2481(WeatherModule.INSTANCE);
      this.method2481(WorldModule.INSTANCE);
      this.method2481(ChamsModule.INSTANCE);
      this.method2481(EntityESPModule.INSTANCE);
      this.method2481(CloudWaypointsModule.INSTANCE);
      this.method2481(PartyMarksModule.INSTANCE);
      this.method2481(TargetESPModule.INSTANCE);
      this.method2481(CrimsonEmbersModule.INSTANCE);
      this.method2481(ShaderHandModule.INSTANCE);
      this.method2481(AutoExplosionModule.INSTANCE);
      this.method2481(JumpCircleModule.INSTANCE);
      this.method2481(AmbientParticlesModule.INSTANCE);
      this.method2481(HitParticlesModule.INSTANCE);
      this.method2481(TotemParticlesModule.INSTANCE);
      this.method2481(ParticlesModule.INSTANCE);
      this.method2481(ViewArmorDurabilityModule.INSTANCE);
      this.method2481(FireWorkESPModule.INSTANCE);
   }

   private void method2479() {
      this.method2481(AutoToolModule.INSTANCE);
      this.method2481(NoDelayModule.INSTANCE);
      this.method2481(NoSweetSlowModule.INSTANCE);
      this.method2481(NoPushModule.INSTANCE);
      this.method2481(OpenWalsModule.INSTANCE);
      this.method2481(BaseFinderModule.INSTANCE);
      this.method2481(AppleFarmModule.INSTANCE);
      this.method2481(AncientFarmModule.INSTANCE);
      this.method2481(FastBreakModule.INSTANCE);
      this.method2481(AutoLootModule.INSTANCE);
      this.method2481(AutoMineModule.INSTANCE);
      this.method2481(CropFarmerModule.INSTANCE);
      this.method2481(AutoZamokModule.INSTANCE);
      this.method2481(AutoBrewingModule.INSTANCE);
      this.method2481(BotModule.INSTANCE);
      this.method2481(AutoWardenModule.INSTANCE);
      this.method2481(EndLooterModule.INSTANCE);
      this.method2481(WarpFarmModule.INSTANCE);
      this.method2481(AutoFarmRW.INSTANCE);
      this.method2481(TpLootModule.INSTANCE);
      this.method2481(TpKeyFinderModule.INSTANCE);
   }

   private void method2480() {
      this.method2481(ResourcePackSpoofModule.INSTANCE);
      this.method2481(ViaFabricFixModule.INSTANCE);
      this.method2481(CrystalOptimizerModule.INSTANCE);
      this.method2481(EmotesModule.INSTANCE);
      this.method2481(AimBotModule.INSTANCE);
      this.method2481(BowAimBotModule.INSTANCE);
      this.method2481(TridentAimbotModule.INSTANCE);
      this.method2481(AuctionScanModule.INSTANCE);
      if (Daamky.method1502()) {
         this.method2481(ItemDebugModule.INSTANCE);
         this.method2481(ServerProbeModule.INSTANCE);
         this.method2481(PacketAuditModule.INSTANCE);
         this.method2481(CommandProbeModule.INSTANCE);
         this.method2481(AntiCheatProbeModule.INSTANCE);
         this.method2481(ActionMapModule.INSTANCE);
         this.method2481(SelfFlagModule.INSTANCE);
         this.method2481(FakePlayerModule.INSTANCE);
         this.method2481(PathTeleportModule.INSTANCE);
      }

      this.method2481(ShaderESPModule.INSTANCE);
      this.method2481(ShulkerPreviewModule.INSTANCE);
      this.method2481(ServerHelperModule.INSTANCE);
      this.method2481(PotionThrowerModule.INSTANCE);
      this.method2481(ElytraHelperModule.INSTANCE);
      this.method2481(ItemScrollerModule.INSTANCE);
      this.method2481(ClickActionModule.INSTANCE);
      this.method2481(FreeCamModule.INSTANCE);
      this.method2481(PvpSafeModule.INSTANCE);
      this.method2481(CameraTweaksModule.INSTANCE);
      this.method2481(AutoAuthModule.INSTANCE);
      this.method2481(AutoCapchaModule.INSTANCE);
      this.method2481(AutoPayModule.INSTANCE);
      this.method2481(AutoDuelsModule.INSTANCE);
      this.method2481(AutoLeaveModule.INSTANCE);
      this.method2481(AHHelperModule.INSTANCE);
      this.method2481(AutoInventoryModule.INSTANCE);
      this.method2481(AutoCraftModule.INSTANCE);
      this.method2481(ContainerHelperModule.INSTANCE);
      this.method2481(NoInteractModule.INSTANCE);
      this.method2481(NoFriendDamageModule.INSTANCE);
      this.method2481(ChestStealerModule.INSTANCE);
      this.method2481(AutoAcceptModule.INSTANCE);
      this.method2481(EventTrackerModule.INSTANCE);
      this.method2481(AutoUseModule.INSTANCE);
      this.method2481(TapeMouseModule.INSTANCE);
      this.method2481(AutoRespawnModule.INSTANCE);
      this.method2481(NameProtectModule.INSTANCE);
      this.method2481(AutoWebModule.INSTANCE);
      this.method2481(XrayBypassModule.INSTANCE);
      this.method2481(StreamerModeModule.INSTANCE);
   }

   private void method2481(Module var1) {
      this.method2482(var1);
   }

   public void method2482(Module var1) {
      Objects.requireNonNull(var1, "module");
      if (this.items.stream().anyMatch(var1x -> var1x.getId().equals(var1.getId()))) {
         throw new IllegalArgumentException("Duplicate module id: " + var1.getId());
      } else {
         this.items.add(var1);
      }
   }

   public boolean method2483(Module var1) {
      if (var1 == null) {
         return false;
      } else {
         var1.setToggled(false);
         return this.items.remove(var1);
      }
   }

   public Module method2484(String var1) {
      return this.items.stream().filter(var1x -> var1x.getName().equalsIgnoreCase(var1)).findFirst().orElse(null);
   }

   public Set<Module> method2485() {
      LinkedHashSet var1 = new LinkedHashSet();

      for (Module var3 : this.items) {
         if (var3.isEnabled()) {
            var1.add(var3);
         }
      }

      return var1;
   }

   @EventTarget
   public void method2486(KeyEvent var1) {
      if (var1.getIntValue() == 1) {
         if (!BindCapture.isActive() || mc.gui.screen() == null || mc.gui.screen() != Daamky.getInstance().getNLMenuScreen()) {
            if (KeyName.method6703(MenuModule.INSTANCE.getKeyCode(), MenuModule.INSTANCE.getKeyModifiers(), var1.getKeyCode(), var1.getModifiers())) {
               MenuModule.INSTANCE.toggle();
            } else if (mc.gui.screen() == null) {
               for (Module var3 : this.items) {
                  if (KeyName.method6703(var3.getKeyCode(), var3.getKeyModifiers(), var1.getKeyCode(), var1.getModifiers())) {
                     var3.toggle();
                  }
               }
            }
         }
      }
   }

   @Generated
   public List<Module> getItems() {
      return this.items;
   }
}
