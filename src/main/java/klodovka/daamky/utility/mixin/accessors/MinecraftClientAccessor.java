package klodovka.daamky.utility.mixin.accessors;

import com.mojang.authlib.minecraft.UserApiService;
import java.net.Proxy;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ProfileKeyPairManager;
import net.minecraft.client.multiplayer.chat.report.ReportingContext;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.server.Services;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({Minecraft.class})
public interface MinecraftClientAccessor {
   @Invoker("updateLevelInEngines")
   void daamky$setWorld(@Nullable ClientLevel var1);

   @Invoker("startUseItem")
   void daamky$doItemUse();

   @Invoker("startAttack")
   boolean daamky$doAttack();

   @Accessor("user")
   @Mutable
   void daamky$setSession(User var1);

   @Accessor("proxy")
   Proxy daamky$getNetworkProxy();

   @Accessor("services")
   @Mutable
   void daamky$setApiServices(Services var1);

   @Accessor("userApiService")
   @Mutable
   void daamky$setUserApiService(UserApiService var1);

   @Accessor("profileKeyPairManager")
   @Mutable
   void daamky$setProfileKeys(ProfileKeyPairManager var1);

   @Accessor("reportingContext")
   @Mutable
   void daamky$setAbuseReportContext(ReportingContext var1);

   @Accessor("missTime")
   int daamky$getAttackCooldown();

   @Accessor("missTime")
   void daamky$setAttackCooldown(int var1);

   @Accessor("levelRenderer")
   LevelRenderer daamky$getWorldRenderer();

   @Accessor("levelRenderer")
   @Mutable
   void daamky$setWorldRenderer(LevelRenderer var1);
}
