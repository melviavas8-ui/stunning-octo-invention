package klodovka.daamky.client.screens.nlgui.style;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Generated;
import klodovka.daamky.DaamkyColor;
import klodovka.daamky.client.settings.ColorSetting;
import klodovka.daamky.client.settings.Setting;

public class DaamkyStyle {
   private static final String HUD_COLORS_VERSION_KEY = "hudColorsVersion";
   private static final int HUD_COLORS_VERSION = 2;
   private String name;
   private final ColorSetting primaryColor = new ColorSetting("nlgui.style.color.primaryColor", "nlgui.style.color.primaryColor.desc", GuiStyle.PRIMARY_COLOR);
   private final ColorSetting secondaryPrimaryColor = new ColorSetting(
      "nlgui.style.color.secondaryPrimaryColor", "nlgui.style.color.secondaryPrimaryColor.desc", GuiStyle.SECONDARY_PRIMARY_COLOR
   );
   private final ColorSetting glowColor1 = new ColorSetting(
      "nlgui.style.color.glowColor1", "nlgui.style.color.glowColor1.desc", GuiStyle.PRIMARY_COLOR.method7293(70)
   );
   private final ColorSetting glowColor2 = new ColorSetting(
      "nlgui.style.color.glowColor2", "nlgui.style.color.glowColor2.desc", GuiStyle.SECONDARY_PRIMARY_COLOR.method7293(70)
   );
   private final ColorSetting friendColor = new ColorSetting("nlgui.style.color.friendColor", "nlgui.style.color.friendColor.desc", GuiStyle.FRIEND_COLOR);
   private final ColorSetting glareColor = new ColorSetting("nlgui.style.color.glareColor", "nlgui.style.color.glareColor.desc", GuiStyle.GLARE_COLOR);
   private final ColorSetting leftBackground = new ColorSetting(
      "nlgui.style.color.leftBackground", "nlgui.style.color.leftBackground.desc", GuiStyle.LEFT_BACKGROUND
   );
   private final ColorSetting rightBackground = new ColorSetting(
      "nlgui.style.color.rightBackground", "nlgui.style.color.rightBackground.desc", GuiStyle.RIGHT_BACKGROUND
   );
   private final ColorSetting panelLeftBackground = new ColorSetting(
      "nlgui.style.color.panelLeftBackground", "nlgui.style.color.panelLeftBackground.desc", GuiStyle.PANEL_LEFT_BACKGROUND
   );
   private final ColorSetting surfaceEnableBackground = new ColorSetting(
      "nlgui.style.color.surfaceEnableBackground", "nlgui.style.color.surfaceEnableBackground.desc", GuiStyle.SURFACE_ENABLE_BACKGROUND
   );
   private final ColorSetting headerDisableBackground = new ColorSetting(
      "nlgui.style.color.headerDisableBackground", "nlgui.style.color.headerDisableBackground.desc", GuiStyle.HEADER_DISABLE_BACKGROUND
   );
   private final ColorSetting surfaceDisableBackground = new ColorSetting(
      "nlgui.style.color.surfaceDisableBackground", "nlgui.style.color.surfaceDisableBackground.desc", GuiStyle.SURFACE_DISABLE_BACKGROUND
   );
   private final ColorSetting fieldSurfaceBackground = new ColorSetting(
      "nlgui.style.color.fieldSurfaceBackground", "nlgui.style.color.fieldSurfaceBackground.desc", GuiStyle.FIELD_SURFACE_BACKGROUND
   );
   private final ColorSetting fieldBorder = new ColorSetting("nlgui.style.color.fieldBorder", "nlgui.style.color.fieldBorder.desc", GuiStyle.FIELD_BORDER);
   private final ColorSetting disableActiveBg = new ColorSetting(
      "nlgui.style.color.disableActiveBg", "nlgui.style.color.disableActiveBg.desc", GuiStyle.DISABLE_ACTIVE_BG
   );
   private final ColorSetting textEnable = new ColorSetting("nlgui.style.color.textEnable", "nlgui.style.color.textEnable.desc", GuiStyle.TEXT_ENABLE);
   private final ColorSetting textTertiary = new ColorSetting("nlgui.style.color.textTertiary", "nlgui.style.color.textTertiary.desc", GuiStyle.TEXT_TERTIARY);
   private final ColorSetting textSecondary = new ColorSetting(
      "nlgui.style.color.textSecondary", "nlgui.style.color.textSecondary.desc", GuiStyle.TEXT_SECONDARY
   );
   private final ColorSetting heartActiveBg = new ColorSetting(
      "nlgui.style.color.heartActiveBg", "nlgui.style.color.heartActiveBg.desc", GuiStyle.HEART_ACTIVE_BG
   );
   private final ColorSetting heartIcon = new ColorSetting("nlgui.style.color.heartIcon", "nlgui.style.color.heartIcon.desc", GuiStyle.HEART_ICON);
   private final ColorSetting hudBackground = new ColorSetting(
      "nlgui.style.color.hudBackground", "nlgui.style.color.hudBackground.desc", GuiStyle.HUD_BACKGROUND
   );
   private final ColorSetting headerHudBackground = new ColorSetting(
      "nlgui.style.color.headerHudBackground", "nlgui.style.color.headerHudBackground.desc", GuiStyle.HEADER_HUD_BACKGROUND
   );

   public DaamkyStyle() {
      this("");
   }

   public DaamkyStyle(String var1) {
      this.name = var1;
   }

   public void setDefaultsFromGuiStyle(DaamkyColor var1) {
      this.setDefaultsFromGuiStyle();
      this.leftBackground.setDaamkyColor(var1.method7293(this.leftBackground.getDaamkyColor().getIntValue4()));
      this.rightBackground.setDaamkyColor(var1.method7293(this.rightBackground.getDaamkyColor().getIntValue4()));
      this.panelLeftBackground.setDaamkyColor(var1.method7293(this.panelLeftBackground.getDaamkyColor().getIntValue4()));
      this.surfaceEnableBackground.setDaamkyColor(var1.method7293(this.surfaceEnableBackground.getDaamkyColor().getIntValue4()));
      this.headerDisableBackground.setDaamkyColor(var1.method7293(this.headerDisableBackground.getDaamkyColor().getIntValue4()));
      this.fieldSurfaceBackground.setDaamkyColor(GuiStyle.FIELD_SURFACE_BACKGROUND);
      this.surfaceDisableBackground.setDaamkyColor(var1.method7293(this.surfaceDisableBackground.getDaamkyColor().getIntValue4()));
      this.hudBackground.setDaamkyColor(var1.method7293(this.hudBackground.getDaamkyColor().getIntValue4()));
      this.headerHudBackground.setDaamkyColor(var1.method7293(this.headerHudBackground.getDaamkyColor().getIntValue4()));
   }

   public void setDefaultsFromGuiStyle() {
      this.leftBackground.setDaamkyColor(GuiStyle.LEFT_BACKGROUND);
      this.rightBackground.setDaamkyColor(GuiStyle.RIGHT_BACKGROUND);
      this.panelLeftBackground.setDaamkyColor(GuiStyle.PANEL_LEFT_BACKGROUND);
      this.surfaceEnableBackground.setDaamkyColor(GuiStyle.SURFACE_ENABLE_BACKGROUND);
      this.headerDisableBackground.setDaamkyColor(GuiStyle.HEADER_DISABLE_BACKGROUND);
      this.fieldSurfaceBackground.setDaamkyColor(GuiStyle.FIELD_SURFACE_BACKGROUND);
      this.fieldBorder.setDaamkyColor(GuiStyle.FIELD_BORDER);
      this.surfaceDisableBackground.setDaamkyColor(GuiStyle.SURFACE_DISABLE_BACKGROUND);
      this.textEnable.setDaamkyColor(GuiStyle.TEXT_ENABLE);
      this.textTertiary.setDaamkyColor(GuiStyle.TEXT_TERTIARY);
      this.textSecondary.setDaamkyColor(GuiStyle.TEXT_SECONDARY);
      this.glowColor1.setDaamkyColor(this.primaryColor.getDaamkyColor().method7293(70));
      this.glowColor2.setDaamkyColor(this.secondaryPrimaryColor.getDaamkyColor().method7293(70));
      this.friendColor.setDaamkyColor(GuiStyle.FRIEND_COLOR);
      this.glareColor.setDaamkyColor(GuiStyle.GLARE_COLOR);
      this.disableActiveBg.setDaamkyColor(GuiStyle.DISABLE_ACTIVE_BG);
      this.heartActiveBg.setDaamkyColor(GuiStyle.HEART_ACTIVE_BG);
      this.heartIcon.setDaamkyColor(GuiStyle.HEART_ICON);
   }

   public void safe(JsonObject var1) {
      var1.addProperty("name", this.name);
      this.leftBackground.safe(var1);
      this.rightBackground.safe(var1);
      this.panelLeftBackground.safe(var1);
      this.surfaceEnableBackground.safe(var1);
      this.headerDisableBackground.safe(var1);
      this.fieldSurfaceBackground.safe(var1);
      this.fieldBorder.safe(var1);
      this.surfaceDisableBackground.safe(var1);
      this.textEnable.safe(var1);
      this.textTertiary.safe(var1);
      this.textSecondary.safe(var1);
      this.primaryColor.safe(var1);
      this.secondaryPrimaryColor.safe(var1);
      this.glowColor1.safe(var1);
      this.glowColor2.safe(var1);
      this.friendColor.safe(var1);
      this.glareColor.safe(var1);
      this.disableActiveBg.safe(var1);
      this.heartActiveBg.safe(var1);
      this.heartIcon.safe(var1);
      this.hudBackground.safe(var1);
      this.headerHudBackground.safe(var1);
      var1.addProperty("hudColorsVersion", 2);
   }

   public void load(JsonObject var1) {
      if (var1.has("name")) {
         this.name = var1.get("name").getAsString();
      }

      this.loadColor(var1, this.leftBackground, "leftBackground");
      this.loadColor(var1, this.rightBackground, "rightBackground");
      this.loadColor(var1, this.panelLeftBackground, "panelLeftBackground");
      this.loadColor(var1, this.surfaceEnableBackground, "surfaceEnableBackground");
      this.loadColor(var1, this.headerDisableBackground, "headerDisableBackground");
      this.loadColor(var1, this.fieldSurfaceBackground, "fieldSurfaceBackground");
      this.loadColor(var1, this.fieldBorder, "fieldBorder");
      this.loadColor(var1, this.surfaceDisableBackground, "surfaceDisableBackground");
      this.loadColor(var1, this.textEnable, "textEnable");
      this.loadColor(var1, this.textTertiary, "textTertiary");
      this.loadColor(var1, this.textSecondary, "textSecondary");
      this.loadColor(var1, this.primaryColor, "primaryColor");
      this.loadColor(var1, this.secondaryPrimaryColor);
      this.loadColor(var1, this.glowColor1);
      this.loadColor(var1, this.glowColor2);
      this.loadColor(var1, this.friendColor);
      this.loadColor(var1, this.glareColor, "glareColor");
      this.loadColor(var1, this.disableActiveBg, "disableActiveBg");
      this.loadColor(var1, this.heartActiveBg, "heartActiveBg");
      this.loadColor(var1, this.heartIcon, "heartIcon");
      if (var1.has("hudColorsVersion") && var1.get("hudColorsVersion").getAsInt() >= 2) {
         this.loadColor(var1, this.hudBackground, "hudBackground");
         this.loadColor(var1, this.headerHudBackground, "headerHudBackground");
      }
   }

   private void loadColor(JsonObject var1, ColorSetting var2, String... var3) {
      if (var1.has(var2.getKey())) {
         var2.method1446(var1.get(var2.getKey()).getAsInt());
      } else {
         for (String var7 : var3) {
            if (var1.has(var7)) {
               var2.method1446(var1.get(var7).getAsInt());
               return;
            }
         }
      }
   }

   public List<Setting> getSettings() {
      return Arrays.stream(this.getClass().getDeclaredFields()).map(var1 -> {
         try {
            var1.setAccessible(true);
            return var1.get(this);
         } catch (IllegalAccessException var3) {
            var3.printStackTrace();
            return null;
         }
      }).filter(var0 -> var0 instanceof Setting).map(var0 -> (Setting)var0).collect(Collectors.toList());
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public ColorSetting getPrimaryColor() {
      return this.primaryColor;
   }

   @Generated
   public ColorSetting getSecondaryPrimaryColor() {
      return this.secondaryPrimaryColor;
   }

   @Generated
   public ColorSetting getGlowColor1() {
      return this.glowColor1;
   }

   @Generated
   public ColorSetting getGlowColor2() {
      return this.glowColor2;
   }

   @Generated
   public ColorSetting getFriendColor() {
      return this.friendColor;
   }

   @Generated
   public ColorSetting getGlareColor() {
      return this.glareColor;
   }

   @Generated
   public ColorSetting getLeftBackground() {
      return this.leftBackground;
   }

   @Generated
   public ColorSetting getRightBackground() {
      return this.rightBackground;
   }

   @Generated
   public ColorSetting getPanelLeftBackground() {
      return this.panelLeftBackground;
   }

   @Generated
   public ColorSetting getSurfaceEnableBackground() {
      return this.surfaceEnableBackground;
   }

   @Generated
   public ColorSetting getHeaderDisableBackground() {
      return this.headerDisableBackground;
   }

   @Generated
   public ColorSetting getSurfaceDisableBackground() {
      return this.surfaceDisableBackground;
   }

   @Generated
   public ColorSetting getFieldSurfaceBackground() {
      return this.fieldSurfaceBackground;
   }

   @Generated
   public ColorSetting getFieldBorder() {
      return this.fieldBorder;
   }

   @Generated
   public ColorSetting getDisableActiveBg() {
      return this.disableActiveBg;
   }

   @Generated
   public ColorSetting getTextEnable() {
      return this.textEnable;
   }

   @Generated
   public ColorSetting getTextTertiary() {
      return this.textTertiary;
   }

   @Generated
   public ColorSetting getTextSecondary() {
      return this.textSecondary;
   }

   @Generated
   public ColorSetting getHeartActiveBg() {
      return this.heartActiveBg;
   }

   @Generated
   public ColorSetting getHeartIcon() {
      return this.heartIcon;
   }

   @Generated
   public ColorSetting getHudBackground() {
      return this.hudBackground;
   }

   @Generated
   public ColorSetting getHeaderHudBackground() {
      return this.headerHudBackground;
   }

   @Generated
   public void setName(String var1) {
      this.name = var1;
   }
}
