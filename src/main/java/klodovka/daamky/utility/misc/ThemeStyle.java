package klodovka.daamky.utility.misc;

import lombok.Generated;
import klodovka.daamky.DaamkyColor;

public class ThemeStyle {
   private final String text;
   private final String text2;
   private final ThemeStyle.Data data;
   private DaamkyColor daamkyColor;
   private DaamkyColor daamkyColor2;
   private DaamkyColor daamkyColor3;
   private DaamkyColor daamkyColor4;
   private DaamkyColor daamkyColor5;
   private DaamkyColor daamkyColor6;
   private DaamkyColor daamkyColor7;
   private DaamkyColor daamkyColor8;
   private DaamkyColor daamkyColor9;
   private DaamkyColor daamkyColor10;
   private DaamkyColor daamkyColor11;
   private DaamkyColor daamkyColor12;
   private DaamkyColor daamkyColor13;
   private DaamkyColor daamkyColor14;
   private DaamkyColor daamkyColor15;
   private DaamkyColor daamkyColor16;
   private boolean flag;
   private boolean flag2;
   private boolean flag3;
   private boolean flag4 = false;
   public static final ThemeStyle INSTANCE = ThemeStyle.Entry.method2838()
      .method2839(new DaamkyColor(181, 162, 255))
      .method2840(new DaamkyColor(255, 203, 162))
      .method2841(DaamkyColor.INSTANCE3)
      .method2842(new DaamkyColor(181, 162, 255))
      .method2843(new DaamkyColor(255, 203, 162))
      .method2844(new DaamkyColor(88, 87, 93))
      .method2845(new DaamkyColor(128, 127, 133))
      .method2846(new DaamkyColor(32, 31, 37))
      .method2847(new DaamkyColor(68, 67, 73))
      .method2848(new DaamkyColor(48, 47, 53))
      .method2849(new DaamkyColor(38, 37, 43))
      .method2850(new DaamkyColor(28, 27, 33))
      .method2851(new DaamkyColor(35, 34, 40))
      .method2852(new DaamkyColor(25, 24, 30))
      .method2853(new DaamkyColor(255, 255, 255))
      .method2854(new DaamkyColor(23, 22, 28))
      .method2855(false)
      .method2856(false)
      .method2857(false)
      .method2858("Dark", "8");
   public static final ThemeStyle INSTANCE2 = ThemeStyle.Entry.method2838()
      .method2839(new DaamkyColor(123, 93, 234))
      .method2840(new DaamkyColor(255, 192, 121))
      .method2841(DaamkyColor.INSTANCE3)
      .method2842(new DaamkyColor(123, 93, 234))
      .method2843(new DaamkyColor(255, 192, 121))
      .method2844(new DaamkyColor(138, 137, 143))
      .method2845(new DaamkyColor(148, 147, 153))
      .method2846(new DaamkyColor(236, 236, 236))
      .method2847(new DaamkyColor(178, 177, 183))
      .method2848(new DaamkyColor(188, 187, 193))
      .method2849(new DaamkyColor(229, 229, 229))
      .method2850(new DaamkyColor(246, 246, 246))
      .method2851(new DaamkyColor(229, 229, 229))
      .method2852(new DaamkyColor(251, 251, 251))
      .method2853(new DaamkyColor(23, 22, 28))
      .method2854(new DaamkyColor(255, 255, 255))
      .method2855(false)
      .method2856(false)
      .method2857(false)
      .method2858("Light", "T");
   public static final ThemeStyle INSTANCE3 = ThemeStyle.Entry.method2838()
      .method2839(new DaamkyColor(181, 162, 255))
      .method2840(new DaamkyColor(255, 203, 162))
      .method2841(DaamkyColor.INSTANCE3)
      .method2842(new DaamkyColor(181, 162, 255))
      .method2843(new DaamkyColor(255, 203, 162))
      .method2844(new DaamkyColor(88, 87, 93))
      .method2845(new DaamkyColor(128, 127, 133))
      .method2846(new DaamkyColor(32, 31, 37))
      .method2847(new DaamkyColor(68, 67, 73))
      .method2848(new DaamkyColor(48, 47, 53))
      .method2849(new DaamkyColor(38, 37, 43))
      .method2850(new DaamkyColor(28, 27, 33))
      .method2851(new DaamkyColor(35, 34, 40))
      .method2852(new DaamkyColor(25, 24, 30))
      .method2853(new DaamkyColor(255, 255, 255))
      .method2854(new DaamkyColor(23, 22, 28))
      .method2855(false)
      .method2856(false)
      .method2857(false)
      .method2858("Custom", "F");

   public ThemeStyle(String var1, String var2, ThemeStyle.Entry var3) {
      this.text = var1;
      this.text2 = var2;
      this.daamkyColor = var3.daamkyColor;
      this.daamkyColor2 = var3.daamkyColor2;
      this.daamkyColor3 = var3.daamkyColor3 != null ? var3.daamkyColor3 : DaamkyColor.INSTANCE3;
      this.daamkyColor4 = var3.daamkyColor4 != null ? var3.daamkyColor4 : this.daamkyColor2;
      this.daamkyColor5 = var3.daamkyColor5 != null ? var3.daamkyColor5 : this.daamkyColor2;
      this.daamkyColor6 = var3.daamkyColor6;
      this.daamkyColor7 = var3.daamkyColor7;
      this.daamkyColor8 = var3.daamkyColor8;
      this.daamkyColor9 = var3.daamkyColor9;
      this.daamkyColor10 = var3.daamkyColor10;
      this.daamkyColor11 = var3.daamkyColor11;
      this.daamkyColor12 = var3.daamkyColor12;
      this.daamkyColor13 = var3.daamkyColor13;
      this.daamkyColor14 = var3.daamkyColor14;
      this.daamkyColor15 = var3.daamkyColor15;
      this.daamkyColor16 = var3.daamkyColor16;
      this.flag = var3.flag;
      this.flag2 = var3.flag2;
      this.flag3 = var3.flag3;
      this.data = new ThemeStyle.Data(
         var3.daamkyColor,
         var3.daamkyColor2,
         var3.daamkyColor3,
         var3.daamkyColor6,
         var3.daamkyColor7,
         var3.daamkyColor8,
         var3.daamkyColor9,
         var3.daamkyColor10,
         var3.daamkyColor11,
         var3.daamkyColor12,
         var3.daamkyColor13,
         var3.daamkyColor14,
         var3.daamkyColor15,
         var3.daamkyColor16,
         var3.flag,
         var3.flag2,
         var3.flag3
      );
   }

   public void reset() {
      this.daamkyColor = this.data.daamkyColor;
      this.daamkyColor2 = this.data.daamkyColor2;
      this.daamkyColor3 = this.data.daamkyColor3;
      this.daamkyColor6 = this.data.daamkyColor4;
      this.daamkyColor7 = this.data.daamkyColor5;
      this.daamkyColor8 = this.data.daamkyColor6;
      this.daamkyColor9 = this.data.daamkyColor7;
      this.daamkyColor10 = this.data.daamkyColor8;
      this.daamkyColor11 = this.data.daamkyColor9;
      this.daamkyColor12 = this.data.daamkyColor10;
      this.daamkyColor13 = this.data.daamkyColor11;
      this.daamkyColor14 = this.data.daamkyColor12;
      this.daamkyColor15 = this.data.daamkyColor13;
      this.daamkyColor16 = this.data.daamkyColor14;
      this.flag = this.data.flag;
      this.flag2 = this.data.flag2;
      this.flag3 = this.data.flag3;
      this.flag4 = true;
   }

   public ThemeStyle method2837(ThemeStyle var1, float var2) {
      return ThemeStyle.Entry.method2838()
         .method2839(this.daamkyColor.method7295(var1.getDaamkyColor(), var2))
         .method2840(this.daamkyColor2.method7295(var1.getDaamkyColor2(), var2))
         .method2841(this.daamkyColor3.method7295(var1.getDaamkyColor3(), var2))
         .method2844(this.daamkyColor6.method7295(var1.getDaamkyColor6(), var2))
         .method2845(this.daamkyColor7.method7295(var1.getDaamkyColor7(), var2))
         .method2846(this.daamkyColor8.method7295(var1.getDaamkyColor8(), var2))
         .method2847(this.daamkyColor9.method7295(var1.getDaamkyColor9(), var2))
         .method2848(this.daamkyColor10.method7295(var1.getDaamkyColor10(), var2))
         .method2849(this.daamkyColor11.method7295(var1.getDaamkyColor11(), var2))
         .method2850(this.daamkyColor12.method7295(var1.getDaamkyColor12(), var2))
         .method2851(this.daamkyColor13.method7295(var1.getDaamkyColor13(), var2))
         .method2852(this.daamkyColor14.method7295(var1.getDaamkyColor14(), var2))
         .method2853(this.daamkyColor15.method7295(var1.getDaamkyColor15(), var2))
         .method2854(this.daamkyColor16.method7295(var1.getDaamkyColor16(), var2))
         .method2855(this.flag)
         .method2856(this.flag2)
         .method2857(this.flag3)
         .method2858(var1.text, var1.text2);
   }

   @Generated
   public String getName() {
      return this.text;
   }

   @Generated
   public String getIcon() {
      return this.text2;
   }

   @Generated
   public ThemeStyle.Data getData() {
      return this.data;
   }

   @Generated
   public DaamkyColor getDaamkyColor() {
      return this.daamkyColor;
   }

   @Generated
   public DaamkyColor getDaamkyColor2() {
      return this.daamkyColor2;
   }

   @Generated
   public DaamkyColor getDaamkyColor3() {
      return this.daamkyColor3;
   }

   @Generated
   public DaamkyColor getDaamkyColor4() {
      return this.daamkyColor4;
   }

   @Generated
   public DaamkyColor getDaamkyColor5() {
      return this.daamkyColor5;
   }

   @Generated
   public DaamkyColor getDaamkyColor6() {
      return this.daamkyColor6;
   }

   @Generated
   public DaamkyColor getDaamkyColor7() {
      return this.daamkyColor7;
   }

   @Generated
   public DaamkyColor getDaamkyColor8() {
      return this.daamkyColor8;
   }

   @Generated
   public DaamkyColor getDaamkyColor9() {
      return this.daamkyColor9;
   }

   @Generated
   public DaamkyColor getDaamkyColor10() {
      return this.daamkyColor10;
   }

   @Generated
   public DaamkyColor getDaamkyColor11() {
      return this.daamkyColor11;
   }

   @Generated
   public DaamkyColor getDaamkyColor12() {
      return this.daamkyColor12;
   }

   @Generated
   public DaamkyColor getDaamkyColor13() {
      return this.daamkyColor13;
   }

   @Generated
   public DaamkyColor getDaamkyColor14() {
      return this.daamkyColor14;
   }

   @Generated
   public DaamkyColor getDaamkyColor15() {
      return this.daamkyColor15;
   }

   @Generated
   public DaamkyColor getDaamkyColor16() {
      return this.daamkyColor16;
   }

   @Generated
   public boolean isFlag() {
      return this.flag;
   }

   @Generated
   public boolean isFlag2() {
      return this.flag2;
   }

   @Generated
   public boolean isFlag3() {
      return this.flag3;
   }

   @Generated
   public boolean isFlag4() {
      return this.flag4;
   }

   @Generated
   public void setDaamkyColor(DaamkyColor var1) {
      this.daamkyColor = var1;
   }

   @Generated
   public void setDaamkyColor2(DaamkyColor var1) {
      this.daamkyColor2 = var1;
   }

   @Generated
   public void setDaamkyColor3(DaamkyColor var1) {
      this.daamkyColor3 = var1;
   }

   @Generated
   public void setDaamkyColor4(DaamkyColor var1) {
      this.daamkyColor4 = var1;
   }

   @Generated
   public void setDaamkyColor5(DaamkyColor var1) {
      this.daamkyColor5 = var1;
   }

   @Generated
   public void setDaamkyColor6(DaamkyColor var1) {
      this.daamkyColor6 = var1;
   }

   @Generated
   public void setDaamkyColor7(DaamkyColor var1) {
      this.daamkyColor7 = var1;
   }

   @Generated
   public void setDaamkyColor8(DaamkyColor var1) {
      this.daamkyColor8 = var1;
   }

   @Generated
   public void setDaamkyColor9(DaamkyColor var1) {
      this.daamkyColor9 = var1;
   }

   @Generated
   public void setDaamkyColor10(DaamkyColor var1) {
      this.daamkyColor10 = var1;
   }

   @Generated
   public void setDaamkyColor11(DaamkyColor var1) {
      this.daamkyColor11 = var1;
   }

   @Generated
   public void setDaamkyColor12(DaamkyColor var1) {
      this.daamkyColor12 = var1;
   }

   @Generated
   public void setDaamkyColor13(DaamkyColor var1) {
      this.daamkyColor13 = var1;
   }

   @Generated
   public void setDaamkyColor14(DaamkyColor var1) {
      this.daamkyColor14 = var1;
   }

   @Generated
   public void setDaamkyColor15(DaamkyColor var1) {
      this.daamkyColor15 = var1;
   }

   @Generated
   public void setDaamkyColor16(DaamkyColor var1) {
      this.daamkyColor16 = var1;
   }

   @Generated
   public void setFlag(boolean var1) {
      this.flag = var1;
   }

   @Generated
   public void setFlag2(boolean var1) {
      this.flag2 = var1;
   }

   @Generated
   public void setFlag3(boolean var1) {
      this.flag3 = var1;
   }

   @Generated
   public void setFlag4(boolean var1) {
      this.flag4 = var1;
   }

   private static final class Data {
      private final DaamkyColor daamkyColor;
      private final DaamkyColor daamkyColor2;
      private final DaamkyColor daamkyColor3;
      private final DaamkyColor daamkyColor4;
      private final DaamkyColor daamkyColor5;
      private final DaamkyColor daamkyColor6;
      private final DaamkyColor daamkyColor7;
      private final DaamkyColor daamkyColor8;
      private final DaamkyColor daamkyColor9;
      private final DaamkyColor daamkyColor10;
      private final DaamkyColor daamkyColor11;
      private final DaamkyColor daamkyColor12;
      private final DaamkyColor daamkyColor13;
      private final DaamkyColor daamkyColor14;
      private final boolean flag;
      private final boolean flag2;
      private final boolean flag3;

      public DaamkyColor daamkyColor() {
         return this.daamkyColor;
      }

      public DaamkyColor daamkyColor2() {
         return this.daamkyColor2;
      }

      public DaamkyColor daamkyColor3() {
         return this.daamkyColor3;
      }

      public DaamkyColor daamkyColor4() {
         return this.daamkyColor4;
      }

      public DaamkyColor daamkyColor5() {
         return this.daamkyColor5;
      }

      public DaamkyColor daamkyColor6() {
         return this.daamkyColor6;
      }

      public DaamkyColor daamkyColor7() {
         return this.daamkyColor7;
      }

      public DaamkyColor daamkyColor8() {
         return this.daamkyColor8;
      }

      public DaamkyColor daamkyColor9() {
         return this.daamkyColor9;
      }

      public DaamkyColor daamkyColor10() {
         return this.daamkyColor10;
      }

      public DaamkyColor daamkyColor11() {
         return this.daamkyColor11;
      }

      public DaamkyColor daamkyColor12() {
         return this.daamkyColor12;
      }

      public DaamkyColor daamkyColor13() {
         return this.daamkyColor13;
      }

      public DaamkyColor daamkyColor14() {
         return this.daamkyColor14;
      }

      public boolean flag() {
         return this.flag;
      }

      public boolean flag2() {
         return this.flag2;
      }

      public boolean flag3() {
         return this.flag3;
      }

      @Override
      public boolean equals(Object o) {
         if (this == o) return true;
         if (!(o instanceof Data other)) return false;
         return java.util.Objects.equals(this.daamkyColor, other.daamkyColor) && java.util.Objects.equals(this.daamkyColor2, other.daamkyColor2) && java.util.Objects.equals(this.daamkyColor3, other.daamkyColor3) && java.util.Objects.equals(this.daamkyColor4, other.daamkyColor4) && java.util.Objects.equals(this.daamkyColor5, other.daamkyColor5) && java.util.Objects.equals(this.daamkyColor6, other.daamkyColor6) && java.util.Objects.equals(this.daamkyColor7, other.daamkyColor7) && java.util.Objects.equals(this.daamkyColor8, other.daamkyColor8) && java.util.Objects.equals(this.daamkyColor9, other.daamkyColor9) && java.util.Objects.equals(this.daamkyColor10, other.daamkyColor10) && java.util.Objects.equals(this.daamkyColor11, other.daamkyColor11) && java.util.Objects.equals(this.daamkyColor12, other.daamkyColor12) && java.util.Objects.equals(this.daamkyColor13, other.daamkyColor13) && java.util.Objects.equals(this.daamkyColor14, other.daamkyColor14) && java.util.Objects.equals(this.flag, other.flag) && java.util.Objects.equals(this.flag2, other.flag2) && java.util.Objects.equals(this.flag3, other.flag3);
      }

      @Override
      public int hashCode() {
         return java.util.Objects.hash(daamkyColor, daamkyColor2, daamkyColor3, daamkyColor4, daamkyColor5, daamkyColor6, daamkyColor7, daamkyColor8, daamkyColor9, daamkyColor10, daamkyColor11, daamkyColor12, daamkyColor13, daamkyColor14, flag, flag2, flag3);
      }

      @Override
      public String toString() {
         return "Data[" + "daamkyColor=" + this.daamkyColor + ", " + "daamkyColor2=" + this.daamkyColor2 + ", " + "daamkyColor3=" + this.daamkyColor3 + ", " + "daamkyColor4=" + this.daamkyColor4 + ", " + "daamkyColor5=" + this.daamkyColor5 + ", " + "daamkyColor6=" + this.daamkyColor6 + ", " + "daamkyColor7=" + this.daamkyColor7 + ", " + "daamkyColor8=" + this.daamkyColor8 + ", " + "daamkyColor9=" + this.daamkyColor9 + ", " + "daamkyColor10=" + this.daamkyColor10 + ", " + "daamkyColor11=" + this.daamkyColor11 + ", " + "daamkyColor12=" + this.daamkyColor12 + ", " + "daamkyColor13=" + this.daamkyColor13 + ", " + "daamkyColor14=" + this.daamkyColor14 + ", " + "flag=" + this.flag + ", " + "flag2=" + this.flag2 + ", " + "flag3=" + this.flag3 + "]";
      }

      private Data(
         DaamkyColor var1,
         DaamkyColor var2,
         DaamkyColor var3,
         DaamkyColor var4,
         DaamkyColor var5,
         DaamkyColor var6,
         DaamkyColor var7,
         DaamkyColor var8,
         DaamkyColor var9,
         DaamkyColor var10,
         DaamkyColor var11,
         DaamkyColor var12,
         DaamkyColor var13,
         DaamkyColor var14,
         boolean var15,
         boolean var16,
         boolean var17
      ) {
         this.daamkyColor = var1;
         this.daamkyColor2 = var2;
         this.daamkyColor3 = var3;
         this.daamkyColor4 = var4;
         this.daamkyColor5 = var5;
         this.daamkyColor6 = var6;
         this.daamkyColor7 = var7;
         this.daamkyColor8 = var8;
         this.daamkyColor9 = var9;
         this.daamkyColor10 = var10;
         this.daamkyColor11 = var11;
         this.daamkyColor12 = var12;
         this.daamkyColor13 = var13;
         this.daamkyColor14 = var14;
         this.flag = var15;
         this.flag2 = var16;
         this.flag3 = var17;
      }

      public DaamkyColor getDaamkyColor() {
         return this.daamkyColor;
      }

      public DaamkyColor getDaamkyColor2() {
         return this.daamkyColor2;
      }

      public DaamkyColor getDaamkyColor3() {
         return this.daamkyColor3;
      }

      public DaamkyColor getDaamkyColor4() {
         return this.daamkyColor4;
      }

      public DaamkyColor getDaamkyColor5() {
         return this.daamkyColor5;
      }

      public DaamkyColor getDaamkyColor6() {
         return this.daamkyColor6;
      }

      public DaamkyColor getDaamkyColor7() {
         return this.daamkyColor7;
      }

      public DaamkyColor getDaamkyColor8() {
         return this.daamkyColor8;
      }

      public DaamkyColor getDaamkyColor9() {
         return this.daamkyColor9;
      }

      public DaamkyColor getDaamkyColor10() {
         return this.daamkyColor10;
      }

      public DaamkyColor getDaamkyColor11() {
         return this.daamkyColor11;
      }

      public DaamkyColor getDaamkyColor12() {
         return this.daamkyColor12;
      }

      public DaamkyColor getDaamkyColor13() {
         return this.daamkyColor13;
      }

      public DaamkyColor getDaamkyColor14() {
         return this.daamkyColor14;
      }

      public boolean isFlag() {
         return this.flag;
      }

      public boolean isFlag2() {
         return this.flag2;
      }

      public boolean isFlag3() {
         return this.flag3;
      }
   }

   public static class Entry {
      private DaamkyColor daamkyColor;
      private DaamkyColor daamkyColor2;
      private DaamkyColor daamkyColor3;
      private DaamkyColor daamkyColor4;
      private DaamkyColor daamkyColor5;
      private DaamkyColor daamkyColor6;
      private DaamkyColor daamkyColor7;
      private DaamkyColor daamkyColor8;
      private DaamkyColor daamkyColor9;
      private DaamkyColor daamkyColor10;
      private DaamkyColor daamkyColor11;
      private DaamkyColor daamkyColor12;
      private DaamkyColor daamkyColor13;
      private DaamkyColor daamkyColor14;
      private DaamkyColor daamkyColor15;
      private DaamkyColor daamkyColor16;
      private boolean flag = false;
      private boolean flag2 = false;
      private boolean flag3 = false;

      public static ThemeStyle.Entry method2838() {
         return new ThemeStyle.Entry();
      }

      public ThemeStyle.Entry method2839(DaamkyColor var1) {
         this.daamkyColor = var1;
         return this;
      }

      public ThemeStyle.Entry method2840(DaamkyColor var1) {
         this.daamkyColor2 = var1;
         return this;
      }

      public ThemeStyle.Entry method2841(DaamkyColor var1) {
         this.daamkyColor3 = var1;
         return this;
      }

      public ThemeStyle.Entry method2842(DaamkyColor var1) {
         this.daamkyColor4 = var1;
         return this;
      }

      public ThemeStyle.Entry method2843(DaamkyColor var1) {
         this.daamkyColor5 = var1;
         return this;
      }

      public ThemeStyle.Entry method2844(DaamkyColor var1) {
         this.daamkyColor6 = var1;
         return this;
      }

      public ThemeStyle.Entry method2845(DaamkyColor var1) {
         this.daamkyColor7 = var1;
         return this;
      }

      public ThemeStyle.Entry method2846(DaamkyColor var1) {
         this.daamkyColor8 = var1;
         return this;
      }

      public ThemeStyle.Entry method2847(DaamkyColor var1) {
         this.daamkyColor9 = var1;
         return this;
      }

      public ThemeStyle.Entry method2848(DaamkyColor var1) {
         this.daamkyColor10 = var1;
         return this;
      }

      public ThemeStyle.Entry method2849(DaamkyColor var1) {
         this.daamkyColor11 = var1;
         return this;
      }

      public ThemeStyle.Entry method2850(DaamkyColor var1) {
         this.daamkyColor12 = var1;
         return this;
      }

      public ThemeStyle.Entry method2851(DaamkyColor var1) {
         this.daamkyColor13 = var1;
         return this;
      }

      public ThemeStyle.Entry method2852(DaamkyColor var1) {
         this.daamkyColor14 = var1;
         return this;
      }

      public ThemeStyle.Entry method2853(DaamkyColor var1) {
         this.daamkyColor15 = var1;
         return this;
      }

      public ThemeStyle.Entry method2854(DaamkyColor var1) {
         this.daamkyColor16 = var1;
         return this;
      }

      public ThemeStyle.Entry method2855(boolean var1) {
         this.flag = var1;
         return this;
      }

      public ThemeStyle.Entry method2856(boolean var1) {
         this.flag2 = var1;
         return this;
      }

      public ThemeStyle.Entry method2857(boolean var1) {
         this.flag3 = var1;
         return this;
      }

      public ThemeStyle method2858(String var1, String var2) {
         return new ThemeStyle(var1, var2, this);
      }
   }
}
