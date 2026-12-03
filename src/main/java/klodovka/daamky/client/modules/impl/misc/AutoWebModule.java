package klodovka.daamky.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.Vec3;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.ModuleInfo;
import klodovka.daamky.Rotation;
import klodovka.daamky.StopWatch;
import klodovka.daamky.Daamky;
import klodovka.daamky.base.Module;
import klodovka.daamky.base.rotation.RotationUtils;
import klodovka.daamky.client.events.Event5;
import klodovka.daamky.client.events.Event9;
import klodovka.daamky.client.events.MoveInputEvent;
import klodovka.daamky.client.modules.impl.combat.AuraModule;
import klodovka.daamky.client.modules.impl.combat.AutoTotemModule;
import klodovka.daamky.client.modules.impl.combat.AutoTrapModule;
import klodovka.daamky.client.settings.ModeSetting;
import klodovka.daamky.client.settings.SliderSetting;
import klodovka.daamky.utility.game.TargetUtils;
import klodovka.daamky.utility.misc.MovementInputUtils;
import klodovka.daamky.utility.misc.RotationRequest;
import klodovka.daamky.utility.network.InventoryUtils;
import klodovka.daamky.utility.network.UseItemUtils;
import klodovka.daamky.utility.render.GlowUtil;
import klodovka.daamky.utility.render.KeyBindUtils;

@ModuleInfo(
   name = "AutoWeb",
   description = "module.autoweb.description",
   category = ModuleCategory.MISC
)
public final class AutoWebModule extends Module {
   public static final AutoWebModule INSTANCE = new AutoWebModule();
   private final SliderSetting distance = new SliderSetting("module.autoWeb.distance", 4.0F, 1.0F, 6.0F, 0.1F, "module.autoWeb.distance.desc", "b");
   private final SliderSetting searchXZ = new SliderSetting("module.autoWeb.searchXZ", 4.0F, 0.0F, 6.0F, 0.1F, "module.autoWeb.searchXZ.desc", "b");
   private final SliderSetting search = new SliderSetting("module.autoWeb.search", 4.0F, 1.0F, 6.0F, 0.1F, "module.autoWeb.search.desc", "b");
   private final ModeSetting hand = new ModeSetting("module.autoWeb.hand", "module.autoWeb.hand.desc", "module.autoWeb.rightHand", "module.autoWeb.leftHand");
   private Player playerEntity;
   private Slot slot = null;
   private Rotation rotation = null;
   private Rotation rotation2 = null;
   private AutoWebModule.Handler handler = null;
   private StopWatch stopWatch = new StopWatch();
   public List<BlockPos> list;
   private Set<BlockPos> items = Set.of();

   private AutoWebModule() {
   }

   @Override
   public void onEnable() {
      if (UseItemUtils.method6526()) {
         this.setEnabled(false);
      } else {
         super.onEnable();
      }
   }

   @EventTarget
   public void method278(Event9 var1) {
      if (mc.player != null && mc.level != null) {
         if (!AutoTrapModule.INSTANCE.isEnabled() || !AutoTrapModule.INSTANCE.method2427()) {
            if (!var1.isCancelled() && mc.player.tickCount % 2 == 0) {
               BlockHitResult var2 = this.handler != null ? this.handler.isRotate(Daamky.getInstance().getRotationManager().method7844()) : null;
               if (var2 != null && mc.player.getItemInHand(this.hand.isSelected(0) ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND).getItem() == Items.COBWEB) {
                  UseItemUtils.method6514(var2, this.hand.isSelected(0) ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND);
                  GlowUtil.method2230(new AABB(var2.getBlockPos()), -1, 1.0F);
                  this.rotation = null;
                  this.handler = null;
               }
            }
         }
      }
   }

   @EventTarget
   public void method279(Event5 var1) {
      if (!AutoTrapModule.INSTANCE.isEnabled() || !AutoTrapModule.INSTANCE.method2427()) {
         this.playerEntity = this.method284();
         if (this.playerEntity != null) {
            this.method280();
            Rotation var2 = this.rotation;
            if (var2 != null) {
               rotationManager.method7849(
                  new RotationRequest(var2, () -> bcCameraTestnerv.method1851(bcCameraTestnerv.getRotationConfig(), var2), bcCameraTestnerv.getRotationConfig()),
                  5,
                  this
               );
            }
         } else {
            this.method281();
            if (KeyBindUtils.method2630(AutoWebModule.class) && (KeyBindUtils.method2630(AutoTotemModule.class) || this.hand.isSelected(0))) {
               this.method282();
            }
         }
      }
   }

   public void method280() {
      if (!AutoTrapModule.INSTANCE.isEnabled() || !AutoTrapModule.INSTANCE.method2427()) {
         this.method281();

         try {
            Slot var1 = InventoryUtils.method909(mc.player.inventoryMenu, var0 -> var0.getItem().getItem() == Items.COBWEB);
            byte var2 = 0;
            if (var1 != null) {
               BlockPos var3 = this.playerEntity.blockPosition();
               AABB var4 = this.playerEntity.getBoundingBox().inflate(this.searchXZ.getValue3(), this.search.getValue3(), this.searchXZ.getValue3());
               this.list = UseItemUtils.method6506(var3, (int)Math.ceil(this.searchXZ.getValue3()), (int)Math.ceil(this.search.getValue3()))
                  .stream()
                  .filter(var1x -> {
                     BlockState var2x = mc.level.getBlockState(var1x);
                     return var2x.isAir() && var4.intersects(var1x.getX(), var1x.getY(), var1x.getZ(), var1x.getX() + 1, var1x.getY() + 1, var1x.getZ() + 1);
                  })
                  .sorted(Comparator.comparingDouble(var1x -> var1x.distSqr(var3)))
                  .toList();
               this.items = new HashSet<>(this.list);
               Vec3 var5 = mc.player.getEyePosition(1.0F);

               label84:
               for (BlockPos var7 : this.list) {
                  BlockState var9 = mc.level.getBlockState(var7);
                  if (var9.canBeReplaced() && !var9.isAir()) {
                     Rotation var8 = RotationUtils.method6912(new Vec3(var7.getX() + 0.5F, var7.getY() + 0.5F, var7.getZ() + 0.5F));
                     BlockHitResult var18 = TargetUtils.method3216(var5, var8, 3.0, var1x -> var1x != null && this.items.contains(var1x.getBlockPos()));
                     if (var18 != null && var18.getType() != Type.MISS) {
                        this.handler = var1x -> {
                           BlockHitResult var2x = TargetUtils.method3216(
                              mc.player.getEyePosition(1.0F),
                              var1x,
                              this.distance.getValue3(),
                              var1xx -> var1xx != null
                                 && !mc.level.getBlockState(var1xx.getBlockPos()).canBeReplaced()
                                 && this.items.contains(var1xx.getBlockPos().relative(var1xx.getDirection()))
                           );
                           return var2x != null && var2x.getType() != Type.MISS ? var2x : null;
                        };
                        this.rotation = var8;
                     }
                  } else {
                     Direction[] var10 = Direction.values();
                     int var11 = var10.length;
                     int var12 = 0;

                     while (true) {
                        if (var12 < var11) {
                           Direction var13 = var10[var12];
                           Vec3 var14 = Vec3.atCenterOf(var7).add(Vec3.atLowerCornerOf(var13.getUnitVec3i()).scale(0.5));
                           Rotation var15 = RotationUtils.method6913(var14);
                           BlockHitResult var16 = TargetUtils.method3216(
                              var5,
                              var15,
                              this.distance.getValue3(),
                              var1x -> var1x != null
                                 && !mc.level.getBlockState(var1x.getBlockPos()).canBeReplaced()
                                 && this.items.contains(var1x.getBlockPos().relative(var1x.getDirection()))
                           );
                           if (var16 == null || var16.getType() == Type.MISS) {
                              var12++;
                              continue;
                           }

                           if (var2 == 0) {
                              this.handler = var1x -> {
                                 BlockHitResult var2x = TargetUtils.method3216(
                                    mc.player.getEyePosition(1.0F),
                                    var1x,
                                    this.distance.getValue3(),
                                    var1xx -> var1xx != null
                                       && !mc.level.getBlockState(var1xx.getBlockPos()).canBeReplaced()
                                       && this.items.contains(var1xx.getBlockPos().relative(var1xx.getDirection()))
                                 );
                                 return var2x != null && var2x.getType() != Type.MISS ? var2x : null;
                              };
                              this.rotation = var15;
                           } else {
                              this.rotation2 = var15;
                           }

                           var2++;
                        }

                        if (var2 == 2) {
                           break label84;
                        }
                        break;
                     }
                  }
               }

               if (KeyBindUtils.method2630(AutoWebModule.class) && (KeyBindUtils.method2630(AutoTotemModule.class) || this.hand.isSelected(0))) {
                  if (var2 > 0) {
                     if (mc.player.getItemInHand(this.hand.isSelected(0) ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND).getItem() != Items.COBWEB) {
                        KeyBindUtils.method2627(
                           AutoWebModule.class, () -> InventoryUtils.method900(var1, this.hand.isSelected(0) ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND, true)
                        );
                        if (this.slot == null) {
                           this.slot = var1;
                        }
                     }
                  } else if (this.slot != null) {
                     this.method282();
                     return;
                  }
               }
            }
         } catch (Exception var17) {
            var17.printStackTrace();
         }
      }
   }

   private void method281() {
      this.rotation = null;
      this.rotation2 = null;
      this.handler = null;
   }

   private void method282() {
      if (this.slot != null) {
         Slot var1 = this.slot;
         KeyBindUtils.method2627(AutoWebModule.class, () -> InventoryUtils.method900(var1, this.hand.isSelected(0) ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND, true));
         this.slot = null;
      }
   }

   @Override
   public void onDisable() {
      if (mc.player != null) {
         this.method282();
      }

      this.slot = null;
      this.method281();
      this.playerEntity = null;
      super.onDisable();
   }

   @EventTarget
   private void method283(MoveInputEvent var1) {
      if (this.handler != null) {
         MovementInputUtils.method7426(var1, daamky.getRotationManager().method7844().getFloatValue(), mc.player.getYRot());
      }
   }

   public Player method284() {
      return mc.level
         .players()
         .stream()
         .filter(
            var1 -> var1 != mc.player
               && !Daamky.getInstance().getFriends().method7626(var1)
               && mc.player.distanceToSqr(var1) < (this.distance.getValue3() + 0.1) * (this.distance.getValue3() + 0.1)
         )
         .min(Comparator.comparingDouble(var0 -> mc.player.distanceToSqr(var0) - (var0 == AuraModule.INSTANCE.getLivingEntity22() ? 100 : 0)))
         .orElse(null);
   }

   public interface Handler {
      BlockHitResult isRotate(Rotation var1);
   }
}
