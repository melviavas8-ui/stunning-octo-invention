package klodovka.daamky.utility.mixin.render;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.BlockPos;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import klodovka.daamky.client.modules.impl.render.WeatherModule;

@Mixin({BiomeColors.class})
public class MixinBiomeColors {
   private static final int FROZEN_GRASS = 14215388;
   private static final int FROZEN_FOLIAGE = 13821144;

   @ModifyReturnValue(
      method = {"getAverageGrassColor(Lnet/minecraft/client/renderer/block/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;)I"},
      at = {@At("RETURN")}
   )
   private static int daamky$frostGrass(int var0, BlockAndTintGetter var1, BlockPos var2) {
      float var3 = WeatherModule.INSTANCE.method3101();
      return var3 > 0.001F ? blend(var0, 14215388, var3) : var0;
   }

   @ModifyReturnValue(
      method = {"getAverageFoliageColor(Lnet/minecraft/client/renderer/block/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;)I"},
      at = {@At("RETURN")}
   )
   private static int daamky$frostFoliage(int var0, BlockAndTintGetter var1, BlockPos var2) {
      float var3 = WeatherModule.INSTANCE.method3101();
      return var3 > 0.001F ? blend(var0, 13821144, var3) : var0;
   }

   private static int blend(int var0, int var1, float var2) {
      int var3 = channel(var0 >> 16, var1 >> 16, var2);
      int var4 = channel(var0 >> 8, var1 >> 8, var2);
      int var5 = channel(var0, var1, var2);
      return var3 << 16 | var4 << 8 | var5;
   }

   private static int channel(int var0, int var1, float var2) {
      int var3 = var0 & 0xFF;
      int var4 = var1 & 0xFF;
      return Math.clamp((long)((int)(var3 + (var4 - var3) * var2 + 0.5F)), 0, 255);
   }
}
