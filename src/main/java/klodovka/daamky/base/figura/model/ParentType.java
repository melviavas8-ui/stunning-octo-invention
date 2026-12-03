package klodovka.daamky.base.figura.model;

import klodovka.daamky.base.figura.math.vector.FiguraVec3;

public enum ParentType {
   None("NONE", "Model", "MODEL"),
   Head(VanillaModelProvider.HEAD, "HEAD"),
   Body(VanillaModelProvider.BODY, "BODY"),
   LeftArm(VanillaModelProvider.LEFT_ARM, FiguraVec3.of(5.0, 2.0, 0.0), "LEFT_ARM"),
   RightArm(VanillaModelProvider.RIGHT_ARM, FiguraVec3.of(-5.0, 2.0, 0.0), "RIGHT_ARM"),
   LeftLeggingPivot(false, true, "LEFT_LEGGING_PIVOT", "LeftLeggingPivot"),
   RightLeggingPivot(false, true, "RIGHT_LEGGING_PIVOT", "RightLeggingPivot"),
   LeftLeg(VanillaModelProvider.LEFT_LEG, FiguraVec3.of(1.9, 12.0, 0.0), "LEFT_LEG"),
   RightLeg(VanillaModelProvider.RIGHT_LEG, FiguraVec3.of(-1.9, 12.0, 0.0), "RIGHT_LEG"),
   LeftElytraPivot(false, true, "LEFT_ELYTRA_PIVOT", "LeftElytraPivot", "LeftWingPivot", "LEFT_WING_PIVOT"),
   RightElytraPivot(false, true, "RIGHT_ELYTRA_PIVOT", "RightElytraPivot", "RightWingPivot", "RIGHT_WING_PIVOT"),
   LeftElytra(true, VanillaModelProvider.LEFT_ELYTRON, FiguraVec3.of(5.0, 0.0, 0.0), "LEFT_ELYTRA", "LeftElytron", "LEFT_ELYTRON"),
   RightElytra(true, VanillaModelProvider.RIGHT_ELYTRON, FiguraVec3.of(-5.0, 0.0, 0.0), "RIGHT_ELYTRA", "RightElytron", "RIGHT_ELYTRON"),
   Cape(true, VanillaModelProvider.FAKE_CAPE, FiguraVec3.of(), "CAPE"),
   World(true, false, "WORLD"),
   Hud(true, false, "HUD", "HeadsUpDisplay", "Gui", "GUI", "GraphicalUserInterface", "JraficalUserInterface"),
   Camera("CAMERA", "Billboard", "BILLBOARD"),
   Skull(true, false, "SKULL", "☠"),
   Portrait(true, false, "PORTRAIT"),
   Arrow(true, false, "ARROW"),
   Trident(true, false, "TRIDENT"),
   Item(true, false, "ITEM"),
   LeftItemPivot(false, true, "LEFT_ITEM_PIVOT"),
   RightItemPivot(false, true, "RIGHT_ITEM_PIVOT"),
   LeftSpyglassPivot(false, true, "LEFT_SPYGLASS_PIVOT"),
   RightSpyglassPivot(false, true, "RIGHT_SPYGLASS_PIVOT"),
   LeftParrotPivot(false, true, "LEFT_PARROT_PIVOT"),
   RightParrotPivot(false, true, "RIGHT_PARROT_PIVOT"),
   HelmetItemPivot(false, true, "HELMET_ITEM_PIVOT"),
   HelmetPivot(false, true, "HELMET_PIVOT", "HelmetPivot"),
   ChestplatePivot(false, true, "CHESTPLATE_PIVOT", "ChestplatePivot", "ChestplateBodyPivot", "CHESTPLATE_BODY_PIVOT"),
   LeftShoulderPivot(false, true, "LEFT_SHOULDER_PIVOT", "LeftShoulderPivot"),
   RightShoulderPivot(false, true, "RIGHT_SHOULDER_PIVOT", "RightShoulderPivot"),
   LeggingsPivot(false, true, "LEGGINGS_PIVOT", "LeggingsPivot", "BeltPivot", "BELT_PIVOT"),
   LeftBootPivot(false, true, "LEFT_BOOT_PIVOT", "LeftBootPivot"),
   RightBootPivot(false, true, "RIGHT_BOOT_PIVOT", "RightBootPivot");

   public final VanillaModelProvider provider;
   public final FiguraVec3 offset;
   public final String[] aliases;
   public final boolean isSeparate;
   public final boolean isPivot;
   public final boolean isRenderLayer;

   ParentType(String... aliases) {
      this(false, false, false, (VanillaModelProvider)null, FiguraVec3.of(), aliases);
   }

   ParentType(VanillaModelProvider provider, String... aliases) {
      this(false, false, false, provider, FiguraVec3.of(), aliases);
   }

   ParentType(boolean isSeparate, boolean isPivot, String... aliases) {
      this(isSeparate, isPivot, false, (VanillaModelProvider)null, FiguraVec3.of(), aliases);
   }

   ParentType(VanillaModelProvider provider, FiguraVec3 offset, String... aliases) {
      this(false, false, false, provider, offset, aliases);
   }

   ParentType(boolean isSeparate, VanillaModelProvider provider, FiguraVec3 offset, String... aliases) {
      this(isSeparate, false, true, provider, offset, aliases);
   }

   ParentType(boolean isSeparate, boolean isPivot, boolean isRenderLayer, VanillaModelProvider provider, FiguraVec3 offset, String... aliases) {
      this.isSeparate = isSeparate;
      this.isPivot = isPivot;
      this.isRenderLayer = isRenderLayer;
      this.provider = provider;
      this.offset = offset;
      this.aliases = aliases;
   }

   public static ParentType get(String name) {
      if (name == null) {
         return None;
      }

      for (ParentType parentType : values()) {
         if (name.startsWith(parentType.name())) {
            return parentType;
         }

         for (String alias : parentType.aliases) {
            if (name.startsWith(alias)) {
               return parentType;
            }
         }
      }

      return None;
   }
}
