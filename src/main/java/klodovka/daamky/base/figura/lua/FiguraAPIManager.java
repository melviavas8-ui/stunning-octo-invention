package klodovka.daamky.base.figura.lua;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Function;
import klodovka.daamky.base.figura.animation.Animation;
import klodovka.daamky.base.figura.lua.api.AnimationAPI;
import klodovka.daamky.base.figura.lua.api.AvatarAPI;
import klodovka.daamky.base.figura.lua.api.ClientAPI;
import klodovka.daamky.base.figura.lua.api.FileAPI;
import klodovka.daamky.base.figura.lua.api.HostAPI;
import klodovka.daamky.base.figura.lua.api.RaycastAPI;
import klodovka.daamky.base.figura.lua.api.RendererAPI;
import klodovka.daamky.base.figura.lua.api.TextureAPI;
import klodovka.daamky.base.figura.lua.api.TextureAtlasAPI;
import klodovka.daamky.base.figura.lua.api.data.DataAPI;
import klodovka.daamky.base.figura.lua.api.data.FiguraBuffer;
import klodovka.daamky.base.figura.lua.api.data.FiguraFuture;
import klodovka.daamky.base.figura.lua.api.data.FiguraInputStream;
import klodovka.daamky.base.figura.lua.api.data.FiguraOutputStream;
import klodovka.daamky.base.figura.lua.api.data.ResourcesAPI;
import klodovka.daamky.base.figura.lua.api.entity.EntityAPI;
import klodovka.daamky.base.figura.lua.api.entity.LivingEntityAPI;
import klodovka.daamky.base.figura.lua.api.entity.NullEntity;
import klodovka.daamky.base.figura.lua.api.entity.PlayerAPI;
import klodovka.daamky.base.figura.lua.api.entity.ViewerAPI;
import klodovka.daamky.base.figura.lua.api.event.EventsAPI;
import klodovka.daamky.base.figura.lua.api.event.LuaEvent;
import klodovka.daamky.base.figura.lua.api.json.FiguraJsonArray;
import klodovka.daamky.base.figura.lua.api.json.FiguraJsonBuilder;
import klodovka.daamky.base.figura.lua.api.json.FiguraJsonObject;
import klodovka.daamky.base.figura.lua.api.json.FiguraJsonSerializer;
import klodovka.daamky.base.figura.lua.api.json.JsonAPI;
import klodovka.daamky.base.figura.lua.api.keybind.FiguraKeybind;
import klodovka.daamky.base.figura.lua.api.keybind.KeybindAPI;
import klodovka.daamky.base.figura.lua.api.math.MatricesAPI;
import klodovka.daamky.base.figura.lua.api.math.VectorsAPI;
import klodovka.daamky.base.figura.lua.api.nameplate.EntityNameplateCustomization;
import klodovka.daamky.base.figura.lua.api.nameplate.NameplateAPI;
import klodovka.daamky.base.figura.lua.api.nameplate.NameplateCustomization;
import klodovka.daamky.base.figura.lua.api.nameplate.NameplateCustomizationGroup;
import klodovka.daamky.base.figura.lua.api.particle.LuaParticle;
import klodovka.daamky.base.figura.lua.api.particle.ParticleAPI;
import klodovka.daamky.base.figura.lua.api.ping.PingAPI;
import klodovka.daamky.base.figura.lua.api.ping.PingFunction;
import klodovka.daamky.base.figura.lua.api.sound.LuaSound;
import klodovka.daamky.base.figura.lua.api.sound.SoundAPI;
import klodovka.daamky.base.figura.lua.api.vanilla_model.VanillaGroupPart;
import klodovka.daamky.base.figura.lua.api.vanilla_model.VanillaModelAPI;
import klodovka.daamky.base.figura.lua.api.vanilla_model.VanillaModelPart;
import klodovka.daamky.base.figura.lua.api.vanilla_model.VanillaPart;
import klodovka.daamky.base.figura.lua.api.world.BiomeAPI;
import klodovka.daamky.base.figura.lua.api.world.BlockStateAPI;
import klodovka.daamky.base.figura.lua.api.world.ItemStackAPI;
import klodovka.daamky.base.figura.lua.api.world.WorldAPI;
import klodovka.daamky.base.figura.math.matrix.FiguraMat2;
import klodovka.daamky.base.figura.math.matrix.FiguraMat3;
import klodovka.daamky.base.figura.math.matrix.FiguraMat4;
import klodovka.daamky.base.figura.math.vector.FiguraVec2;
import klodovka.daamky.base.figura.math.vector.FiguraVec3;
import klodovka.daamky.base.figura.math.vector.FiguraVec4;
import klodovka.daamky.base.figura.model.FiguraModelPart;
import klodovka.daamky.base.figura.model.rendering.Vertex;
import klodovka.daamky.base.figura.model.rendering.texture.FiguraTexture;
import klodovka.daamky.base.figura.model.rendertasks.BlockTask;
import klodovka.daamky.base.figura.model.rendertasks.EntityTask;
import klodovka.daamky.base.figura.model.rendertasks.ItemTask;
import klodovka.daamky.base.figura.model.rendertasks.RenderTask;
import klodovka.daamky.base.figura.model.rendertasks.SpriteTask;
import klodovka.daamky.base.figura.model.rendertasks.TextTask;

public final class FiguraAPIManager {
   public static final Set<Class<?>> WHITELISTED_CLASSES = new LinkedHashSet<Class<?>>() {
      {
         this.add(FiguraVec2.class);
         this.add(FiguraVec3.class);
         this.add(FiguraVec4.class);
         this.add(FiguraMat2.class);
         this.add(FiguraMat3.class);
         this.add(FiguraMat4.class);
         this.add(NullEntity.class);
         this.add(EntityAPI.class);
         this.add(LivingEntityAPI.class);
         this.add(PlayerAPI.class);
         this.add(ViewerAPI.class);
         this.add(EventsAPI.class);
         this.add(LuaEvent.class);
         this.add(Vertex.class);
         this.add(FiguraModelPart.class);
         this.add(RenderTask.class);
         this.add(ItemTask.class);
         this.add(BlockTask.class);
         this.add(EntityTask.class);
         this.add(TextTask.class);
         this.add(SpriteTask.class);
         this.add(SoundAPI.class);
         this.add(LuaSound.class);
         this.add(ParticleAPI.class);
         this.add(LuaParticle.class);
         this.add(VanillaModelAPI.class);
         this.add(VanillaPart.class);
         this.add(VanillaGroupPart.class);
         this.add(VanillaModelPart.class);
         this.add(KeybindAPI.class);
         this.add(FiguraKeybind.class);
         this.add(NameplateAPI.class);
         this.add(NameplateCustomization.class);
         this.add(EntityNameplateCustomization.class);
         this.add(NameplateCustomizationGroup.class);
         this.add(VectorsAPI.class);
         this.add(MatricesAPI.class);
         this.add(WorldAPI.class);
         this.add(BlockStateAPI.class);
         this.add(ItemStackAPI.class);
         this.add(BiomeAPI.class);
         this.add(PingAPI.class);
         this.add(PingFunction.class);
         this.add(TextureAPI.class);
         this.add(FiguraTexture.class);
         this.add(TextureAtlasAPI.class);
         this.add(DataAPI.class);
         this.add(FiguraBuffer.class);
         this.add(FiguraInputStream.class);
         this.add(FiguraOutputStream.class);
         this.add(FiguraFuture.class);
         this.add(FileAPI.class);
         this.add(ResourcesAPI.class);
         this.add(AnimationAPI.class);
         this.add(Animation.class);
         this.add(HostAPI.class);
         this.add(RendererAPI.class);
         this.add(ClientAPI.class);
         this.add(AvatarAPI.class);
         this.add(JsonAPI.class);
         this.add(FiguraJsonBuilder.class);
         this.add(FiguraJsonSerializer.class);
         this.add(FiguraJsonArray.class);
         this.add(FiguraJsonObject.class);
         this.add(RaycastAPI.class);
      }
   };
   public static final Map<String, Function<FiguraLuaRuntime, Object>> API_GETTERS = new LinkedHashMap<String, Function<FiguraLuaRuntime, Object>>() {
      {
         this.put("events", r -> r.events = new EventsAPI());
         this.put("sounds", r -> new SoundAPI(r.owner));
         this.put("vanilla_model", r -> r.vanilla_model = new VanillaModelAPI(r.owner));
         this.put("keybinds", r -> r.keybinds = new KeybindAPI(r.owner));
         this.put("host", r -> r.host = new HostAPI(r.owner));
         this.put("nameplate", r -> r.nameplate = new NameplateAPI());
         this.put("renderer", r -> r.renderer = new RendererAPI(r.owner));
         this.put("animations", r -> r.animations = new AnimationAPI(r.owner));
         this.put("client", r -> ClientAPI.INSTANCE);
         this.put("particles", r -> r.particles = new ParticleAPI(r.owner));
         this.put("avatar", r -> r.avatar_meta = new AvatarAPI(r.owner));
         this.put("vectors", r -> VectorsAPI.INSTANCE);
         this.put("matrices", r -> MatricesAPI.INSTANCE);
         this.put("world", r -> WorldAPI.INSTANCE);
         this.put("pings", r -> r.ping = new PingAPI(r.owner));
         this.put("textures", r -> r.texture = new TextureAPI(r.owner));
         this.put("data", r -> new DataAPI(r.owner));
         this.put("file", r -> new FileAPI(r.owner));
         this.put("json", r -> JsonAPI.INSTANCE);
         this.put("resources", r -> new ResourcesAPI(r.owner));
         this.put("raycast", r -> r.raycast = new RaycastAPI(r.owner));
      }
   };

   private FiguraAPIManager() {
   }

   public static void setupTypesAndAPIs(FiguraLuaRuntime runtime) {
      for (Class<?> clazz : WHITELISTED_CLASSES) {
         runtime.registerClass(clazz);
      }

      for (Entry<String, Function<FiguraLuaRuntime, Object>> entry : API_GETTERS.entrySet()) {
         runtime.setGlobal(entry.getKey(), entry.getValue().apply(runtime));
      }
   }
}
