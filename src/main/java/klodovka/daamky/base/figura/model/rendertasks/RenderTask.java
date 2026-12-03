package klodovka.daamky.base.figura.model.rendertasks;

import klodovka.daamky.base.figura.model.rendering.FiguraBufferSource;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.Lightmap;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.texture.OverlayTexture;
import klodovka.daamky.base.figura.avatar.Avatar;
import klodovka.daamky.base.figura.lua.LuaNotNil;
import klodovka.daamky.base.figura.lua.LuaWhitelist;
import klodovka.daamky.base.figura.lua.docs.LuaMethodDoc;
import klodovka.daamky.base.figura.lua.docs.LuaMethodOverload;
import klodovka.daamky.base.figura.lua.docs.LuaTypeDoc;
import klodovka.daamky.base.figura.math.matrix.FiguraMat3;
import klodovka.daamky.base.figura.math.matrix.FiguraMat4;
import klodovka.daamky.base.figura.math.vector.FiguraVec2;
import klodovka.daamky.base.figura.math.vector.FiguraVec3;
import klodovka.daamky.base.figura.model.FiguraModelPart;
import klodovka.daamky.base.figura.model.PartCustomization;
import klodovka.daamky.base.figura.utils.LuaUtils;

@LuaWhitelist
@LuaTypeDoc(name = "RenderTask", value = "render_task")
public abstract class RenderTask {
   protected final String name;
   protected final Avatar owner;
   protected final FiguraModelPart parent;
   protected final PartCustomization customization;

   public RenderTask(String name, Avatar owner, FiguraModelPart parent) {
      this.name = name;
      this.owner = owner;
      this.parent = parent;
      this.customization = new PartCustomization();
      this.customization.visible = true;
   }

   public void render(PartCustomization.PartCustomizationStack stack, SubmitNodeCollector queue, FiguraBufferSource buffer, int light, int overlay) {
      this.customization.recalculate();
      stack.push(this.customization);
      PoseStack poseStack = stack.peek().copyIntoGlobalPoseStack();
      this.render(poseStack, queue, buffer, light, overlay);
      stack.pop();
   }

   public abstract void render(PoseStack var1, SubmitNodeCollector var2, FiguraBufferSource var3, int var4, int var5);

   public abstract int getComplexity();

   public boolean shouldRender() {
      return this.customization.visible;
   }

   @LuaWhitelist
   @LuaMethodDoc("render_task.remove")
   public RenderTask remove() {
      this.parent.removeTask(this);
      return this;
   }

   @LuaWhitelist
   @LuaMethodDoc("render_task.get_name")
   public String getName() {
      return this.name;
   }

   @LuaWhitelist
   @LuaMethodDoc("render_task.is_visible")
   public boolean isVisible() {
      return this.customization.visible;
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(argumentTypes = Boolean.class, argumentNames = "visible"),
      aliases = "visible",
      value = "render_task.set_visible"
   )
   public RenderTask setVisible(boolean visible) {
      this.customization.visible = visible;
      return this;
   }

   @LuaWhitelist
   public RenderTask visible(boolean visible) {
      return this.setVisible(visible);
   }

   @LuaWhitelist
   @LuaMethodDoc("render_task.get_light")
   public FiguraVec2 getLight() {
      Integer light = this.customization.light;
      return light == null ? null : FiguraVec2.of(net.minecraft.util.LightCoordsUtil.block(light), net.minecraft.util.LightCoordsUtil.sky(light));
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = FiguraVec2.class, argumentNames = "light"),
            @LuaMethodOverload(argumentTypes = {Integer.class, Integer.class}, argumentNames = {"blockLight", "skyLight"})
      },
      aliases = "light",
      value = "render_task.set_light"
   )
   public RenderTask setLight(Object blockLight, Double skyLight) {
      if (blockLight == null) {
         this.customization.light = null;
         return this;
      } else {
         FiguraVec2 lightVec = LuaUtils.parseVec2("setLight", blockLight, skyLight);
         this.customization.light = net.minecraft.util.LightCoordsUtil.pack((int)lightVec.x, (int)lightVec.y);
         return this;
      }
   }

   @LuaWhitelist
   public RenderTask light(Object blockLight, Double skyLight) {
      return this.setLight(blockLight, skyLight);
   }

   @LuaWhitelist
   @LuaMethodDoc("render_task.get_overlay")
   public FiguraVec2 getOverlay() {
      Integer overlay = this.customization.overlay;
      return overlay == null ? null : FiguraVec2.of(overlay & 65535, overlay >> 16);
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = FiguraVec2.class, argumentNames = "overlay"),
            @LuaMethodOverload(argumentTypes = {Integer.class, Integer.class}, argumentNames = {"whiteOverlay", "hurtOverlay"})
      },
      aliases = "overlay",
      value = "render_task.set_overlay"
   )
   public RenderTask setOverlay(Object whiteOverlay, Double hurtOverlay) {
      if (whiteOverlay == null) {
         this.customization.overlay = null;
         return this;
      } else {
         FiguraVec2 overlayVec = LuaUtils.parseVec2("setOverlay", whiteOverlay, hurtOverlay);
         this.customization.overlay = OverlayTexture.pack((int)overlayVec.x, (int)overlayVec.y);
         return this;
      }
   }

   @LuaWhitelist
   public RenderTask overlay(Object whiteOverlay, Double hurtOverlay) {
      return this.setOverlay(whiteOverlay, hurtOverlay);
   }

   @LuaWhitelist
   @LuaMethodDoc("render_task.get_pos")
   public FiguraVec3 getPos() {
      return this.customization.getPos();
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = FiguraVec3.class, argumentNames = "pos"),
            @LuaMethodOverload(argumentTypes = {Double.class, Double.class, Double.class}, argumentNames = {"x", "y", "z"})
      },
      aliases = "pos",
      value = "render_task.set_pos"
   )
   public RenderTask setPos(Object x, Double y, Double z) {
      FiguraVec3 vec = LuaUtils.parseVec3("setPos", x, y, z);
      this.customization.setPos(vec);
      return this;
   }

   @LuaWhitelist
   public RenderTask pos(Object x, Double y, Double z) {
      return this.setPos(x, y, z);
   }

   @LuaWhitelist
   @LuaMethodDoc("render_task.get_rot")
   public FiguraVec3 getRot() {
      return this.customization.getRot();
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = FiguraVec3.class, argumentNames = "rot"),
            @LuaMethodOverload(argumentTypes = {Double.class, Double.class, Double.class}, argumentNames = {"x", "y", "z"})
      },
      aliases = "rot",
      value = "render_task.set_rot"
   )
   public RenderTask setRot(Object x, Double y, Double z) {
      FiguraVec3 vec = LuaUtils.parseVec3("setRot", x, y, z);
      this.customization.setRot(vec);
      return this;
   }

   @LuaWhitelist
   public RenderTask rot(Object x, Double y, Double z) {
      return this.setRot(x, y, z);
   }

   @LuaWhitelist
   @LuaMethodDoc("render_task.get_scale")
   public FiguraVec3 getScale() {
      return this.customization.getScale();
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = FiguraVec3.class, argumentNames = "scale"),
            @LuaMethodOverload(argumentTypes = {Double.class, Double.class, Double.class}, argumentNames = {"x", "y", "z"})
      },
      aliases = "scale",
      value = "render_task.set_scale"
   )
   public RenderTask setScale(Object x, Double y, Double z) {
      FiguraVec3 vec = LuaUtils.parseOneArgVec("setScale", x, y, z, 1.0);
      this.customization.setScale(vec);
      return this;
   }

   @LuaWhitelist
   public RenderTask scale(Object x, Double y, Double z) {
      return this.setScale(x, y, z);
   }

   @LuaWhitelist
   @LuaMethodDoc("render_task.get_position_matrix")
   public FiguraMat4 getPositionMatrix() {
      this.customization.recalculate();
      return this.customization.getPositionMatrix();
   }

   @LuaWhitelist
   @LuaMethodDoc("render_task.get_position_matrix_raw")
   public FiguraMat4 getPositionMatrixRaw() {
      return this.customization.getPositionMatrix();
   }

   @LuaWhitelist
   @LuaMethodDoc("render_task.get_normal_matrix")
   public FiguraMat3 getNormalMatrix() {
      this.customization.recalculate();
      return this.customization.getNormalMatrix();
   }

   @LuaWhitelist
   @LuaMethodDoc("render_task.get_normal_matrix_raw")
   public FiguraMat3 getNormalMatrixRaw() {
      return this.customization.getNormalMatrix();
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(argumentTypes = FiguraMat4.class, argumentNames = "matrix"),
      aliases = "matrix",
      value = "render_task.set_matrix"
   )
   public RenderTask setMatrix(@LuaNotNil FiguraMat4 matrix) {
      this.customization.setMatrix(matrix);
      return this;
   }

   @LuaWhitelist
   public RenderTask matrix(@LuaNotNil FiguraMat4 mat) {
      return this.setMatrix(mat);
   }

   @Override
   public String toString() {
      return this.name + " (Render Task)";
   }
}
