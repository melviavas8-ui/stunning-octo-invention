package klodovka.daamky.utility.misc;

import lombok.Generated;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import klodovka.daamky.MinecraftAccess;
import klodovka.daamky.client.modules.impl.render.InterfaceModule;

public class ClientSounds implements MinecraftAccess {
   public final SoundEvent soundEvent = SoundEvent.createVariableRangeEvent(Identifier.parse("daamky:gui_open"));
   public final SoundEvent soundEvent2 = SoundEvent.createVariableRangeEvent(Identifier.parse("daamky:gui_close"));
   public final SoundEvent soundEvent3 = SoundEvent.createVariableRangeEvent(Identifier.parse("daamky:module_enable"));
   public final SoundEvent soundEvent4 = SoundEvent.createVariableRangeEvent(Identifier.parse("daamky:module_disable"));
   public final SoundEvent soundEvent5 = SoundEvent.createVariableRangeEvent(Identifier.parse("daamky:enable4"));
   public final SoundEvent soundEvent6 = SoundEvent.createVariableRangeEvent(Identifier.parse("daamky:disable4"));
   public final SoundEvent soundEvent7 = SoundEvent.createVariableRangeEvent(Identifier.parse("daamky:click_left"));
   public final SoundEvent soundEvent8 = SoundEvent.createVariableRangeEvent(Identifier.parse("daamky:click_right"));
   public final SoundEvent soundEvent9 = SoundEvent.createVariableRangeEvent(Identifier.parse("daamky:slider_step"));
   public final SoundEvent soundEvent10 = SoundEvent.createVariableRangeEvent(Identifier.parse("daamky:category_switch"));
   public final SoundEvent soundEvent11 = SoundEvent.createVariableRangeEvent(Identifier.parse("daamky:bind_set"));
   public final SoundEvent soundEvent12 = SoundEvent.createVariableRangeEvent(Identifier.parse("daamky:bind_clear"));
   public final SoundEvent soundEvent13 = SoundEvent.createVariableRangeEvent(Identifier.parse("daamky:input_confirm"));
   public final SoundEvent soundEvent14 = SoundEvent.createVariableRangeEvent(Identifier.parse("daamky:input_cancel"));

   public ClientSounds() {
      Registry.register(BuiltInRegistries.SOUND_EVENT, this.soundEvent.location(), this.soundEvent);
      Registry.register(BuiltInRegistries.SOUND_EVENT, this.soundEvent2.location(), this.soundEvent2);
      Registry.register(BuiltInRegistries.SOUND_EVENT, this.soundEvent3.location(), this.soundEvent3);
      Registry.register(BuiltInRegistries.SOUND_EVENT, this.soundEvent4.location(), this.soundEvent4);
      Registry.register(BuiltInRegistries.SOUND_EVENT, this.soundEvent5.location(), this.soundEvent5);
      Registry.register(BuiltInRegistries.SOUND_EVENT, this.soundEvent6.location(), this.soundEvent6);
      Registry.register(BuiltInRegistries.SOUND_EVENT, this.soundEvent7.location(), this.soundEvent7);
      Registry.register(BuiltInRegistries.SOUND_EVENT, this.soundEvent8.location(), this.soundEvent8);
      Registry.register(BuiltInRegistries.SOUND_EVENT, this.soundEvent9.location(), this.soundEvent9);
      Registry.register(BuiltInRegistries.SOUND_EVENT, this.soundEvent10.location(), this.soundEvent10);
      Registry.register(BuiltInRegistries.SOUND_EVENT, this.soundEvent11.location(), this.soundEvent11);
      Registry.register(BuiltInRegistries.SOUND_EVENT, this.soundEvent12.location(), this.soundEvent12);
      Registry.register(BuiltInRegistries.SOUND_EVENT, this.soundEvent13.location(), this.soundEvent13);
      Registry.register(BuiltInRegistries.SOUND_EVENT, this.soundEvent14.location(), this.soundEvent14);
   }

   public void method1561(SoundEvent var1) {
      this.method1576(var1, InterfaceModule.INSTANCE.volume.getValue3(), 1.0F);
   }

   public void method1562() {
      float var1 = InterfaceModule.INSTANCE.volume.getValue3();
      this.method1576(this.soundEvent7, var1 * 0.75F, 0.9F);
      this.method1576(this.soundEvent5, var1 * 0.45F, 1.5F);
   }

   public void method1563() {
      float var1 = InterfaceModule.INSTANCE.volume.getValue3();
      this.method1576(this.soundEvent8, var1 * 0.7F, 1.05F);
      this.method1576(this.soundEvent6, var1 * 0.4F, 0.85F);
   }

   public void method1564(int var1, int var2) {
      float var3 = var2 > 1 ? (float)var1 / (var2 - 1) : 0.0F;
      this.method1576(this.soundEvent10, InterfaceModule.INSTANCE.volume.getValue3() * 0.6F, 0.94F + var3 * 0.2F);
   }

   public void method1565(boolean var1) {
      this.method1576(var1 ? this.soundEvent3 : this.soundEvent4, InterfaceModule.INSTANCE.volume.getValue3(), 1.0F);
   }

   public void method1566() {
      this.method1576(this.soundEvent11, InterfaceModule.INSTANCE.volume.getValue3() * 0.7F, 1.0F);
   }

   public void method1567() {
      this.method1576(this.soundEvent12, InterfaceModule.INSTANCE.volume.getValue3() * 0.65F, 1.0F);
   }

   public void method1568() {
      this.method1576(this.soundEvent13, InterfaceModule.INSTANCE.volume.getValue3() * 0.6F, 1.0F);
   }

   public void method1569() {
      this.method1576(this.soundEvent14, InterfaceModule.INSTANCE.volume.getValue3() * 0.55F, 1.0F);
   }

   public void method1570(boolean var1) {
      this.method1576(var1 ? this.soundEvent8 : this.soundEvent7, InterfaceModule.INSTANCE.volume.getValue3() * 0.8F, 1.0F);
   }

   public void method1571(float var1) {
      this.method1576(this.soundEvent9, InterfaceModule.INSTANCE.volume.getValue3() * 0.5F, 0.92F + Mth.clamp(var1, 0.0F, 1.0F) * 0.28F);
   }

   public void method1572() {
      float var1 = InterfaceModule.INSTANCE.volume.getValue3();
      this.method1576(this.soundEvent7, var1 * 0.55F, 1.25F);
      this.method1576(this.soundEvent5, var1 * 0.35F, 1.6F);
   }

   public void method1573() {
      float var1 = InterfaceModule.INSTANCE.volume.getValue3();
      this.method1576(this.soundEvent5, var1 * 0.5F, 0.95F);
      this.method1576(this.soundEvent7, var1 * 0.3F, 0.8F);
   }

   public void method1574() {
      float var1 = InterfaceModule.INSTANCE.volume.getValue3();
      this.method1576(this.soundEvent7, var1 * 0.6F, 1.1F);
      this.method1576(this.soundEvent9, var1 * 0.35F, 1.35F);
   }

   public void method1575() {
      this.method1576(this.soundEvent9, InterfaceModule.INSTANCE.volume.getValue3() * 0.3F, 1.45F);
   }

   public void method1576(SoundEvent var1, float var2, float var3) {
      mc.getSoundManager().play(SimpleSoundInstance.forUI(var1, var3, var2));
   }

   @Generated
   public SoundEvent getSoundEvent() {
      return this.soundEvent;
   }

   @Generated
   public SoundEvent getSoundEvent2() {
      return this.soundEvent2;
   }

   @Generated
   public SoundEvent getSoundEvent3() {
      return this.soundEvent3;
   }

   @Generated
   public SoundEvent getSoundEvent4() {
      return this.soundEvent4;
   }

   @Generated
   public SoundEvent getSoundEvent5() {
      return this.soundEvent5;
   }

   @Generated
   public SoundEvent getSoundEvent6() {
      return this.soundEvent6;
   }

   @Generated
   public SoundEvent getSoundEvent7() {
      return this.soundEvent7;
   }

   @Generated
   public SoundEvent getSoundEvent8() {
      return this.soundEvent8;
   }

   @Generated
   public SoundEvent getSoundEvent9() {
      return this.soundEvent9;
   }

   @Generated
   public SoundEvent getSoundEvent10() {
      return this.soundEvent10;
   }

   @Generated
   public SoundEvent getSoundEvent11() {
      return this.soundEvent11;
   }

   @Generated
   public SoundEvent getSoundEvent12() {
      return this.soundEvent12;
   }

   @Generated
   public SoundEvent getSoundEvent13() {
      return this.soundEvent13;
   }

   @Generated
   public SoundEvent getSoundEvent14() {
      return this.soundEvent14;
   }
}
