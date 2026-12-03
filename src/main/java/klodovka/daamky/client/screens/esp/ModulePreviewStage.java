package klodovka.daamky.client.screens.esp;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import klodovka.daamky.MatrixUtils;
import klodovka.daamky.MinecraftAccess;
import klodovka.daamky.RenderState;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.modules.impl.render.AmbientParticlesModule;
import klodovka.daamky.client.modules.impl.render.BlockESPModule;
import klodovka.daamky.client.modules.impl.render.ChamsModule;
import klodovka.daamky.client.modules.impl.render.EntityESPModule;
import klodovka.daamky.client.modules.impl.render.FireWorkESPModule;
import klodovka.daamky.client.modules.impl.render.HitParticlesModule;
import klodovka.daamky.client.modules.impl.render.TargetESPModule;
import klodovka.daamky.client.modules.impl.render.TotemParticlesModule;
import klodovka.daamky.client.modules.impl.render.WeatherModule;
import klodovka.daamky.client.modules.impl.render.WorldModule;
import klodovka.daamky.utility.misc.Enum3;
import klodovka.daamky.utility.misc.FrameTimer;
import klodovka.daamky.utility.render.EspScreen;
import klodovka.daamky.utility.render.OutlineVertexProvider;
import klodovka.daamky.utility.render.ScissorFlusher;
import klodovka.daamky.utility.render.display.base.BoundsData;
import klodovka.daamky.utility.render.display.base.MenuDrawContext;

public final class ModulePreviewStage implements MinecraftAccess {
   private static final float PX_PER_BLOCK = 96.0F;
   private static final float ARRIVAL_SPIN = 28.0F;
   private ModulePreviewStage.Kind kind = ModulePreviewStage.Kind.MODEL;
   private Module owner;
   private boolean open;
   private RemotePlayer dummy;
   private ClientLevel dummyWorld;
   private float modelYaw;
   private float modelPitch;
   private boolean draggingModel;
   private float arrival = 1.0F;
   private BoundsData bounds;

   public boolean isOpen() {
      return this.open;
   }

   public ModulePreviewStage.Kind kind() {
      return this.kind;
   }

   public boolean isLive() {
      return this.owner != null && this.owner.isEnabled();
   }

   public void show(ModulePreviewStage.Kind var1, Module var2) {
      if (!this.open || this.kind != var1) {
         this.arrival = 0.0F;
      }

      this.owner = var2;
      this.kind = var1;
      this.open = true;
      if (var1 != ModulePreviewStage.Kind.SHADER) {
         EspScreen.release();
      }

      if (var1 != ModulePreviewStage.Kind.FIREWORK) {
         FireWorkESPModule.INSTANCE.method244();
      }
   }

   public void hide() {
      this.open = false;
      this.bounds = null;
      this.draggingModel = false;
      EspScreen.release();
      FireWorkESPModule.INSTANCE.method244();
   }

   public void releaseModel() {
      this.dummy = null;
      this.dummyWorld = null;
   }

   public void render(MenuDrawContext var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      if (var8 <= 0.001F) {
         this.bounds = null;
      } else {
         this.bounds = this.open ? new BoundsData(var4, var5, var6, var7) : null;
         this.arrival = Mth.lerp(0.12F, this.arrival, 1.0F);
         if (this.arrival > 0.999F) {
            this.arrival = 1.0F;
         }

         boolean var10 = this.isLive();
         if (this.kind == ModulePreviewStage.Kind.WORLD_WEATHER) {
            if (var10) {
               var1.enableScissor(var4, var5, var4 + var6, var5 + var7);

               try {
                  WeatherModule.INSTANCE.method3119(var1, var4, var5, var6, var7, var8);
               } finally {
                  var1.disableScissor();
               }
            }
         } else if (this.kind != ModulePreviewStage.Kind.FIREWORK && this.kind != ModulePreviewStage.Kind.BLOCK) {
            LivingEntity var11 = this.previewEntity();
            if (var11 != null) {
               float var12 = var4 + var6 / 2.0F;
               float var13;
               float var14 = (var13 = var5 + var7 / 2.0F + 8.0F) + 86.399994F;
               float var15 = var7 / 2.0F;
               float var16 = viewAngle(-this.modelYaw) + 28.0F * (1.0F - this.arrival);
               float var17 = viewAngle(-this.modelPitch);
               boolean var18;
               if (var18 = this.open && var10 && this.kind == ModulePreviewStage.Kind.SHADER && var9 >= 0.995F) {
                  EspScreen.method6551(var1, () -> this.drawModel(var1, var4, var6, var13, var15, var16, var17, var11));
               }

               var1.enableScissor(var4, var5, var4 + var6, var5 + var7);

               try {
                  RenderState.method1883(1.0F, 1.0F, 1.0F, var8);

                  try {
                     this.drawModel(var1, var4, var6, var13, var15, var16, var17, var11);
                  } finally {
                     RenderState.method1883(1.0F, 1.0F, 1.0F, 1.0F);
                  }

                  if (!var10) {
                     return;
                  }

                  if (this.kind == ModulePreviewStage.Kind.ENTITY) {
                     EntityESPModule.INSTANCE.method619(var1, var12, var14, 96.0F, var5 + var7 - 4.0F, "Player", var8, var2, var3);
                  } else if (this.kind == ModulePreviewStage.Kind.PARTICLES_AMBIENT) {
                     AmbientParticlesModule.INSTANCE.method2392(var1, var12, var14, 96.0F, var8);
                  } else if (this.kind == ModulePreviewStage.Kind.PARTICLES_TOTEM) {
                     TotemParticlesModule.INSTANCE.method4699(var1, var12, var14, 96.0F, var8);
                  } else if (this.kind == ModulePreviewStage.Kind.PARTICLES_HIT) {
                     HitParticlesModule.INSTANCE.method7795(var1, var12, var14, 96.0F, var8);
                  } else if (this.kind == ModulePreviewStage.Kind.WORLD_VISUALS) {
                     WorldModule.INSTANCE.method5650(var1, var4, var5, var6, var7, var8);
                  } else if (this.kind == ModulePreviewStage.Kind.TARGET) {
                     TargetESPModule.INSTANCE.method2160(var1, var12, var14, 96.0F, var8, var16, var17);
                  }
               } finally {
                  var1.disableScissor();
               }

               if (var18) {
                  EspScreen.method6552(var1, var4, var5, var6, var7, var8);
               }

               RenderState.method1881();
            }
         } else if (var10) {
            var1.enableScissor(var4, var5, var4 + var6, var5 + var7);

            try {
               if (this.kind == ModulePreviewStage.Kind.FIREWORK) {
                  FireWorkESPModule.INSTANCE.method243(var1, var4, var5, var6, var7);
               } else {
                  BlockESPModule.INSTANCE.method7573(var1, var4 + var6 / 2.0F, var5 + var7 / 2.0F, 96.0F, var5 + var7 - 4.0F);
               }
            } finally {
               var1.disableScissor();
            }
         }
      }
   }

   private static float viewAngle(float var0) {
      return (float)Math.atan(var0 / 40.0F) * 20.0F;
   }

   private void drawModel(MenuDrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7, LivingEntity var8) {
      ChamsModule.flag3 = this.kind == ModulePreviewStage.Kind.CHAMS && this.isLive();
      boolean var9;
      if (var9 = this.kind == ModulePreviewStage.Kind.WORLD_VISUALS && this.isLive()) {
         WorldModule var10 = WorldModule.INSTANCE;
         FrameTimer.method753(var10.method5651(), 1.0F, 1.0F, 1.0F, var10.method5652());
      }

      float var28 = var8.yBodyRot;
      float var11 = var8.getYRot();
      float var12 = var8.getXRot();
      float var13 = var8.yHeadRot;
      float var14 = var8.yHeadRotO;

      try {
         float var15 = 180.0F + var6;
         var8.yBodyRot = var15;
         var8.setYRot(var15);
         var8.setXRot(0.0F);
         var8.yHeadRot = var15;
         var8.yHeadRotO = var15;
         Quaternionf var16 = new Quaternionf().rotateX(var7 * (float) (Math.PI / 180.0));
         Quaternionf var17 = new Quaternionf().rotateZ((float) Math.PI).mul(var16);
         float var18 = var8.getScale();
         Vector3f var19 = new Vector3f(0.0F, var8.getBbHeight() / 2.0F, 0.0F);
         float var20 = 96.0F / var18;
         PoseStack var21 = MatrixUtils.method666(var1.pose());
         var21.translate(var2 + var3 / 2.0F, var4, 50.0F);
         var21.scale(var20, var20, -var20);
         var21.translate(var19.x, var19.y, var19.z);
         var21.rotate(var17);
         ScissorFlusher.flush();
         EntityRenderDispatcher var22 = mc.getEntityRenderDispatcher();
         EntityRenderState var23 = var22.extractEntity(var8, 1.0F);
         var23.lightCoords = 240 << 16 | 240;
         var23.shadowPieces.clear();
         var23.outlineColor = 0;
         OutlineVertexProvider.method1540(var23);
         CameraRenderState var24 = OutlineVertexProvider.method1541(var8.position());
         var24.orientation = var16.conjugate(new Quaternionf()).rotateY((float) Math.PI);
         OutlineVertexProvider.method1542(var4x -> var22.submit(var23, var24, 0.0, 0.0, 0.0, var21, var4x));
         ScissorFlusher.flush();
      } finally {
         var8.yBodyRot = var28;
         var8.setYRot(var11);
         var8.setXRot(var12);
         var8.yHeadRot = var13;
         var8.yHeadRotO = var14;
         ChamsModule.flag3 = false;
         if (var9) {
            FrameTimer.method754();
         }
      }
   }

   private LivingEntity previewEntity() {
      if (mc.level == null) {
         return null;
      } else {
         if (this.dummy == null || this.dummyWorld != mc.level) {
            this.dummyWorld = mc.level;
            this.dummy = new RemotePlayer(mc.level, new GameProfile(UUID.nameUUIDFromBytes("daamky-esp-preview".getBytes()), "Player"));
         }

         return this.dummy;
      }
   }

   public boolean onMouseClicked(double var1, double var3, Enum3 var5) {
      if (!this.open || this.bounds == null || !this.bounds.contains(var1, var3)) {
         return false;
      } else if (this.kind == ModulePreviewStage.Kind.ENTITY && this.isLive() && EntityESPModule.INSTANCE.method561(var1, var3, var5)) {
         return true;
      } else {
         this.draggingModel = true;
         return true;
      }
   }

   public boolean onMouseDragged(double var1, double var3, double var5, double var7) {
      if (!this.open) {
         return false;
      } else if (this.kind == ModulePreviewStage.Kind.ENTITY && EntityESPModule.INSTANCE.method562(var1, var3)) {
         return true;
      } else if (!this.draggingModel) {
         return false;
      } else {
         this.modelYaw += (float)var5 * 1.4F;
         this.modelPitch = Mth.clamp(this.modelPitch + (float)var7 * 1.4F, -55.0F, 55.0F);
         return true;
      }
   }

   public void onMouseReleased() {
      this.draggingModel = false;
      EntityESPModule.INSTANCE.method563();
   }

   public static enum Kind {
      MODEL,
      CHAMS,
      TARGET,
      SHADER,
      ENTITY,
      FIREWORK,
      BLOCK,
      WORLD_WEATHER,
      WORLD_VISUALS,
      PARTICLES_AMBIENT,
      PARTICLES_TOTEM,
      PARTICLES_HIT;
   }
}
