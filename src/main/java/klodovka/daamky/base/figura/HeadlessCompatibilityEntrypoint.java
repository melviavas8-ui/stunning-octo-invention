package klodovka.daamky.base.figura;

import net.fabricmc.api.ClientModInitializer;
import klodovka.daamky.base.figura.lua.FiguraAPIManager;
import klodovka.daamky.base.figura.lua.HeadlessActionWheelAPI;
import klodovka.daamky.base.figura.lua.HeadlessConfigAPI;

public final class HeadlessCompatibilityEntrypoint implements ClientModInitializer {
   public void onInitializeClient() {
      FiguraAPIManager.API_GETTERS.put("action_wheel", var0 -> HeadlessActionWheelAPI.create());
      FiguraAPIManager.API_GETTERS.put("config", var0 -> HeadlessConfigAPI.create());
   }
}
