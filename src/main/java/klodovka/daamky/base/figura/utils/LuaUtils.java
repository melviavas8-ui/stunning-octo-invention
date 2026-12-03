package klodovka.daamky.base.figura.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mojang.brigadier.StringReader;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Optional;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.arguments.SlotArgument;
import net.minecraft.commands.arguments.blocks.BlockStateArgument;
import net.minecraft.commands.arguments.item.ItemArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.TypedDataComponent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaString;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import klodovka.daamky.base.figura.lua.NbtToLua;
import klodovka.daamky.base.figura.lua.ReadOnlyLuaTable;
import klodovka.daamky.base.figura.lua.api.json.FiguraJsonSerializer;
import klodovka.daamky.base.figura.lua.api.world.BlockStateAPI;
import klodovka.daamky.base.figura.lua.api.world.ItemStackAPI;
import klodovka.daamky.base.figura.lua.api.world.WorldAPI;
import klodovka.daamky.base.figura.math.vector.FiguraVec2;
import klodovka.daamky.base.figura.math.vector.FiguraVec3;
import klodovka.daamky.base.figura.math.vector.FiguraVec4;
import klodovka.daamky.base.figura.math.vector.FiguraVector;

public class LuaUtils {
   public static Object[] parseVec(String methodName, int[] vectorSizes, double[] defaultValues, Class<?>[] expectedReturns, Object... args) {
      ArrayList<Object> ret = new ArrayList<>(args.length);
      int i = 0;

      for (int size : vectorSizes) {
         if (args[i] instanceof FiguraVector vec) {
            if (vec.size() != size) {
               throw new LuaError(
                  "Illegal argument at position " + (i + 1) + " to " + methodName + "(): Expected Vector" + size + ", recieved Vector" + vec.size()
               );
            }

            ret.add(vec);
            i++;
         } else if (args[i] != null && !(args[i] instanceof Number)) {
            if (args[i] != null) {
               throw new LuaError(
                  "Illegal argument at position "
                     + (i + 1)
                     + " to "
                     + methodName
                     + "(): Expected Vector"
                     + size
                     + " or Number, recieved "
                     + args[i].getClass().getSimpleName()
                     + " ("
                     + args[i]
                     + ")"
               );
            }
            ret.add(switch (size) {
               case 2 -> FiguraVec2.of(defaultValues[0], defaultValues[1]);
               case 3 -> FiguraVec3.of(defaultValues[0], defaultValues[1], defaultValues[2]);
               case 4 -> FiguraVec4.of(defaultValues[0], defaultValues[1], defaultValues[2], defaultValues[3]);
               default -> throw new IllegalArgumentException("Illegal vector size: " + size);
            });
            i++;
         } else {
            double[] vec = new double[size];

            for (int o = 0; o < size; o++) {
               if (args[i + o] instanceof Number n) {
                  vec[o] = n.doubleValue();
               } else {
                  if (args[i + o] != null) {
                     throw new LuaError(
                        "Illegal argument at position "
                           + (i + o + 1)
                           + " to "
                           + methodName
                           + "(): Expected Number, recieved "
                           + args[i + o].getClass().getSimpleName()
                           + " ("
                           + args[i + o]
                           + ")"
                     );
                  }

                  vec[o] = defaultValues[o];
               }
            }
            ret.add(switch (size) {
               case 2 -> FiguraVec2.of(vec[0], vec[1]);
               case 3 -> FiguraVec3.of(vec[0], vec[1], vec[2]);
               case 4 -> FiguraVec4.of(vec[0], vec[1], vec[2], vec[3]);
               default -> throw new IllegalArgumentException("Illegal vector size: " + size);
            });
            i += size;
         }
      }

      for (int ox = i; ox < args.length; ox++) {
         if (args[ox] != null && ox - i < expectedReturns.length && !expectedReturns[ox - i].isAssignableFrom(args[ox].getClass())) {
            throw new LuaError(
               "Illegal argument at position "
                  + (ox + 1)
                  + " to "
                  + methodName
                  + "(): Expected "
                  + expectedReturns[ox - i].getSimpleName()
                  + ", recieved "
                  + args[ox].getClass().getSimpleName()
                  + " ("
                  + args[ox]
                  + ")"
            );
         }

         ret.add(args[ox]);
      }

      return ret.toArray();
   }

   public static Object[] parseVec(String methodName, int[] vectorSizes, Class<?>[] expectedReturns, Object... args) {
      return parseVec(methodName, vectorSizes, new double[]{0.0, 0.0, 0.0, 0.0}, expectedReturns, args);
   }

   public static FiguraVec2 parseVec2(String methodName, Object x, Number y) {
      return parseVec2(methodName, x, y, 0.0, 0.0);
   }

   public static FiguraVec2 parseVec2(String methodName, Object x, Number y, double defaultX, double defaultY) {
      if (x instanceof FiguraVec2 vec) {
         return vec.copy();
      } else {
         if (x != null && !(x instanceof Number)) {
            throw new LuaError("Illegal argument to " + methodName + "(): " + x.getClass().getSimpleName());
         }

         if (x == null) {
            x = defaultX;
         }

         if (y == null) {
            y = defaultY;
         }

         return FiguraVec2.of(((Number)x).doubleValue(), y.doubleValue());
      }
   }

   public static FiguraVec3 parseVec3(String methodName, Object x, Number y, Number z) {
      return parseVec3(methodName, x, y, z, 0.0, 0.0, 0.0);
   }

   public static FiguraVec3 parseVec3(String methodName, Object x, Number y, Number z, double defaultX, double defaultY, double defaultZ) {
      if (x instanceof FiguraVec3 vec) {
         return vec.copy();
      } else {
         if (x != null && !(x instanceof Number)) {
            throw new LuaError("Illegal argument to " + methodName + "(): " + x.getClass().getSimpleName());
         }

         if (x == null) {
            x = defaultX;
         }

         if (y == null) {
            y = defaultY;
         }

         if (z == null) {
            z = defaultZ;
         }

         return FiguraVec3.of(((Number)x).doubleValue(), y.doubleValue(), z.doubleValue());
      }
   }

   public static FiguraVec3 parseOneArgVec(String methodName, Object x, Number y, Number z, double defaultArg) {
      double var10000;
      if (x instanceof Number n) {
         var10000 = n.doubleValue();
      } else {
         var10000 = defaultArg;
      }

      return parseVec3(methodName, x, y, z, var10000, var10000, var10000);
   }

   public static FiguraVec3 nullableVec3(String methodName, Object x, Number y, Number z) {
      return x == null ? null : parseVec3(methodName, x, y, z);
   }

   public static Pair<FiguraVec3, FiguraVec3> parse2Vec3(String methodName, Object x, Object y, Number z, Object w, Number t, Number h, int xIndex) {
      FiguraVec3 a;
      FiguraVec3 b;
      if (x instanceof FiguraVec3 vec1) {
         a = vec1.copy();
         if (y instanceof FiguraVec3 vec2) {
            b = vec2.copy();
         } else {
            if (y != null && !(y instanceof Number)) {
               throw new LuaError("Illegal argument at position " + xIndex + "1 to " + methodName + "(): " + y);
            }

            if (w != null && !(w instanceof Number)) {
               throw new LuaError("Illegal argument at position" + xIndex + "3to " + methodName + "(): " + w);
            }

            b = parseVec3(methodName, y, z, (Number)w);
         }
      } else {
         if ((!(x instanceof Number) || y != null) && !(y instanceof Number)) {
            throw new LuaError("Illegal argument at position " + xIndex + " to " + methodName + "(): " + x);
         }

         a = parseVec3(methodName, x, (Number)y, z);
         if (w instanceof FiguraVec3 vec1x) {
            b = vec1x.copy();
         } else {
            if (w != null && !(w instanceof Number)) {
               throw new LuaError("Illegal argument at position " + xIndex + "3 to " + methodName + "(): " + w);
            }

            b = parseVec3(methodName, w, t, h);
         }
      }

      return Pair.of(a, b);
   }

   public static Pair<FiguraVec3, Object[]> parseVec3(String methodName, Class<?>[] expectedReturns, Object... args) {
      Object[] parsed = parseVec(methodName, new int[]{3}, expectedReturns, args);
      return Pair.of((FiguraVec3)parsed[0], Arrays.copyOfRange(parsed, 1, parsed.length));
   }

   public static Pair<Pair<FiguraVec3, FiguraVec3>, Object[]> parse2Vec3(String methodName, Class<?>[] expectedReturns, Object... args) {
      Object[] parsed = parseVec(methodName, new int[]{3, 3}, expectedReturns, args);
      return Pair.of(Pair.of((FiguraVec3)parsed[0], (FiguraVec3)parsed[1]), Arrays.copyOfRange(parsed, 2, parsed.length));
   }

   public static FiguraVec4 parseVec4(
      String methodName, Object x, Number y, Number z, Number w, double defaultX, double defaultY, double defaultZ, double defaultW
   ) {
      if (x instanceof FiguraVec3 vec) {
         return FiguraVec4.of(vec.x, vec.y, vec.z, defaultW);
      } else if (x instanceof FiguraVec4 vec) {
         return vec.copy();
      } else {
         if (x != null && !(x instanceof Number)) {
            throw new LuaError("Illegal argument to " + methodName + "(): " + x.getClass().getSimpleName());
         }

         if (x == null) {
            x = defaultX;
         }

         if (y == null) {
            y = defaultY;
         }

         if (z == null) {
            z = defaultZ;
         }

         if (w == null) {
            w = defaultW;
         }

         return FiguraVec4.of(((Number)x).doubleValue(), y.doubleValue(), z.doubleValue(), w.doubleValue());
      }
   }

   public static ItemStackAPI parseItemStackMap(String methodName, Object item) {
      if (item == null) {
         return new ItemStackAPI(ItemStack.EMPTY);
      } else if (item instanceof ItemStackAPI wrapper) {
         return wrapper.copy();
      } else if (item instanceof String string) {
         try {
            Level level = WorldAPI.getCurrentWorld();
            boolean oldLogic = string.contains("{") && string.contains("[")
               ? string.indexOf("{") < string.indexOf("[") && !string.contains("minecraft:attribute_modifiers")
               : string.contains("{");
            if (!oldLogic) {
               return new ItemStackAPI(
                  ItemArgument.item(CommandBuildContext.simple(level.registryAccess(), level.enabledFeatures()))
                     .parse(new StringReader(string))
                     .createItemStack(1)
               );
            }

            String tagStr = string.substring(string.indexOf("{"));
            CompoundTag nbtItem = TagParser.parseCompoundFully(tagStr);
            String itemId = string.substring(0, string.indexOf(123));
            ItemStack stack = ItemArgument.item(CommandBuildContext.simple(level.registryAccess(), level.enabledFeatures()))
               .parse(new StringReader(itemId))
               .createItemStack(1);
            LuaTable table = new LuaTable();

            for (String key : nbtItem.keySet()) {
               table.set(key, NbtToLua.convert(nbtItem.get(key)));
            }

            CompoundTag itemTag = NbtToLua.convertToNbt(stack.getComponents());

            for (String key : itemTag.keySet()) {
               table.set(key, NbtToLua.convert(itemTag.get(key)));
            }

            return new ItemStackAPI(stack, new ReadOnlyLuaTable(table));
         } catch (Exception var13) {
            throw new LuaError("Could not parse item stack from string: " + string);
         }
      } else {
         throw new LuaError("Illegal argument to " + methodName + "(): " + item);
      }
   }

   public static void addLegacyNbtNames(LuaTable source, LuaTable dest) {
      if (!source.get("minecraft:damage").equals(LuaValue.NIL)) {
         dest.set("Damage", source.get("minecraft:damage"));
      }

      if (!source.get("minecraft:repair_cost").equals(LuaValue.NIL)) {
         dest.set("RepairCost", source.get("minecraft:repair_cost"));
      }

      if (!source.get("minecraft:custom_model_data").equals(LuaValue.NIL)) {
         dest.set("CustomModelData", source.get("minecraft:custom_model_data"));
      }

      if (!source.get("minecraft:block_state").equals(LuaValue.NIL)) {
         dest.set("BlockStateTag", source.get("minecraft:block_state"));
      }

      if (!source.get("minecraft:entity_data").equals(LuaValue.NIL)) {
         dest.set("EntityTag", source.get("minecraft:entity_data"));
      }

      if (!source.get("minecraft:block_entity_data").equals(LuaValue.NIL)) {
         dest.set("BlockEntityTag", source.get("minecraft:block_entity_data"));
      }

      if (!source.get("minecraft:enchantments").equals(LuaValue.NIL)) {
         dest.set("Enchantments", source.get("minecraft:enchantments"));
      }

      if (!source.get("minecraft:custom_name").equals(LuaValue.NIL)) {
         LuaTable tab = new LuaTable();
         if (!dest.get("display").equals(LuaValue.NIL)) {
            tab = (LuaTable)dest.get("display");
         }

         tab.set("Name", source.get("minecraft:custom_name"));
         dest.set("display", tab);
      }

      if (!source.get("minecraft:lore").equals(LuaValue.NIL)) {
         LuaTable tab = new LuaTable();
         if (!dest.get("display").equals(LuaValue.NIL)) {
            tab = (LuaTable)dest.get("display");
         }

         tab.set("Lore", source.get("minecraft:lore"));
         dest.set("display", tab);
      }

      if (!source.get("minecraft:dyed_color").equals(LuaValue.NIL) && !source.get("minecraft:dyed_color").get("rgb").equals(LuaValue.NIL)) {
         LuaTable tab = new LuaTable();
         if (!dest.get("display").equals(LuaValue.NIL)) {
            tab = (LuaTable)dest.get("display");
         }

         tab.set("color", source.get("minecraft:dyed_color").get("rgb"));
         dest.set("display", tab);
      }

      if (!source.get("minecraft:map_color").equals(LuaValue.NIL)) {
         LuaTable tab = new LuaTable();
         if (!dest.get("display").equals(LuaValue.NIL)) {
            tab = (LuaTable)dest.get("display");
         }

         tab.set("MapColor", source.get("minecraft:map_color"));
         dest.set("display", tab);
      }

      if (!source.get("minecraft:stored_enchantments").equals(LuaValue.NIL)) {
         dest.set("StoredEnchantments", source.get("minecraft:stored_enchantments"));
      }

      if (!source.get("minecraft:trim").equals(LuaValue.NIL)) {
         dest.set("Trim", source.get("minecraft:trim"));
      }

      if (!source.get("minecraft:charged_projectiles").equals(LuaValue.NIL)) {
         dest.set("ChargedProjectiles", source.get("minecraft:charged_projectiles"));
      }

      if (!source.get("minecraft:bundle_contents").equals(LuaValue.NIL)) {
         dest.set("Items", source.get("minecraft:bundle_contents"));
      }

      if (!source.get("minecraft:map_id").equals(LuaValue.NIL)) {
         dest.set("Map", source.get("minecraft:map_id"));
      }

      if (!source.get("minecraft:suspicious_stew_effects").equals(LuaValue.NIL)) {
         dest.set("effects", source.get("minecraft:suspicious_stew_effects"));
      }

      if (!source.get("minecraft:debug_stick_state").equals(LuaValue.NIL)) {
         dest.set("DebugProperty", source.get("minecraft:debug_stick_state"));
      }

      if (!source.get("minecraft:bucket_entity_data").equals(LuaValue.NIL)) {
         for (LuaValue key : ((LuaTable)source.get("minecraft:bucket_entity_data")).keys()) {
            dest.set(key, source.get("minecraft:bucket_entity_data").get(key));
         }
      }

      if (!source.get("minecraft:instrument").equals(LuaValue.NIL)) {
         dest.set("instrument", source.get("minecraft:instrument"));
      }

      if (!source.get("minecraft:recipes").equals(LuaValue.NIL)) {
         dest.set("recipes", source.get("minecraft:recipes"));
      }

      if (!source.get("minecraft:profile").equals(LuaValue.NIL)) {
         LuaTable tab = new LuaTable();
         if (!source.get("minecraft:profile").get("id").equals(LuaValue.NIL)) {
            tab.set("Id", source.get("minecraft:profile").get("id"));
         }

         if (!source.get("minecraft:profile").get("name").equals(LuaValue.NIL)) {
            tab.set("Name", source.get("minecraft:profile").get("name"));
         }

         if (!source.get("minecraft:profile").get("properties").equals(LuaValue.NIL)) {
            LuaTable properties = (LuaTable)source.get("minecraft:profile").get("properties");
            LuaTable property = new LuaTable();
            LuaTable textures = new LuaTable();

            for (LuaValue key : properties.keys()) {
               LuaTable current = (LuaTable)properties.get(key);
               LuaTable texture = new LuaTable();
               if (!current.get("value").equals(LuaValue.NIL)) {
                  texture.set("Value", current.get("value"));
               }

               if (!current.get("signature").equals(LuaValue.NIL)) {
                  texture.set("Signature", current.get("signature"));
               }

               if (!current.get("name").equals(LuaValue.NIL)) {
                  texture.set("Name", current.get("name"));
               }

               textures.set(key, texture);
            }

            property.set("textures", textures);
            tab.set("Properties", property);
         }

         dest.set("SkullOwner", tab);
      }
   }

   public static ItemStack parseItemStack(String methodName, Object item) {
      return parseItemStackMap(methodName, item).itemStack;
   }

   public static BlockState parseBlockState(String methodName, Object block) {
      if (block == null) {
         return Blocks.AIR.defaultBlockState();
      } else if (block instanceof BlockStateAPI wrapper) {
         return wrapper.blockState;
      } else if (block instanceof String string) {
         try {
            Level level = WorldAPI.getCurrentWorld();
            return BlockStateArgument.block(CommandBuildContext.simple(level.registryAccess(), level.enabledFeatures()))
               .parse(new StringReader(string))
               .getState();
         } catch (Exception var4) {
            throw new LuaError("Could not parse block state from string: " + string);
         }
      } else {
         throw new LuaError("Illegal argument to " + methodName + "(): " + block);
      }
   }

   public static Identifier parsePath(String path) {
      DataResult<Identifier> res = Identifier.read(path);
      return (Identifier)res.getOrThrow(s -> {
         throw new LuaError(s);
      });
   }

   public static Object[] parseBlockHitResult(HitResult hitResult) {
      if (hitResult instanceof BlockHitResult blockHit) {
         BlockPos pos = blockHit.getBlockPos();
         return new Object[]{
            new BlockStateAPI(WorldAPI.getCurrentWorld().getBlockState(pos), pos),
            FiguraVec3.fromVec3(blockHit.getLocation()),
            blockHit.getDirection().getSerializedName()
         };
      } else {
         return null;
      }
   }

   public static String getItemStackString(ItemStack stack) {
      StringBuilder builder = new StringBuilder();
      DynamicOps<Tag> dynamicOps = WorldAPI.getCurrentWorld().registryAccess().createSerializationContext(NbtOps.INSTANCE);
      DataComponentMap map = stack.getComponents();
      Iterator<TypedDataComponent<?>> iterator = map.iterator();

      while (iterator.hasNext()) {
         TypedDataComponent<?> typedDataComponent = iterator.next();
         Optional<Tag> optional = typedDataComponent.encodeValue(dynamicOps).result();
         Identifier resourceLocation = BuiltInRegistries.DATA_COMPONENT_TYPE.getKey(typedDataComponent.type());
         if ((
               typedDataComponent.type() != DataComponents.ITEM_NAME
                  || !optional.isPresent()
                  || !optional.get().asString().orElseGet(() -> optional.get().toString()).contains("translate")
            )
            && optional.isPresent()
            && resourceLocation != null) {
            builder.append(resourceLocation).append("=");
            String op = optional.get().asString().orElseGet(() -> optional.get().toString());
            Identifier flag = Identifier.tryParse(op);
            if (optional.get().getType() == StringTag.TYPE && flag != null) {
               builder.append("\"").append(op).append("\"");
            } else {
               builder.append(op);
            }

            if (iterator.hasNext()) {
               builder.append(",");
            }
         }
      }

      return builder.isEmpty() ? "" : "[" + builder + "]";
   }

   public static int parseSlot(Object slot, Inventory inventory) {
      if (slot instanceof String s) {
         try {
            return SlotArgument.slot().parse(new StringReader(s));
         } catch (Exception var5) {
            throw new LuaError("Unable to get slot \"" + slot + "\"");
         }
      } else if (!(slot instanceof Integer i)) {
         throw new LuaError("Invalid type for getSlot: " + slot.getClass().getSimpleName());
      } else {
         return i == -1 && inventory != null ? inventory.getFreeSlot() : i;
      }
   }

   public static JsonElement asJsonValue(LuaValue value) {
      if (value.isnil()) {
         return JsonNull.INSTANCE;
      } else if (value.isboolean()) {
         return new JsonPrimitive(value.checkboolean());
      } else if (value instanceof LuaString s) {
         return new JsonPrimitive(s.checkjstring());
      } else {
         if (value.isint()) {
            return new JsonPrimitive(value.checkint());
         }

         if (value.isnumber()) {
            return new JsonPrimitive(value.checkdouble());
         }

         if (!value.istable()) {
            return value.isuserdata() && value.checkuserdata() instanceof FiguraJsonSerializer.JsonValue val ? val.getElement() : null;
         }

         LuaTable table = value.checktable();
         if (checkTableArray(table) && table.length() > 0) {
            JsonArray arr = new JsonArray();
            LuaValue[] keys = table.keys();
            int arrayLength = keys[keys.length - 1].checkint();

            for (int i = 1; i <= arrayLength; i++) {
               arr.add(asJsonValue(table.get(i)));
            }

            return arr;
         } else {
            JsonObject object = new JsonObject();

            for (LuaValue key : table.keys()) {
               object.add(key.tojstring(), asJsonValue(table.get(key)));
            }

            return object;
         }
      }
   }

   public static boolean checkTableArray(LuaTable table) {
      for (LuaValue key : table.keys()) {
         if (!key.isnumber()) {
            return false;
         }
      }

      return true;
   }
}
