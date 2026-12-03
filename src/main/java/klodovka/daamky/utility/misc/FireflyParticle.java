package klodovka.daamky.utility.misc;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import klodovka.daamky.DaamkyColor;

public class FireflyParticle implements Handler7 {
   private Vec3 vec3d;
   private Vec3 vec3d2;
   private Vec3 vec3d3;
   private Vec3 vec3d4;
   private int intValue;
   private int intValue2;
   private final int intValue3;
   private final float floatValue;
   private DaamkyColor daamkyColor;
   private final List<FireflyParticle.Entry> items = new ArrayList<>();
   private static final int CONST_intValue = 15;
   private int intValue4 = -1;
   private float floatValue2 = 1.0F;

   public FireflyParticle(Vec3 var1, Vec3 var2, int var3, float var4, DaamkyColor var5) {
      this.vec3d = var1;
      this.vec3d2 = var1;
      this.vec3d3 = Vec3.ZERO;
      this.vec3d4 = var2;
      this.intValue = var3;
      this.intValue2 = var3;
      this.intValue3 = var3;
      this.floatValue = var4;
      this.daamkyColor = var5;
   }

   @Override
   public String method1559() {
      return "particle.texture.firefly";
   }

   @Override
   public float method1560() {
      return 0.0F;
   }

   public void method4704(Vec3 var1) {
      Minecraft var2 = Minecraft.getInstance();
      this.intValue2 = this.intValue;
      double var3 = this.vec3d.distanceTo(var1);
      this.intValue -= var3 > 64.0 ? 8 : 1;
      if (this.intValue > 0) {
         Vec3 var5 = this.vec3d;
         this.vec3d2 = this.vec3d;
         float var6 = 1.0F - (float)this.intValue / this.intValue3;
         if (var6 < 0.35F) {
            float var7 = 1.0F - (float)Math.pow(1.0F - var6 / 0.35F, 3.0);
            this.vec3d3 = this.vec3d4.scale(var7);
         } else if (var6 > 0.6F) {
            float var9 = 1.0F - (float)Math.pow((var6 - 0.6F) / 0.4F, 3.0);
            this.vec3d3 = this.vec3d3.scale(0.92 + 0.08 * var9);
         } else {
            this.vec3d3 = this.vec3d3.scale(0.998);
         }

         if (var2.level != null) {
            this.intValue4 = -1;
            Vec3 var10 = this.vec3d;

            for (int var8 = 1; var8 <= 15; var8++) {
               var10 = var10.add(this.vec3d3);
               if (!var2.level.getBlockState(BlockPos.containing(var10)).isAir()) {
                  this.intValue4 = var8;
                  break;
               }
            }

            if (this.intValue4 > 0) {
               this.floatValue2 = this.intValue4 / 15.0F;
               this.floatValue2 = this.floatValue2 * this.floatValue2;
               if (this.intValue4 <= 1) {
                  this.intValue = 0;
                  return;
               }
            } else {
               this.floatValue2 = Math.min(this.floatValue2 + 0.1F, 1.0F);
            }
         }

         this.vec3d = this.vec3d.add(this.vec3d3);
         this.items.add(new FireflyParticle.Entry(var5, this.vec3d, this.daamkyColor));
         this.items.removeIf(var0 -> {
            var0.update();
            return var0.method4708();
         });
      }
   }

   @Override
   public boolean method1555() {
      return this.intValue <= 0;
   }

   @Override
   public float getAlpha() {
      return this.method1449(1.0F);
   }

   @Override
   public float method1449(float var1) {
      float var2 = this.intValue2 + (this.intValue - this.intValue2) * var1;
      float var3 = var2 / this.intValue3;
      return var3 * this.floatValue2;
   }

   public void method4705(Vec3 var1, Vec3 var2) {
      this.vec3d2 = this.vec3d;
      this.vec3d = var1;
      this.vec3d3 = var2;
      this.vec3d4 = var2;
      this.items.add(new FireflyParticle.Entry(this.vec3d2, this.vec3d, this.daamkyColor));
      this.items.removeIf(var0 -> {
         var0.update();
         return var0.method4708();
      });
   }

   public void method4706() {
      this.intValue = this.intValue3;
   }

   public void method4707() {
      this.intValue = this.intValue3 / 2;
   }

   @Generated
   @Override
   public Vec3 method1556() {
      return this.vec3d;
   }

   @Generated
   @Override
   public Vec3 method1557() {
      return this.vec3d2;
   }

   @Generated
   public Vec3 getVec3d3() {
      return this.vec3d3;
   }

   @Generated
   public Vec3 getVec3d4() {
      return this.vec3d4;
   }

   @Generated
   public int getIntValue() {
      return this.intValue;
   }

   @Generated
   public int getIntValue2() {
      return this.intValue2;
   }

   @Generated
   public int getIntValue3() {
      return this.intValue3;
   }

   @Generated
   @Override
   public float getSize() {
      return this.floatValue;
   }

   @Generated
   @Override
   public DaamkyColor method1558() {
      return this.daamkyColor;
   }

   @Generated
   public List<FireflyParticle.Entry> getItems() {
      return this.items;
   }

   @Generated
   public int getIntValue4() {
      return this.intValue4;
   }

   @Generated
   public float getFloatValue2() {
      return this.floatValue2;
   }

   @Generated
   public void setVec3d3(Vec3 var1) {
      this.vec3d3 = var1;
   }

   @Generated
   public void setDaamkyColor(DaamkyColor var1) {
      this.daamkyColor = var1;
   }

   public static class Entry {
      private final Vec3 vec3d;
      private final Vec3 vec3d2;
      private final DaamkyColor daamkyColor;
      private int intValue;
      private static final int CONST_intValue = 20;

      public Entry(Vec3 var1, Vec3 var2, DaamkyColor var3) {
         this.vec3d = var1;
         this.vec3d2 = var2;
         this.daamkyColor = var3;
         this.intValue = 20;
      }

      public void update() {
         this.intValue--;
      }

      public boolean method4708() {
         return this.intValue <= 0;
      }

      public float getAlpha() {
         return this.intValue / 20.0F;
      }

      @Generated
      public Vec3 getVec3d() {
         return this.vec3d;
      }

      @Generated
      public Vec3 getVec3d2() {
         return this.vec3d2;
      }

      @Generated
      public DaamkyColor getDaamkyColor() {
         return this.daamkyColor;
      }

      @Generated
      public int getIntValue() {
         return this.intValue;
      }
   }
}
