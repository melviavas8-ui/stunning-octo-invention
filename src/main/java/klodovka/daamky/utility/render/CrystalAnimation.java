package klodovka.daamky.utility.render;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.math.Axis;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import klodovka.daamky.MinecraftAccess;
import klodovka.daamky.client.events.WorldRenderEvent;
import klodovka.daamky.utility.api.Wardrobe;
import klodovka.daamky.utility.game.FocusSlotEnum;
import klodovka.daamky.utility.misc.AnimationCache;
import klodovka.daamky.utility.misc.Class15;
import klodovka.daamky.utility.misc.HoveredData;

public final class CrystalAnimation implements MinecraftAccess {
   private static final int CONST_intValue = -1;
   private static final int CONST_intValue2 = 6;
   private static final double CONST_doubleValue = 9216.0;
   private static final float CONST_floatValue = 2.0F;
   private static final float CONST_floatValue2 = 6.2F;
   private static volatile boolean flag;
   private static final List<BlockPos> items = new ArrayList<>();
   private static final Map<Class15, int[]> items2 = new IdentityHashMap<>();
   private int intValue;

   public CrystalAnimation() {
      EventManager.register(this);
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1 -> this.tick());
   }

   public static boolean method4460(BlockState var0) {
      return flag && var0.is(Blocks.RESPAWN_ANCHOR);
   }

   private static HoveredData method4461(FocusSlotEnum var0) {
      Wardrobe var1 = Wardrobe.method2488();
      return var1 != null && var1.showSelf.isEnabled() ? var1.method2491(var0) : null;
   }

   private static Class15 method4462(HoveredData var0) {
      Wardrobe var1 = Wardrobe.method2488();
      return var0 != null && var1 != null ? var1.getRegistry().method1427(var0) : null;
   }

   public static boolean method4463(EndCrystalRenderState var0, PoseStack var1, SubmitNodeCollector var2) {
      HoveredData var3 = method4461(FocusSlotEnum.CRYSTAL);
      Class15 var4 = method4462(var3);
      if (var4 == null) {
         return false;
      } else {
         float var5 = var0.ageInTicks / 20.0F;
         int var6 = (int)(Double.doubleToLongBits(var0.x * 31.0 + var0.z) ^ Double.doubleToLongBits(var0.y));
         AnimationCache.Entry var7 = AnimationCache.method7621(var6, var3, false);
         var7.animationState.method6539(var4, "idle", var5);
         float[] var8 = var7.class16.method2139(var4, var7.animationState, var5, null);
         var1.pushPose();

         try {
            var1.translate(0.0F, 0.5F, 0.0F);
            var1.scale(0.5F, 0.5F, 0.5F);
            var1.translate(0.0F, 0.775F, 0.0F);
            var1.rotate(Axis.XP.rotationDegrees(180.0F));
            var1.scale(2.0F, 2.0F, 2.0F);
            BoneMatrices.method4787(var4, var8, 6, var1, var2, var0.lightCoords, OverlayTexture.NO_OVERLAY, true, var3.getRarity().isFlag(), -1);
         } finally {
            var1.popPose();
         }

         return true;
      }
   }

   private void tick() {
      boolean var1 = mc.level != null && mc.player != null && method4462(method4461(FocusSlotEnum.ANCHOR)) != null;
      if (!var1) {
         if (flag) {
            flag = false;
            if (mc.level != null && mc.player != null) {
               method4464(Math.max(6, mc.options.getEffectiveRenderDistance() + 1));
            }

            rebuild();
         }

         items.clear();
      } else if (!flag) {
         flag = true;
         method4464(6);
         rebuild();
         this.intValue = 0;
      } else {
         if (++this.intValue >= 5) {
            this.intValue = 0;
            method4464(6);
         }
      }
   }

   private static void rebuild() {
      if (mc.levelExtractor != null && mc.level != null) {
         for (BlockPos var1 : items) {
            mc.levelExtractor.setBlocksDirty(var1.getX(), var1.getY(), var1.getZ(), var1.getX(), var1.getY(), var1.getZ());
         }
      }
   }

   private static void method4464(int var0) {
      items.clear();
      if (mc.level != null && mc.player != null) {
         ChunkPos var1 = mc.player.chunkPosition();

         for (int var2 = var1.x() - var0; var2 <= var1.x() + var0; var2++) {
            for (int var3 = var1.z() - var0; var3 <= var1.z() + var0; var3++) {
               LevelChunk var4 = mc.level.getChunkSource().getChunk(var2, var3, ChunkStatus.FULL, false);
               if (var4 != null) {
                  LevelChunkSection[] var5 = var4.getSections();

                  for (int var6 = 0; var6 < var5.length; var6++) {
                     LevelChunkSection var7 = var5[var6];
                     if (var7 != null && !var7.hasOnlyAir() && var7.maybeHas(var0x -> var0x.is(Blocks.RESPAWN_ANCHOR))) {
                        int var8 = var4.getSectionYFromSectionIndex(var6) << 4;

                        for (int var9 = 0; var9 < 16; var9++) {
                           for (int var10 = 0; var10 < 16; var10++) {
                              for (int var11 = 0; var11 < 16; var11++) {
                                 if (var7.getBlockState(var11, var9, var10).is(Blocks.RESPAWN_ANCHOR)) {
                                    items.add(new BlockPos((var2 << 4) + var11, var8 + var9, (var3 << 4) + var10));
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static int[] method4465(Class15 var0) {
      return items2.computeIfAbsent(var0, var1 -> {
         ArrayList var2 = new ArrayList();

         for (int var3 = 0; var3 < var0.texts.length; var3++) {
            if (var0.texts[var3].startsWith("charge")) {
               var2.add(var3);
            }
         }

         return var2.stream().mapToInt(x -> (Integer)x).toArray();
      });
   }

   @EventTarget
   public void method4466(WorldRenderEvent var1) {
      if (flag && !items.isEmpty() && mc.level != null) {
         HoveredData var2 = method4461(FocusSlotEnum.ANCHOR);
         Class15 var3 = method4462(var2);
         if (var3 != null) {
            Vec3 var4 = mc.gameRenderer.mainCamera().position();
            float var5 = ((float)mc.level.getGameTime() + var1.getFloatValue()) / 20.0F;
            int[] var6 = method4465(var3);
            Pose var8 = var1.getMatrixStack().last();
            Matrix3f var9 = new Matrix3f(var8.pose());
            // 26.3: no immediate buffer source, submit all anchors into one collector and draw it right away
            OutlineVertexProvider.method1542(var7 -> {
            for (BlockPos var12 : items) {
               double var13 = var12.getX() + 0.5 - var4.x;
               double var15 = var12.getY() + 0.5 - var4.y;
               double var17 = var12.getZ() + 0.5 - var4.z;
               if (!(var13 * var13 + var15 * var15 + var17 * var17 > 9216.0)) {
                  BlockState var19 = mc.level.getBlockState(var12);
                  if (var19.is(Blocks.RESPAWN_ANCHOR)) {
                     AnimationCache.Entry var20 = AnimationCache.method7621(var12.hashCode(), var2, false);
                     var20.animationState.method6539(var3, "idle", var5);
                     float[] var21 = var20.class16.method2139(var3, var20.animationState, var5, null);
                     int var22 = var19.getValue(RespawnAnchorBlock.CHARGE);

                     for (int var23 = var22; var23 < var6.length; var23++) {
                        int var24 = var6[var23] * 9;
                        var21[var24 + 6] = 0.0F;
                        var21[var24 + 7] = 0.0F;
                        var21[var24 + 8] = 0.0F;
                     }

                     int var25 = net.minecraft.util.LightCoordsUtil.getLightCoords(mc.level, var12.above());
                     PoseStack var26 = new PoseStack();
                     var26.last().pose().set(var8.pose());
                     var26.last().normal().set(var9);
                     var26.translate(var13, var15, var17);
                     var26.rotate(Axis.XP.rotationDegrees(180.0F));
                     BoneMatrices.method4787(var3, var21, 6, var26, var7, var25, OverlayTexture.NO_OVERLAY, true, var2.getRarity().isFlag(), -1);
                  }
               }
            }
            });
         }
      }
   }
}
