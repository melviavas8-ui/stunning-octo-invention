package klodovka.daamky;

import lombok.Generated;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import klodovka.daamky.client.screens.nlgui.style.DaamkyStyle;
import klodovka.daamky.utility.misc.ThemeStyle;

public final class ChatLogger implements MinecraftAccess {
   public static final Component text = method2023(DaamkyColor.INSTANCE5, DaamkyColor.INSTANCE, DaamkyColor.INSTANCE7);
   private static final String text2 = "\\u00A7.";

   public static void method2019(String var0) {
      method2020(ChatLogger.Type.INFO, var0);
   }

   public static void method2020(ChatLogger.Type var0, String var1) {
      if (mc.player != null) {
         DaamkyStyle var2 = Daamky.getInstance().getStyleManager().getCurrentStyle();
         MutableComponent var3 = method2023(
               var2.getPrimaryColor().getDaamkyColor(), var2.getSecondaryPrimaryColor().getDaamkyColor(), var2.getTextSecondary().getDaamkyColor()
            )
            .append(Component.literal(" "))
            .append(method2025(var1, var0, var2));
         mc.player.sendSystemMessage(var3);
      }
   }

   public static void method2021(String var0) {
      method2020(ChatLogger.Type.WARN, var0);
   }

   public static void method2022(String var0) {
      method2020(ChatLogger.Type.ERROR, var0);
   }

   private static MutableComponent method2023(DaamkyColor var0, DaamkyColor var1, DaamkyColor var2) {
      return Component.empty()
         .append(method2026("[ ", var2, false))
         .append(method2027("Daamky", var0.method7303(0.12F), var1.method7303(0.08F), true, 0))
         .append(method2026(" ]", var2, false));
   }

   private static MutableComponent method2024(ChatLogger.Type var0, ThemeStyle var1) {
      DaamkyColor var2 = var0.getDaamkyColor().method7295(var1.getDaamkyColor(), 0.15F).method7303(0.08F);
      DaamkyColor var3 = var2.method7295(var1.getDaamkyColor2(), 0.25F);
      return Component.empty()
         .append(method2026("<", var1.getDaamkyColor7(), false))
         .append(method2027(var0.getText(), var2, var3, true, 0))
         .append(method2026(">", var1.getDaamkyColor7(), false));
   }

   private static MutableComponent method2025(String var0, ChatLogger.Type var1, DaamkyStyle var2) {
      String var3 = var0 == null ? "" : var0.replaceAll("\\u00A7.", "");
      int var4 = Math.min(8, var3.codePointCount(0, var3.length()));
      DaamkyColor var5 = var1.getDaamkyColor().method7295(var2.getPrimaryColor().getDaamkyColor(), 0.3F).method7303(0.12F);
      DaamkyColor var6 = var2.getTextEnable().getDaamkyColor().method7295(var2.getSecondaryPrimaryColor().getDaamkyColor(), 0.15F);
      return method2027(var3, var5, var6, false, var4);
   }

   private static MutableComponent method2026(String var0, DaamkyColor var1, boolean var2) {
      return Component.literal(var0).setStyle(Style.EMPTY.withColor(var1.method7287()).withBold(var2));
   }

   private static MutableComponent method2027(String var0, DaamkyColor var1, DaamkyColor var2, boolean var3, int var4) {
      MutableComponent var5 = Component.empty();
      if (var0 != null && !var0.isEmpty()) {
         int var6 = var0.codePointCount(0, var0.length());
         int[] var7 = new int[]{0};
         var0.codePoints().forEach(var7x -> {
            float var8 = var6 <= 1 ? 0.0F : (float)var7[0] / (var6 - 1);
            DaamkyColor var9 = var1.method7295(var2, var8);
            boolean var10 = var3 || var7[0] < var4;
            var5.append(Component.literal(new String(Character.toChars(var7x))).setStyle(Style.EMPTY.withColor(var9.method7287()).withBold(var10)));
            var7[0]++;
         });
         return var5;
      } else {
         return var5;
      }
   }

   @Generated
   private ChatLogger() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static enum Type {
      WARN("WARN", new DaamkyColor(247, 206, 59)),
      ERROR("ERROR", new DaamkyColor(242, 79, 68)),
      INFO("INFO", new DaamkyColor(87, 126, 255));

      private final String text;
      private final DaamkyColor daamkyColor;

      @Generated
      public String getText() {
         return this.text;
      }

      @Generated
      public DaamkyColor getDaamkyColor() {
         return this.daamkyColor;
      }

      @Generated
      private Type(String var3, DaamkyColor var4) {
         this.text = var3;
         this.daamkyColor = var4;
      }
   }
}
