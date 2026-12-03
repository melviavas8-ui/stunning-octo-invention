package klodovka.daamky.utility.mixin.optimization;

import net.minecraft.client.gui.font.FontTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import klodovka.daamky.utility.misc.GlyphShaderNames;

@Mixin({FontTexture.class})
public abstract class MixinOptGlyphAtlasTexture {
   @Unique
   private int daamky$atlasSize;

   @ModifyConstant(
      method = {"<init>(Ljava/util/function/Supplier;Lnet/minecraft/client/gui/font/GlyphRenderTypes;Z)V"},
      constant = {@Constant(
         intValue = 256
      )}
   )
   private int daamky$atlasSize(int var1) {
      if (this.daamky$atlasSize == 0) {
         this.daamky$atlasSize = GlyphShaderNames.method1418();
      }

      return this.daamky$atlasSize;
   }

   @ModifyConstant(
      method = {"add(Lcom/mojang/blaze3d/font/GlyphInfo;Lcom/mojang/blaze3d/font/GlyphBitmap;)Lnet/minecraft/client/gui/font/glyphs/BakedSheetGlyph;"},
      constant = {@Constant(
         floatValue = 256.0F
      )}
   )
   private float daamky$atlasUvScale(float var1) {
      return this.daamky$atlasSize == 0 ? var1 : this.daamky$atlasSize;
   }
}
