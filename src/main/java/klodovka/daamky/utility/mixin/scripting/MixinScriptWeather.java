package klodovka.daamky.utility.mixin.scripting;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import klodovka.daamky.utility.misc.ModuleHookDefinitions;

@Mixin({Level.class})
public abstract class MixinScriptWeather {
   @ModifyReturnValue(
      method = {"getRainLevel(F)F"},
      at = {@At("RETURN")}
   )
   private float daamky$scriptRain(float var1) {
      return ModuleHookDefinitions.class1213.active() && (Object)this instanceof ClientLevel
         ? (float)Math.max(0.0, Math.min(1.0, ModuleHookDefinitions.method6118(ModuleHookDefinitions.class1213, var1)))
         : var1;
   }

   @ModifyReturnValue(
      method = {"getThunderLevel(F)F"},
      at = {@At("RETURN")}
   )
   private float daamky$scriptThunder(float var1) {
      return ModuleHookDefinitions.class1214.active() && (Object)this instanceof ClientLevel
         ? (float)Math.max(0.0, Math.min(1.0, ModuleHookDefinitions.method6118(ModuleHookDefinitions.class1214, var1)))
         : var1;
   }
}
