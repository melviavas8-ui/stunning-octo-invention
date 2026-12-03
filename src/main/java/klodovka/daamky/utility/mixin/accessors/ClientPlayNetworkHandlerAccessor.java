package klodovka.daamky.utility.mixin.accessors;

import java.util.Set;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientLevel.ClientLevelData;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({ClientPacketListener.class})
public interface ClientPlayNetworkHandlerAccessor {
   @Accessor("level")
   ClientLevel daamky$getWorld();

   @Accessor("level")
   void daamky$setWorld(ClientLevel var1);

   @Accessor("levelData")
   void daamky$setWorldProperties(ClientLevelData var1);

   @Accessor("levels")
   void daamky$setWorldKeys(Set<ResourceKey<Level>> var1);

   @Accessor("serverChunkRadius")
   void daamky$setChunkLoadDistance(int var1);

   @Accessor("serverChunkRadius")
   int daamky$getChunkLoadDistance();

   @Accessor("serverSimulationDistance")
   void daamky$setSimulationDistance(int var1);

   @Invoker("sendChatAcknowledgement")
   void daamky$sendAcknowledgment();
}
