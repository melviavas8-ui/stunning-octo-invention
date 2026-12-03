package klodovka.daamky.utility.render.display.base;

import java.util.Objects;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import klodovka.daamky.MatrixUtils;
import klodovka.daamky.MinecraftAccess;
import klodovka.daamky.DaamkyColor;
import klodovka.daamky.base.font.Font;
import klodovka.daamky.base.font.MsdfRenderer;
import klodovka.daamky.utility.mixin.accessors.DrawContextAccessor;
import klodovka.daamky.utility.render.RectBatch;
import klodovka.daamky.utility.render.RenderShaders;
import klodovka.daamky.utility.render.RoundedRectBatch2;
import klodovka.daamky.utility.render.ScissorFlusher;

public class CustomDrawContext extends GuiGraphicsExtractor implements MinecraftAccess {
   private final RoundedRectBatch2 roundedRectBatch = new RoundedRectBatch2();
   private final RectBatch rectBatch = new RectBatch();

   public CustomDrawContext(GuiGraphicsExtractor var1) {
      super(mc, ((DrawContextAccessor)(Object)var1).daamky$state(), ((DrawContextAccessor)(Object)var1).daamky$mouseX(), ((DrawContextAccessor)(Object)var1).daamky$mouseY());
      this.pose = var1.pose;
      this.scissorStack = var1.scissorStack;
   }

   public static CustomDrawContext of(GuiGraphicsExtractor var0) {
      return new CustomDrawContext(var0);
   }

   public void draw() {
      ScissorFlusher.flush();
   }

   public void drawText(Font var1, String var2, float var3, float var4, DaamkyColor var5) {
      MsdfRenderer.renderText(var1.getFont(), var2, var1.getSize(), var5.method7287(), MatrixUtils.method664(this.pose()), var3, var4, 0.0F);
   }

   public void drawText(Font var1, String var2, float var3, float var4, DaamkyColor var5, boolean var6, float var7, float var8, float var9) {
      this.drawText(var1, var2, var3, var4, var5.method7287(), var6, var7, var8, var9);
   }

   public void drawText(Font var1, String var2, float var3, float var4, int var5, boolean var6, float var7, float var8, float var9) {
      MsdfRenderer.renderText(var1.getFont(), var2, var1.getSize(), var5, MatrixUtils.method664(this.pose()), var3, var4, 0.0F, var6, var7, var8, var9);
   }

   public void enableScissor(float var1, float var2, float var3, float var4) {
      this.enableScissor((int)Math.floor(var1), (int)Math.floor(var2), (int)Math.ceil(var3), (int)Math.ceil(var4));
   }

   @Override
   public void enableScissor(int x1, int y1, int x2, int y2) {
      super.enableScissor(x1, y1, x2, y2);
   }

   @Override
   public void disableScissor() {
      super.disableScissor();
   }

   public void drawText(Font var1, String var2, float var3, float var4, GlowColor var5) {
      MsdfRenderer.renderText(var1.getFont(), var2, var1.getSize(), var5, MatrixUtils.method664(this.pose()), var3, var4, 0.0F);
   }

   public void drawText(Font var1, Component var2, float var3, float var4, int var5) {
      MsdfRenderer.renderText(var1.getFont(), var2, var1.getSize(), MatrixUtils.method664(this.pose()), var3, var4, 0.0F, false, 0.0F, 1.0F, 0.0F, var5);
   }

   public void drawText(Font var1, Component var2, float var3, float var4) {
      MsdfRenderer.renderText(var1.getFont(), var2, var1.getSize(), MatrixUtils.method664(this.pose()), var3, var4, 0.0F);
   }

   public void drawSquircle(float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7) {
      RenderShaders.method5266(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6, var7);
   }

   public void drawRoundedRect(float var1, float var2, float var3, float var4, ProxyDotRadiusData var5, DaamkyColor var6) {
      RenderShaders.method5268(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6);
   }

   public void drawRoundedRect(float var1, float var2, float var3, float var4, ProxyDotRadiusData var5, GlowColor var6) {
      RenderShaders.method5270(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6);
   }

   public void drawRect(float var1, float var2, float var3, float var4, DaamkyColor var5) {
      RenderShaders.method5260(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5);
   }

   public void beginRectBatch() {
      this.rectBatch.begin();
   }

   public void drawRectBatched(float var1, float var2, float var3, float var4, DaamkyColor var5) {
      this.rectBatch.method1756(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5);
   }

   public void flushRects() {
      MsdfRenderer.flushBatch();
      this.rectBatch.flush();
   }

   public void beginRoundedRectBatch(ProxyDotRadiusData var1) {
      this.roundedRectBatch.method1534(var1);
   }

   public void drawRoundedRectBatched(float var1, float var2, float var3, float var4, ProxyDotRadiusData var5, DaamkyColor var6) {
      this.roundedRectBatch.method1534(var5);
      this.roundedRectBatch.method1536(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var6);
   }

   public void flushRoundedRects() {
      MsdfRenderer.flushBatch();
      this.roundedRectBatch.flush();
   }

   public boolean isRoundedRectBatchActive() {
      return this.roundedRectBatch.isFlag();
   }

   public int drawTextWithBackground(net.minecraft.client.gui.Font var1, Component var2, int var3, int var4, int var5, ProxyDotRadiusData var6, DaamkyColor var7, DaamkyColor var8) {
      int var9 = var3 - 3;
      int var10 = var4 - 2;
      int var11 = var5 + 6;
      Objects.requireNonNull(var1);
      this.drawRoundedRect((float)var9, (float)var10, (float)var11, 13.0F, var6, var8);
      this.text(var1, var2, var3, var4, var7.method7287(), true);
      return var1.width(var2);
   }

   public void drawSprite(CategoryIcon var1, float var2, float var3, float var4, float var5, DaamkyColor var6) {
      RenderShaders.method5300(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6);
   }

   public void drawRoundedCorner(float var1, float var2, float var3, float var4, float var5, float var6, DaamkyColor var7, ProxyDotRadiusData var8) {
      var3 = Math.round(var3);
      var4 = Math.round(var4);
      this.enableScissor((int)Math.ceil(var1 - 10.0F), (int)(var2 - 10.0F), (int)(var1 + var6), (int)(var2 + var6));
      this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
      this.disableScissor();
      this.enableScissor((int)(var1 + var3 - var6), (int)(var2 - 10.0F), (int)(var1 + var3 + 10.0F), (int)(var2 + var6));
      this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
      this.disableScissor();
      this.enableScissor((int)(var1 - 10.0F), (int)(var2 + var4 - var6), (int)(var1 + var6), (int)(var2 + var4 + 10.0F));
      this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
      this.disableScissor();
      this.enableScissor((int)(var1 + var3 - var6), (int)(var2 + var4 - var6), (int)(var1 + var3 + 10.0F), (int)(var2 + var4 + 10.0F));
      this.drawRoundedBorder(var1, var2, var3, var4, var5, var8, var7);
      this.disableScissor();
   }

   public void drawRoundedCornerOnly(float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7, float var8) {
      RenderShaders.method5279(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public void drawRoundedBorder(float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, GlowColor var7) {
      RenderShaders.method5271(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6, var7);
   }

   public void drawRoundedBorder(float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7) {
      RenderShaders.method5272(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6, var7);
   }

   public void drawTexture(Identifier var1, float var2, float var3, float var4, float var5, DaamkyColor var6) {
      RenderShaders.method5280(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6);
   }

   public void drawBlurHud(float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7) {
      RenderShaders.method5286(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6, var7);
   }

   public void drawBlurHudBooleanCheck(
      float var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7, boolean var8, boolean var9
   ) {
      RenderShaders.method5287(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public void drawArcBorder(float var1, float var2, float var3, float var4, float var5, float var6, float var7, DaamkyColor var8) {
      RenderShaders.method5275(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public void drawRoundedTexture(Identifier var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6) {
      RenderShaders.method5292(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6);
   }

   public void drawRoundedTexture(Identifier var1, float var2, float var3, float var4, float var5, ProxyDotRadiusData var6, DaamkyColor var7) {
      RenderShaders.method5294(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6, var7);
   }

   public void drawRoundedTexture(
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
      RenderShaders.method5296(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public void drawPlayerHeadWithRoundedShader(Identifier var1, float var2, float var3, float var4, ProxyDotRadiusData var5, DaamkyColor var6) {
      RenderShaders.method5291(MatrixUtils.method664(this.pose()), var1, var2, var3, var4, var5, var6);
   }

   public void renderItemBar(ItemStack var1, int var2, int var3) {
      ((DrawContextAccessor)(Object)this).callDrawItemBar(var1, var2, var3);
   }

   public void renderItemCooldown(ItemStack var1, int var2, int var3) {
      ((DrawContextAccessor)(Object)this).callDrawCooldownProgress(var1, var2, var3);
   }

   public void pushMatrix() {
      this.pose().pushMatrix();
   }

   public void popMatrix() {
      this.pose().popMatrix();
   }
}
