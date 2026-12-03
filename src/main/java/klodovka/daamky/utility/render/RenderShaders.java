package klodovka.daamky.utility.render;

import com.mojang.renderpearl.api.pipeline.BlendFactor;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import klodovka.daamky.utility.render.Tesselator;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import lombok.Generated;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec2;
import org.joml.Matrix4f;
import klodovka.daamky.RenderState;
import klodovka.daamky.Daamky;
import klodovka.daamky.DaamkyColor;
import klodovka.daamky.base.font.MsdfRenderer;
import klodovka.daamky.client.modules.impl.render.InterfaceModule;
import klodovka.daamky.utility.misc.Handler2;
import klodovka.daamky.utility.misc.KawaseShaderKey;
import klodovka.daamky.utility.misc.ShadowShaderKey;
import klodovka.daamky.utility.render.display.base.CategoryIcon;
import klodovka.daamky.utility.render.display.base.GlowColor;
import klodovka.daamky.utility.render.display.base.ProxyDotRadiusData;

public final class RenderShaders implements Handler2 {
   public static final float CONST_floatValue = 0.8F;
   public static KawaseShaderKey kawaseShaderKey;
   public static KawaseShaderKey kawaseShaderKey2;
   public static KawaseShaderKey kawaseShaderKey3;
   public static KawaseShaderKey kawaseShaderKey4;
   private static ShadowShaderKey shadowShaderKey;
   private static KawaseShaderKey kawaseShaderKey5;
   private static KawaseShaderKey kawaseShaderKey6;
   private static KawaseShaderKey kawaseShaderKey7;
   private static KawaseShaderKey kawaseShaderKey8;
   private static KawaseShaderKey kawaseShaderKey9;
   private static KawaseShaderKey kawaseShaderKey10;
   private static KawaseShaderKey kawaseShaderKey11;
   private static KawaseShaderKey kawaseShaderKey12;
   private static KawaseShaderKey kawaseShaderKey13;
   private static KawaseShaderKey kawaseShaderKey14;
   private static KawaseShaderKey kawaseShaderKey15;
   public static GpuTextureView gpuTextureView;
   public static boolean flag = true;
   public static float[] floatValues;

   public static void method5255() {
      kawaseShaderKey = new KawaseShaderKey(Daamky.method1501("rectangle/data"), com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      kawaseShaderKey2 = new KawaseShaderKey(Daamky.method1501("batch_rectangle/data"), com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_TEX_COLOR);
      kawaseShaderKey3 = new KawaseShaderKey(Daamky.method1501("batch_shape/data"), VertexFormats.vertexFormat);
      kawaseShaderKey4 = new KawaseShaderKey(Daamky.method1501("batch_noise/data"), VertexFormats.vertexFormat);
      shadowShaderKey = new ShadowShaderKey(Daamky.method1501("drop_shadow/data"));
      kawaseShaderKey5 = new KawaseShaderKey(Daamky.method1501("squircle/data"), com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      kawaseShaderKey7 = new KawaseShaderKey(Daamky.method1501("squircle_texture/data"), com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_TEX_COLOR);
      kawaseShaderKey6 = new KawaseShaderKey(Daamky.method1501("texture/data"), com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_TEX_COLOR);
      kawaseShaderKey8 = new KawaseShaderKey(Daamky.method1501("border/data"), com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      kawaseShaderKey9 = new KawaseShaderKey(Daamky.method1501("corner/data"), com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      kawaseShaderKey10 = new KawaseShaderKey(Daamky.method1501("arc_border/data"), com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      kawaseShaderKey12 = new KawaseShaderKey(Daamky.method1501("loading/data"), com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      kawaseShaderKey13 = new KawaseShaderKey(Daamky.method1501("menu_background/data"), com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      kawaseShaderKey14 = new KawaseShaderKey(Daamky.method1501("media_background/data"), com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      kawaseShaderKey15 = new KawaseShaderKey(Daamky.method1501("gradient_rectangle/data"), com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      kawaseShaderKey11 = new KawaseShaderKey(Daamky.method1501("liquidglass/data"), com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_TEX_COLOR);
      SnowShader.method387();
   }

   private static void method5256(float var0, float var1, float var2, float var3, boolean var4) {
      BufferBuilder var5 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_TEX_COLOR);
      byte var6 = -1;
      float var7 = var4 ? 0.0F : 1.0F;
      float var8 = var4 ? 1.0F : 0.0F;
      var5.addVertex(var0, var1, 0.0F).setUv(0.0F, var8).setColor(-1);
      var5.addVertex(var0, var1 + var3, 0.0F).setUv(0.0F, var7).setColor(-1);
      var5.addVertex(var0 + var2, var1 + var3, 0.0F).setUv(1.0F, var7).setColor(-1);
      var5.addVertex(var0 + var2, var1, 0.0F).setUv(1.0F, var8).setColor(-1);
      ImmediateRenderer.method8015(var5.buildOrThrow());
   }

   public static void method5257(Matrix4f var0, Vec2 var1, Vec2 var2, DaamkyColor var3) {
      MsdfRenderer.flushBatch();

      try {
         RenderState.method1871();
         RenderState.method1873();
         RenderState.method1898("core/position_color");
         RenderState.method1902(1.0F);
         method5284();
         BufferBuilder var5 = Tesselator.getInstance().begin(PrimitiveTopology.DEBUG_LINE_STRIP, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
         var5.addVertex(var0, var1.x, var1.y, 0.0F).setColor(var3.method7287());
         var5.addVertex(var0, var2.x, var2.y, 0.0F).setColor(var3.method7287());
         ImmediateRenderer.method8015(var5.buildOrThrow());
         method5285();
      } finally {
         RenderState.method1872();
         RenderState.method1902(1.0F);
      }
   }

   public static void method5258(Matrix4f var0, Vec2 var1, Vec2 var2, Vec2 var3, Vec2 var4, DaamkyColor var5, int var6) {
      MsdfRenderer.flushBatch();

      try {
         Matrix4f var7 = var0;
         RenderState.method1871();
         RenderState.method1873();
         RenderState.method1898("core/position_color");
         RenderState.method1902(1.0F);
         method5284();
         BufferBuilder var8 = Tesselator.getInstance().begin(PrimitiveTopology.DEBUG_LINE_STRIP, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);

         for (int var9 = 0; var9 <= var6; var9++) {
            float var10 = (float)var9 / var6;
            float var11 = (float)MathUtils.method2644(var10, var1.x, var2.x, var3.x, var4.x);
            float var12 = (float)MathUtils.method2644(var10, var1.y, var2.y, var3.y, var4.y);
            var8.addVertex(var7, var11, var12, 0.0F).setColor(var5.method7287());
         }

         ImmediateRenderer.method8015(var8.buildOrThrow());
         method5285();
      } finally {
         RenderState.method1872();
         RenderState.method1902(1.0F);
      }
   }

   private static float method5259(float var0, float var1, float var2, float var3, float var4) {
      float var5 = 1.0F - var0;
      float var6 = var0 * var0;
      float var7 = var5 * var5;
      return var7 * var5 * var1 + 3.0F * var7 * var0 * var2 + 3.0F * var5 * var6 * var3 + var6 * var0 * var4;
   }

   public static void method5260(Matrix4f var0, float var1, float var2, float var3, float var4, DaamkyColor var5) {
      MsdfRenderer.flushBatch();
      RenderState.method1898("core/position_color");
      method5284();
      BufferBuilder var7 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      var7.addVertex(var0, var1, var2 + var4, 0.0F).setColor(var5.method7287());
      var7.addVertex(var0, var1 + var3, var2 + var4, 0.0F).setColor(var5.method7287());
      var7.addVertex(var0, var1 + var3, var2, 0.0F).setColor(var5.method7287());
      var7.addVertex(var0, var1, var2, 0.0F).setColor(var5.method7287());
      ImmediateRenderer.method8015(var7.buildOrThrow());
      method5285();
   }

   public static void method5261(Matrix4f var0, float var1, float var2, DaamkyColor var3, DaamkyColor var4, float var5) {
      MsdfRenderer.flushBatch();
      kawaseShaderKey13.method5165();
      kawaseShaderKey13.method5166("Resolution").method7413(var1, var2);
      kawaseShaderKey13.method5166("Time").method7412((float)(System.currentTimeMillis() % 3600000L) / 1000.0F);
      kawaseShaderKey13.method5166("Accent").method7414(var3.getIntValue() / 255.0F, var3.getIntValue2() / 255.0F, var3.getIntValue3() / 255.0F);
      kawaseShaderKey13.method5166("Secondary").method7414(var4.getIntValue() / 255.0F, var4.getIntValue2() / 255.0F, var4.getIntValue3() / 255.0F);
      kawaseShaderKey13.method5166("Intensity").method7412(var5);
      method5284();
      BufferBuilder var6 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      int var7 = DaamkyColor.INSTANCE.method7287();
      var6.addVertex(var0, 0.0F, 0.0F, 0.0F).setColor(var7);
      var6.addVertex(var0, 0.0F, var2, 0.0F).setColor(var7);
      var6.addVertex(var0, var1, var2, 0.0F).setColor(var7);
      var6.addVertex(var0, var1, 0.0F, 0.0F).setColor(var7);
      ImmediateRenderer.method8015(var6.buildOrThrow());
      method5285();
   }

   public static void method5262(Matrix4f var0, float var1, float var2, DaamkyColor[] var3, float var4, float var5, float var6) {
      MsdfRenderer.flushBatch();
      kawaseShaderKey14.method5165();
      kawaseShaderKey14.method5166("Resolution").method7413(var1, var2);
      kawaseShaderKey14.method5166("Time").method7412(var4);
      String[] var7 = new String[]{"ColorA", "ColorB", "ColorC", "ColorD"};

      for (int var8 = 0; var8 < var7.length; var8++) {
         DaamkyColor var9 = var3[Math.min(var8, var3.length - 1)];
         kawaseShaderKey14.method5166(var7[var8]).method7414(var9.getIntValue() / 255.0F, var9.getIntValue2() / 255.0F, var9.getIntValue3() / 255.0F);
      }

      kawaseShaderKey14.method5166("Energy").method7412(var5);
      method5284();
      BufferBuilder var10 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      int var11 = DaamkyColor.INSTANCE.method7292(var6).method7287();
      var10.addVertex(var0, 0.0F, 0.0F, 0.0F).setColor(var11);
      var10.addVertex(var0, 0.0F, var2, 0.0F).setColor(var11);
      var10.addVertex(var0, var1, var2, 0.0F).setColor(var11);
      var10.addVertex(var0, var1, 0.0F, 0.0F).setColor(var11);
      ImmediateRenderer.method8015(var10.buildOrThrow());
      method5285();
   }

   public static void method5263(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      ProxyDotRadiusData var5,
      DaamkyColor var6,
      float var7,
      float var8,
      DaamkyColor var9,
      float var10,
      boolean var11,
      float var12,
      float var13,
      float var14
   ) {
      MsdfRenderer.flushBatch();
      method5284();
      RenderState.method1877();
      RenderState.method1889(0, gpuTextureView != null ? gpuTextureView : Daamky.getInstance().getKawaseBlur().getFbo().getColorTextureView());
      kawaseShaderKey11.method5165();
      kawaseShaderKey11.method5166("GlobalAlpha").method7412(var7);
      kawaseShaderKey11.method5166("Size").method7413(var3, var4);
      kawaseShaderKey11.method5166("Radius").method7415(var5.getFloatValue(), var5.getFloatValue4(), var5.getFloatValue2(), var5.getFloatValue3());
      kawaseShaderKey11.method5166("Smoothness").method7412(1.0F);
      kawaseShaderKey11.method5166("FresnelPower").method7412(var8);
      kawaseShaderKey11.method5166("FresnelColor").method7414(var9.getIntValue() / 255.0F, var9.getIntValue2() / 255.0F, var9.getIntValue3() / 255.0F);
      kawaseShaderKey11.method5166("FresnelAlpha").method7412(var9.getIntValue4() / 255.0F);
      kawaseShaderKey11.method5166("BaseAlpha").method7412(var10);
      kawaseShaderKey11.method5166("FresnelInvert").set(var11 ? 1 : 0);
      kawaseShaderKey11.method5166("FresnelMix").method7412(var12);
      kawaseShaderKey11.method5166("DistortStrength").method7412(var13);
      kawaseShaderKey11.method5166("Time").method7412((float)(System.currentTimeMillis() % 1000000L) / 1000.0F);
      DaamkyColor var15 = InterfaceModule.INSTANCE.method6824();
      kawaseShaderKey11.method5166("GlareColor").method7414(var15.getIntValue() / 255.0F, var15.getIntValue2() / 255.0F, var15.getIntValue3() / 255.0F);
      kawaseShaderKey11.method5166("GlareAlpha").method7412(var15.getIntValue4() / 255.0F);
      kawaseShaderKey11.method5166("GlareSpeed").method7412(InterfaceModule.INSTANCE.method6825());
      kawaseShaderKey11.method5166("GlareMode").method7412(InterfaceModule.INSTANCE.method6826());
      kawaseShaderKey11.method5166("GlareTexture").method7412(InterfaceModule.INSTANCE.method6827());
      kawaseShaderKey11.method5166("CornerSmoothness").method7412(var14);
      method5283(floatValues, kawaseShaderKey11, var1, var2, var14 / 2.0F);
      int var16 = window.getGuiScaledWidth();
      int var17 = window.getGuiScaledHeight();
      float var18 = var1 / var16;
      float var19 = (var17 - var2 - var4) / var17;
      float var20 = var3 / var16;
      float var21 = var4 / var17;
      BufferBuilder var22 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_TEX_COLOR);
      var22.addVertex(var0, var1, var2, 0.0F).setUv(var18, var19 + var21).setColor(var6.method7287());
      var22.addVertex(var0, var1, var2 + var4, 0.0F).setUv(var18, var19).setColor(var6.method7287());
      var22.addVertex(var0, var1 + var3, var2 + var4, 0.0F).setUv(var18 + var20, var19).setColor(var6.method7287());
      var22.addVertex(var0, var1 + var3, var2, 0.0F).setUv(var18 + var20, var19 + var21).setColor(var6.method7287());
      ImmediateRenderer.method8015(var22.buildOrThrow());
      RenderState.method1892(0, 0);
      RenderState.method1876();
      method5285();
   }

   public static void method5264(
      Matrix4f var0, float var1, float var2, float var3, float var4, float var5, float var6, ProxyDotRadiusData var7, DaamkyColor var8
   ) {
      var7 = new ProxyDotRadiusData(
         var7.getFloatValue() * var5 / 2.0F, var7.getFloatValue2() * var5 / 2.0F, var7.getFloatValue3() * var5 / 2.0F, var7.getFloatValue4() * var5 / 2.0F
      );
      float var9 = 1.5F;
      method5263(
         var0,
         var1 - var9,
         var2 - var9,
         var3 + var9 * 2.0F,
         var4 + var9 * 2.0F,
         var7,
         var8,
         var8.getIntValue4() / 255.0F,
         var4 == 240.0F ? 100.0F : 50.0F,
         var8.method7293(255),
         1.0F,
         true,
         0.0F,
         var6,
         var5
      );
   }

   public static void method5265(
      Matrix4f var0, float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7, boolean var8
   ) {
      var6 = new ProxyDotRadiusData(
         var6.getFloatValue() * var5 / 2.0F, var6.getFloatValue2() * var5 / 2.0F, var6.getFloatValue3() * var5 / 2.0F, var6.getFloatValue4() * var5 / 2.0F
      );
      method5263(
         var0,
         var1,
         var2,
         var3,
         var4,
         var6,
         var7,
         var7.getIntValue4() / 255.0F,
         var4 == 240.0F ? 100.0F : 50.0F,
         var7.method7293(255),
         1.0F,
         true,
         0.0F,
         0.08F,
         var5
      );
   }

   public static void method5266(Matrix4f var0, float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7) {
      MsdfRenderer.flushBatch();
      float var9 = 0.8F;
      kawaseShaderKey5.method5165();
      kawaseShaderKey5.method5166("Size").method7413(var3, var4);
      kawaseShaderKey5.method5166("Radius")
         .method7415(
            var6.getFloatValue() * var5 / 2.0F, var6.getFloatValue4() * var5 / 2.0F, var6.getFloatValue2() * var5 / 2.0F, var6.getFloatValue3() * var5 / 2.0F
         );
      kawaseShaderKey5.method5166("Smoothness").method7412(var9);
      kawaseShaderKey5.method5166("CornerSmoothness").method7412(var5);
      method5284();
      BufferBuilder var14 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      var14.addVertex(var0, var1, var2, 0.0F).setColor(var7.method7287());
      var14.addVertex(var0, var1, var2 + var4, 0.0F).setColor(var7.method7287());
      var14.addVertex(var0, var1 + var3, var2 + var4, 0.0F).setColor(var7.method7287());
      var14.addVertex(var0, var1 + var3, var2, 0.0F).setColor(var7.method7287());
      ImmediateRenderer.method8015(var14.buildOrThrow());
      method5285();
   }

   public static void method5267(Matrix4f var0, float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7) {
      MsdfRenderer.flushBatch();
      float var9 = 0.8F;
      kawaseShaderKey12.method5165();
      kawaseShaderKey12.method5166("Size").method7413(var3, var4);
      kawaseShaderKey12.method5166("Radius").method7415(var6.getFloatValue(), var6.getFloatValue4(), var6.getFloatValue2(), var6.getFloatValue3());
      kawaseShaderKey12.method5166("Smoothness").method7412(var9);
      kawaseShaderKey12.method5166("Progress").method7412(var5);
      kawaseShaderKey12.method5166("StripeWidth").method7412(0.0F);
      kawaseShaderKey12.method5166("Fade").method7412(0.5F);
      method5284();
      BufferBuilder var14 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      var14.addVertex(var0, var1, var2, 0.0F).setColor(var7.method7287());
      var14.addVertex(var0, var1, var2 + var4, 0.0F).setColor(var7.method7287());
      var14.addVertex(var0, var1 + var3, var2 + var4, 0.0F).setColor(var7.method7287());
      var14.addVertex(var0, var1 + var3, var2, 0.0F).setColor(var7.method7287());
      ImmediateRenderer.method8015(var14.buildOrThrow());
      method5285();
   }

   public static void method5268(Matrix4f var0, float var1, float var2, float var3, float var4, ProxyDotRadiusData var5, DaamkyColor var6) {
      MsdfRenderer.flushBatch();
      float var8 = 0.8F;
      kawaseShaderKey.method5165();
      kawaseShaderKey.method5166("Size").method7413(var3, var4);
      kawaseShaderKey.method5166("Radius").method7415(var5.getFloatValue(), var5.getFloatValue4(), var5.getFloatValue2(), var5.getFloatValue3());
      kawaseShaderKey.method5166("Smoothness").method7412(var8);
      method5283(floatValues, kawaseShaderKey, var1, var2, 1.0F);
      method5284();
      BufferBuilder var13 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      var13.addVertex(var0, var1, var2, 0.0F).setColor(var6.method7287());
      var13.addVertex(var0, var1, var2 + var4, 0.0F).setColor(var6.method7287());
      var13.addVertex(var0, var1 + var3, var2 + var4, 0.0F).setColor(var6.method7287());
      var13.addVertex(var0, var1 + var3, var2, 0.0F).setColor(var6.method7287());
      ImmediateRenderer.method8015(var13.buildOrThrow());
      method5285();
   }

   public static void method5269(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      ProxyDotRadiusData var5,
      DaamkyColor var6,
      DaamkyColor var7,
      DaamkyColor var8,
      DaamkyColor var9
   ) {
      MsdfRenderer.flushBatch();
      float var11 = 0.8F;
      kawaseShaderKey15.method5165();
      kawaseShaderKey15.method5166("Size").method7413(var3, var4);
      kawaseShaderKey15.method5166("Radius").method7415(var5.getFloatValue(), var5.getFloatValue4(), var5.getFloatValue2(), var5.getFloatValue3());
      kawaseShaderKey15.method5166("Smoothness").method7412(var11);
      kawaseShaderKey15.method5166("TopLeftColor")
         .method7415(var6.getIntValue() / 255.0F, var6.getIntValue2() / 255.0F, var6.getIntValue3() / 255.0F, var6.getIntValue4() / 255.0F);
      kawaseShaderKey15.method5166("BottomLeftColor")
         .method7415(var7.getIntValue() / 255.0F, var7.getIntValue2() / 255.0F, var7.getIntValue3() / 255.0F, var7.getIntValue4() / 255.0F);
      kawaseShaderKey15.method5166("BottomRightColor")
         .method7415(var8.getIntValue() / 255.0F, var8.getIntValue2() / 255.0F, var8.getIntValue3() / 255.0F, var8.getIntValue4() / 255.0F);
      kawaseShaderKey15.method5166("TopRightColor")
         .method7415(var9.getIntValue() / 255.0F, var9.getIntValue2() / 255.0F, var9.getIntValue3() / 255.0F, var9.getIntValue4() / 255.0F);
      method5284();
      BufferBuilder var16 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      var16.addVertex(var0, var1, var2, 0.0F).setColor(var6.method7287());
      var16.addVertex(var0, var1, var2 + var4, 0.0F).setColor(var7.method7287());
      var16.addVertex(var0, var1 + var3, var2 + var4, 0.0F).setColor(var8.method7287());
      var16.addVertex(var0, var1 + var3, var2, 0.0F).setColor(var9.method7287());
      ImmediateRenderer.method8015(var16.buildOrThrow());
      method5285();
   }

   public static void method5270(Matrix4f var0, float var1, float var2, float var3, float var4, ProxyDotRadiusData var5, GlowColor var6) {
      method5269(var0, var1, var2, var3, var4, var5, var6.getDaamkyColor(), var6.getDaamkyColor2(), var6.getDaamkyColor4(), var6.getDaamkyColor3());
   }

   public static void method5271(Matrix4f var0, float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, GlowColor var7) {
      method5273(var0, var1, var2, var3, var4, var5, var6, var7.getDaamkyColor(), var7.getDaamkyColor2(), var7.getDaamkyColor4(), var7.getDaamkyColor3());
   }

   public static void method5272(Matrix4f var0, float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7) {
      method5273(var0, var1, var2, var3, var4, var5, var6, var7, var7, var7, var7);
   }

   public static void method5273(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      ProxyDotRadiusData var6,
      DaamkyColor var7,
      DaamkyColor var8,
      DaamkyColor var9,
      DaamkyColor var10
   ) {
      MsdfRenderer.flushBatch();
      float var12 = 0.4F;
      float var13 = 0.4F;
      if (var5 >= 0.15) {
         var12 = 0.6F;
         var13 = var12;
      }

      kawaseShaderKey8.method5165();
      kawaseShaderKey8.method5166("Size").method7413(var3, var4);
      kawaseShaderKey8.method5166("Radius").method7415(var6.getFloatValue(), var6.getFloatValue4(), var6.getFloatValue2(), var6.getFloatValue3());
      kawaseShaderKey8.method5166("Smoothness").method7413(var12, var13);
      kawaseShaderKey8.method5166("Thickness").method7412(var5);
      method5284();
      BufferBuilder var18 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      var18.addVertex(var0, var1, var2, 0.0F).setColor(var7.method7287());
      var18.addVertex(var0, var1, var2 + var4, 0.0F).setColor(var8.method7287());
      var18.addVertex(var0, var1 + var3, var2 + var4, 0.0F).setColor(var9.method7287());
      var18.addVertex(var0, var1 + var3, var2, 0.0F).setColor(var10.method7287());
      ImmediateRenderer.method8015(var18.buildOrThrow());
      method5285();
   }

   public static void method5274(Matrix4f var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, GlowColor var8) {
      method5276(var0, var1, var2, var3, var4, var5, var6, var7, var8.getDaamkyColor(), var8.getDaamkyColor2(), var8.getDaamkyColor4(), var8.getDaamkyColor3());
   }

   public static void method5275(Matrix4f var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, DaamkyColor var8) {
      method5276(var0, var1, var2, var3, var4, var5, var6, var7, var8, var8, var8, var8);
   }

   public static void method5276(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      DaamkyColor var8,
      DaamkyColor var9,
      DaamkyColor var10,
      DaamkyColor var11
   ) {
      MsdfRenderer.flushBatch();
      float var13 = 0.4F;
      float var14 = 0.4F;
      float var15 = Math.max(0.0F, Math.min(360.0F, var6));
      float var16 = Math.max(0.0F, Math.min(1.0F, var7));
      kawaseShaderKey10.method5165();
      kawaseShaderKey10.method5166("Size").method7413(var3, var4);
      kawaseShaderKey10.method5166("Smoothness").method7413(var13, var14);
      kawaseShaderKey10.method5166("Thickness").method7412(var5);
      kawaseShaderKey10.method5166("ArcDegrees").method7412(var15);
      kawaseShaderKey10.method5166("CapRoundness").method7412(var16);
      method5284();
      BufferBuilder var21 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      var21.addVertex(var0, var1, var2, 0.0F).setColor(var8.method7287());
      var21.addVertex(var0, var1, var2 + var4, 0.0F).setColor(var9.method7287());
      var21.addVertex(var0, var1 + var3, var2 + var4, 0.0F).setColor(var10.method7287());
      var21.addVertex(var0, var1 + var3, var2, 0.0F).setColor(var11.method7287());
      ImmediateRenderer.method8015(var21.buildOrThrow());
      method5285();
   }

   public static void method5277(
      Matrix4f var0, float var1, float var2, float var3, float var4, float var5, float var6, DaamkyColor var7, ProxyDotRadiusData var8
   ) {
      var1 -= 0.3F;
      var2 -= 0.3F;
      var3 += 0.6F;
      var4 += 0.6F;
      method5279(var0, var1, var2, var6, var6, var5, var8, var7, 0.0F);
      method5279(var0, var1 + var3 - var6, var2, var6, var6, var5, var8, var7, 1.0F);
      method5279(var0, var1, var2 + var4 - var6, var6, var6, var5, var8, var7, 2.0F);
      method5279(var0, var1 + var3 - var6, var2 + var4 - var6, var6, var6, var5, var8, var7, 3.0F);
   }

   public static void method5278(
      Matrix4f var0, float var1, float var2, float var3, float var4, float var5, float var6, DaamkyColor var7, ProxyDotRadiusData var8
   ) {
      if (InterfaceModule.INSTANCE.method6822()) {
         var1 -= 0.3F;
         var2 -= 0.3F;
         var3 += 0.6F;
         var4 += 0.6F;
         method5279(var0, var1, var2, var6, var6, var5, var8, var7, 0.0F);
         method5279(var0, var1 + var3 - var6, var2, var6, var6, var5, var8, var7, 1.0F);
         method5279(var0, var1, var2 + var4 - var6, var6, var6, var5, var8, var7, 2.0F);
         method5279(var0, var1 + var3 - var6, var2 + var4 - var6, var6, var6, var5, var8, var7, 3.0F);
      }
   }

   public static void method5279(
      Matrix4f var0, float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7, float var8
   ) {
      MsdfRenderer.flushBatch();
      float var10 = 0.8F;
      float var11 = 1.0F;
      kawaseShaderKey9.method5165();
      kawaseShaderKey9.method5166("Size").method7413(var3, var4);
      kawaseShaderKey9.method5166("Radius").method7415(var6.getFloatValue(), var6.getFloatValue4(), var6.getFloatValue2(), var6.getFloatValue3());
      kawaseShaderKey9.method5166("Smoothness").method7413(var10, var11);
      kawaseShaderKey9.method5166("Thickness").method7412(var5);
      kawaseShaderKey9.method5166("CornerIndex").method7412(var8);
      method5284();
      BufferBuilder var16 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      var16.addVertex(var0, var1, var2, 0.0F).setColor(var7.method7287());
      var16.addVertex(var0, var1, var2 + var4, 0.0F).setColor(var7.method7287());
      var16.addVertex(var0, var1 + var3, var2 + var4, 0.0F).setColor(var7.method7287());
      var16.addVertex(var0, var1 + var3, var2, 0.0F).setColor(var7.method7287());
      ImmediateRenderer.method8015(var16.buildOrThrow());
      method5285();
   }

   public static void method5280(Matrix4f var0, Identifier var1, float var2, float var3, float var4, float var5, DaamkyColor var6) {
      MsdfRenderer.flushBatch();
      RenderState.method1898("core/position_tex_color");
      RenderState.method1888(0, TextureFilterUtils.method7269(var1), TextureFilterUtils.method7268(var1));
      method5284();
      BufferBuilder var8 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_TEX_COLOR);
      var8.addVertex(var0, var2, var3, 0.0F).setUv(0.0F, 0.0F).setColor(var6.method7287());
      var8.addVertex(var0, var2, var3 + var5, 0.0F).setUv(0.0F, 1.0F).setColor(var6.method7287());
      var8.addVertex(var0, var2 + var4, var3 + var5, 0.0F).setUv(1.0F, 1.0F).setColor(var6.method7287());
      var8.addVertex(var0, var2 + var4, var3, 0.0F).setUv(1.0F, 0.0F).setColor(var6.method7287());
      ImmediateRenderer.method8015(var8.buildOrThrow());
      method5285();
      RenderState.method1887(0, (GpuTextureView)null);
   }

   public static void method5281(Matrix4f var0, Identifier var1, float var2, float var3, float var4, float var5, GlowColor var6) {
      MsdfRenderer.flushBatch();
      RenderState.method1898("core/position_tex_color");
      RenderState.method1888(0, TextureFilterUtils.method7269(var1), TextureFilterUtils.method7268(var1));
      method5284();
      BufferBuilder var7 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_TEX_COLOR);
      var7.addVertex(var0, var2, var3, 0.0F).setUv(0.0F, 0.0F).setColor(var6.getDaamkyColor().method7287());
      var7.addVertex(var0, var2, var3 + var5, 0.0F).setUv(0.0F, 1.0F).setColor(var6.getDaamkyColor2().method7287());
      var7.addVertex(var0, var2 + var4, var3 + var5, 0.0F).setUv(1.0F, 1.0F).setColor(var6.getDaamkyColor4().method7287());
      var7.addVertex(var0, var2 + var4, var3, 0.0F).setUv(1.0F, 0.0F).setColor(var6.getDaamkyColor3().method7287());
      ImmediateRenderer.method8015(var7.buildOrThrow());
      method5285();
      RenderState.method1887(0, (GpuTextureView)null);
   }

   public static void method5282(
      Matrix4f var0, Identifier var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, DaamkyColor var10
   ) {
      MsdfRenderer.flushBatch();
      RenderState.method1871();
      RenderState.method1873();
      int var11 = var10.method7287();
      float var13 = var2 + var4;
      float var14 = var3 + var5;
      RenderState.method1898("core/position_tex_color");
      RenderState.method1888(0, TextureFilterUtils.method7269(var1), TextureFilterUtils.method7268(var1));
      BufferBuilder var15 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_TEX_COLOR);
      var15.addVertex(var0, var2, var3, 0.0F).setUv(var6, var8).setColor(var11);
      var15.addVertex(var0, var2, var14, 0.0F).setUv(var6, var9).setColor(var11);
      var15.addVertex(var0, var13, var14, 0.0F).setUv(var7, var9).setColor(var11);
      var15.addVertex(var0, var13, var3, 0.0F).setUv(var7, var8).setColor(var11);
      ImmediateRenderer.method8015(var15.buildOrThrow());
      method5285();
      RenderState.method1887(0, (GpuTextureView)null);
      RenderState.method1872();
   }

   public static void method5283(float[] var0, KawaseShaderKey var1, float var2, float var3, float var4) {
      if (var0 == null) {
         var1.method5166("Tab").method7415(0.0F, 0.0F, 0.0F, 0.0F);
         var1.method5166("TabRadius").method7412(0.0F);
         var1.method5166("MainHeight").method7412(0.0F);
         var1.method5166("Joint").method7412(0.0F);
      } else {
         var1.method5166("Tab").method7415(var0[0] - var2, var0[1] - var3, var0[2], var0[3]);
         var1.method5166("TabRadius").method7412(var0[4] * var4);
         var1.method5166("MainHeight").method7412(var0[5] - var3);
         var1.method5166("Joint").method7412(var0[6]);
      }
   }

   public static void method5284() {
      RenderState.method1871();
      RenderState.method1873();
   }

   public static void method5285() {
      RenderState.method1872();
   }

   public static void method5286(Matrix4f var0, float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7) {
      method5287(
         var0,
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         (InterfaceModule.INSTANCE.method6817() || InterfaceModule.INSTANCE.method6818()) && flag,
         InterfaceModule.INSTANCE.method6819()
      );
   }

   public static void method5287(
      Matrix4f var0, float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7, boolean var8, boolean var9
   ) {
      if (var9 && InterfaceModule.INSTANCE.method6821()) {
         method5290(var0, var1, var2, var3, var4, InterfaceModule.INSTANCE.method6823(), ProxyDotRadiusData.method8069(InterfaceModule.method6801()));
      }

      if (var8) {
         method5301(var0, var1, var2, var3, var4, var6, var7, InterfaceModule.INSTANCE.method6818());
      }

      if (var9 && !InterfaceModule.INSTANCE.method6821()) {
         method5290(var0, var1, var2, var3, var4, InterfaceModule.INSTANCE.method6823(), ProxyDotRadiusData.method8069(InterfaceModule.method6801()));
      }
   }

   public static void method5288(
      Matrix4f var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, ProxyDotRadiusData var9, DaamkyColor var10
   ) {
      float var11 = var3;
      float var12 = var4;
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F) && var10.getIntValue4() != 0) {
         MsdfRenderer.flushBatch();

         try {
            float var13 = (float)Math.ceil(Math.max(0.0F, var7) * 1.5F + Math.max(0.0F, var8)) + 1.0F;
            float var14 = var1 + var5;
            float var15 = var2 + var6;
            float var16 = var14 - var13;
            float var17 = var15 - var13;
            float var18 = var11 + var13 * 2.0F;
            float var19 = var12 + var13 * 2.0F;
            shadowShaderKey.method5165();
            shadowShaderKey.method5497(var18, var19, var11, var12, var13, Math.max(0.0F, var7), var8, var9);
            method5284();
            BufferBuilder var20 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
            var20.addVertex(var0, var16, var17, 0.0F).setColor(var10.method7287());
            var20.addVertex(var0, var16, var17 + var19, 0.0F).setColor(var10.method7287());
            var20.addVertex(var0, var16 + var18, var17 + var19, 0.0F).setColor(var10.method7287());
            var20.addVertex(var0, var16 + var18, var17, 0.0F).setColor(var10.method7287());
            ImmediateRenderer.method8015(var20.buildOrThrow());
         } finally {
            method5285();
         }
      }
   }

   public static void method5289(Matrix4f var0, float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7) {
      MsdfRenderer.flushBatch();
      Daamky.getInstance().getKawaseBlur().method7355(var0, var1, var2, var3, var4, var6, var7);
   }

   public static void method5290(Matrix4f var0, float var1, float var2, float var3, float var4, int var5, ProxyDotRadiusData var6) {
      ShapeRenderer.method7167(var0, var1, var2, var3, var4, var5, var6, Daamky.getInstance().getStyleManager().getGlowColor());
   }

   public static void method5291(Matrix4f var0, Identifier var1, float var2, float var3, float var4, ProxyDotRadiusData var5, DaamkyColor var6) {
      method5296(var0, var1, var2, var3, var4, var4, var5, var6, 0.125F, 0.125F, 0.25F, 0.25F);
   }

   public static void method5292(Matrix4f var0, Identifier var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6) {
      method5294(var0, var1, var2, var3, var4, var5, var6, DaamkyColor.INSTANCE);
   }

   public static void method5293(
      Matrix4f var0,
      Identifier var1,
      float var2,
      float var3,
      float var4,
      float var5,
      ProxyDotRadiusData var6,
      DaamkyColor var7,
      DaamkyColor var8,
      DaamkyColor var9,
      DaamkyColor var10
   ) {
      MsdfRenderer.flushBatch();
      float var12 = 0.8F;
      kawaseShaderKey6.method5165();
      RenderState.method1888(0, TextureFilterUtils.method7269(var1), TextureFilterUtils.method7268(var1));
      kawaseShaderKey6.method5166("Size").method7413(var4, var5);
      kawaseShaderKey6.method5166("Radius")
         .method7415(var6.getFloatValue() * 2.0F, var6.getFloatValue4() * 2.0F, var6.getFloatValue2() * 2.0F, var6.getFloatValue3() * 2.0F);
      kawaseShaderKey6.method5166("Smoothness").method7412(var12);
      method5284();
      BufferBuilder var17 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_TEX_COLOR);
      var17.addVertex(var0, var2, var3, 0.0F).setUv(0.0F, 0.0F).setColor(var7.method7287());
      var17.addVertex(var0, var2, var3 + var5, 0.0F).setUv(0.0F, 1.0F).setColor(var8.method7287());
      var17.addVertex(var0, var2 + var4, var3 + var5, 0.0F).setUv(1.0F, 1.0F).setColor(var9.method7287());
      var17.addVertex(var0, var2 + var4, var3, 0.0F).setUv(1.0F, 0.0F).setColor(var10.method7287());
      ImmediateRenderer.method8015(var17.buildOrThrow());
      method5285();
      RenderState.method1887(0, (GpuTextureView)null);
   }

   public static void method5294(Matrix4f var0, Identifier var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7) {
      method5293(var0, var1, var2, var3, var4, var5, var6, var7, var7, var7, var7);
   }

   public static void method5295(Matrix4f var0, Identifier var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, GlowColor var7) {
      method5293(var0, var1, var2, var3, var4, var5, var6, var7.getDaamkyColor(), var7.getDaamkyColor2(), var7.getDaamkyColor4(), var7.getDaamkyColor3());
   }

   public static void method5296(
      Matrix4f var0,
      Identifier var1,
      float var2,
      float var3,
      float var4,
      float var5,
      ProxyDotRadiusData var6,
      DaamkyColor var7,
      float var8,
      float var9,
      float var10,
      float var11
   ) {
      method5297(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, false);
   }

   private static void method5297(
      Matrix4f var0,
      Identifier var1,
      float var2,
      float var3,
      float var4,
      float var5,
      ProxyDotRadiusData var6,
      DaamkyColor var7,
      float var8,
      float var9,
      float var10,
      float var11,
      boolean var12
   ) {
      MsdfRenderer.flushBatch();
      float var14 = 0.8F;
      kawaseShaderKey6.method5165();
      RenderState.method1888(0, TextureFilterUtils.method7269(var1), TextureFilterUtils.method7268(var1));
      kawaseShaderKey6.method5166("Size").method7413(var4, var5);
      kawaseShaderKey6.method5166("Radius").method7415(var6.getFloatValue(), var6.getFloatValue4(), var6.getFloatValue2(), var6.getFloatValue3());
      kawaseShaderKey6.method5166("Smoothness").method7412(var14);
      method5284();
      if (var12) {
         RenderState.method1875(BlendFactor.SRC_ALPHA, BlendFactor.ONE, BlendFactor.ZERO, BlendFactor.ONE);
      }

      BufferBuilder var19 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_TEX_COLOR);
      var19.addVertex(var0, var2, var3, 0.0F).setUv(var8, var9).setColor(var7.method7287());
      var19.addVertex(var0, var2, var3 + var5, 0.0F).setUv(var8, var11).setColor(var7.method7287());
      var19.addVertex(var0, var2 + var4, var3 + var5, 0.0F).setUv(var10, var11).setColor(var7.method7287());
      var19.addVertex(var0, var2 + var4, var3, 0.0F).setUv(var10, var9).setColor(var7.method7287());
      ImmediateRenderer.method8015(var19.buildOrThrow());
      if (var12) {
         RenderState.method1873();
      }

      method5285();
      RenderState.method1887(0, (GpuTextureView)null);
   }

   public static void method5298(
      Matrix4f var0,
      GpuTextureView var1,
      float var2,
      float var3,
      float var4,
      float var5,
      ProxyDotRadiusData var6,
      DaamkyColor var7,
      float var8,
      float var9,
      float var10,
      float var11
   ) {
      MsdfRenderer.flushBatch();
      float var13 = 0.8F;
      kawaseShaderKey6.method5165();
      RenderState.method1887(0, var1);
      kawaseShaderKey6.method5166("Size").method7413(var4, var5);
      kawaseShaderKey6.method5166("Radius").method7415(var6.getFloatValue(), var6.getFloatValue4(), var6.getFloatValue2(), var6.getFloatValue3());
      kawaseShaderKey6.method5166("Smoothness").method7412(var13);
      method5284();
      BufferBuilder var18 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_TEX_COLOR);
      var18.addVertex(var0, var2, var3, 0.0F).setUv(var8, var9).setColor(var7.method7287());
      var18.addVertex(var0, var2, var3 + var5, 0.0F).setUv(var8, var11).setColor(var7.method7287());
      var18.addVertex(var0, var2 + var4, var3 + var5, 0.0F).setUv(var10, var11).setColor(var7.method7287());
      var18.addVertex(var0, var2 + var4, var3, 0.0F).setUv(var10, var9).setColor(var7.method7287());
      ImmediateRenderer.method8015(var18.buildOrThrow());
      method5285();
      RenderState.method1887(0, (GpuTextureView)null);
   }

   public static void method5299(Matrix4f var0, float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7) {
      MsdfRenderer.flushBatch();
      kawaseShaderKey.method5165();
      kawaseShaderKey.method5166("Size").method7413(var3, var4);
      kawaseShaderKey.method5166("Radius")
         .method7415(var6.getFloatValue() * 3.0F, var6.getFloatValue4() * 3.0F, var6.getFloatValue2() * 3.0F, var6.getFloatValue3() * 3.0F);
      kawaseShaderKey.method5166("Smoothness").method7412(var5);
      method5284();
      float var9 = -var5 / 2.0F + var5 * 2.0F;
      float var10 = var5 / 2.0F + var5;
      float var11 = var1 - var9 / 2.0F;
      float var12 = var2 - var10 / 2.0F;
      float var13 = var3 + var9;
      float var14 = var4 + var10;
      BufferBuilder var15 = Tesselator.getInstance().begin(PrimitiveTopology.QUADS, com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_COLOR);
      var15.addVertex(var0, var11, var12, 0.0F).setColor(var7.method7287());
      var15.addVertex(var0, var11, var12 + var14, 0.0F).setColor(var7.method7287());
      var15.addVertex(var0, var11 + var13, var12 + var14, 0.0F).setColor(var7.method7287());
      var15.addVertex(var0, var11 + var13, var12, 0.0F).setColor(var7.method7287());
      ImmediateRenderer.method8015(var15.buildOrThrow());
      method5285();
   }

   public static void method5300(Matrix4f var0, CategoryIcon var1, float var2, float var3, float var4, float var5, DaamkyColor var6) {
      method5282(var0, var1.getIdentifier(), var2, var3, var4, var5, 0.0F, 1.0F, 0.0F, 1.0F, var6);
   }

   public static void method5301(Matrix4f var0, float var1, float var2, float var3, float var4, ProxyDotRadiusData var5, DaamkyColor var6, boolean var7) {
      if (Daamky.getInstance().getNLMenuScreen().getBlurPower() != 0.0F) {
         MsdfRenderer.flushBatch();
         if (var7) {
            method5264(var0, var1, var2, var3, var4, 10.0F, 0.08F, var5, var6);
         } else {
            Daamky.getInstance().getKawaseBlur().method7353(var0, var1, var2, var3, var4, var5, var6);
         }
      }
   }

   @Generated
   private RenderShaders() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
