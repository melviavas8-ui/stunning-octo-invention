package klodovka.daamky.utility.mixin.accessors;

import com.mojang.authlib.GameProfile;
import java.util.function.Function;
import net.minecraft.client.multiplayer.ClientConfigurationPacketListenerImpl;
import net.minecraft.client.multiplayer.KnownPacksManager;
import net.minecraft.client.multiplayer.RegistryDataCollector;
import net.minecraft.core.RegistryAccess.Frozen;
import net.minecraft.server.packs.resources.ResourceProvider;
import net.minecraft.world.flag.FeatureFlagSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({ClientConfigurationPacketListenerImpl.class})
public interface ClientConfigurationNetworkHandlerAccessor {
   @Accessor("localGameProfile")
   GameProfile daamky$getProfile();

   @Accessor("enabledFeatures")
   FeatureFlagSet daamky$getEnabledFeatures();

   @Accessor("registryDataCollector")
   RegistryDataCollector daamky$getClientRegistries();

   @Accessor("receivedRegistries")
   Frozen daamky$getRegistryManager();

   @Accessor("knownPacks")
   KnownPacksManager daamky$getDataPackManager();

   @Accessor("knownPacks")
   void daamky$setDataPackManager(KnownPacksManager var1);

   @Invoker("runWithResources")
   <T> T daamky$openClientDataPack(Function<ResourceProvider, T> var1);
}
