package klodovka.daamky.base.figura.math.vector;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaFunction;
import org.luaj.vm2.LuaValue;
import klodovka.daamky.base.figura.lua.LuaNotNil;
import klodovka.daamky.base.figura.lua.LuaWhitelist;
import klodovka.daamky.base.figura.lua.docs.LuaFieldDoc;
import klodovka.daamky.base.figura.lua.docs.LuaMetamethodDoc;
import klodovka.daamky.base.figura.lua.docs.LuaMethodDoc;
import klodovka.daamky.base.figura.lua.docs.LuaMethodOverload;
import klodovka.daamky.base.figura.lua.docs.LuaTypeDoc;
import klodovka.daamky.base.figura.math.matrix.FiguraMat3;
import klodovka.daamky.base.figura.utils.LuaUtils;
import klodovka.daamky.base.figura.utils.MathUtils;

@LuaWhitelist
@LuaTypeDoc(name = "Vector3", value = "vector3")
public class FiguraVec3 extends FiguraVector<FiguraVec3, FiguraMat3> {
   @LuaWhitelist
   @LuaFieldDoc("vector_n.x")
   public double x;
   @LuaWhitelist
   @LuaFieldDoc("vector_n.y")
   public double y;
   @LuaWhitelist
   @LuaFieldDoc("vector_n.z")
   public double z;

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(returnType = FiguraVec3.class), value = "vector_n.reset")
   public FiguraVec3 reset() {
      this.x = this.y = this.z = 0.0;
      return this;
   }

   public static FiguraVec3 of() {
      return new FiguraVec3();
   }

   public static FiguraVec3 of(double x, double y, double z) {
      return of().set(x, y, z);
   }

   public FiguraVec3 set(FiguraVec3 other) {
      return this.set(other.x, other.y, other.z);
   }

   public FiguraVec3 set(double x, double y, double z) {
      this.x = x;
      this.y = y;
      this.z = z;
      return this;
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = FiguraVec3.class, argumentNames = "vec"),
            @LuaMethodOverload(argumentTypes = {Double.class, Double.class, Double.class}, argumentNames = {"x", "y", "z"})
      },
      value = "vector_n.set"
   )
   public FiguraVec3 set(Object x, double y, double z) {
      return this.set(LuaUtils.parseVec3("set", x, y, z));
   }

   public FiguraVec3 add(FiguraVec3 other) {
      return this.add(other.x, other.y, other.z);
   }

   public FiguraVec3 add(double x, double y, double z) {
      this.x += x;
      this.y += y;
      this.z += z;
      return this;
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = FiguraVec3.class, argumentNames = "vec"),
            @LuaMethodOverload(argumentTypes = {Double.class, Double.class, Double.class}, argumentNames = {"x", "y", "z"})
      },
      value = "vector_n.add"
   )
   public FiguraVec3 add(Object x, double y, double z) {
      return this.add(LuaUtils.parseVec3("add", x, y, z));
   }

   public FiguraVec3 subtract(FiguraVec3 other) {
      return this.subtract(other.x, other.y, other.z);
   }

   public FiguraVec3 subtract(double x, double y, double z) {
      this.x -= x;
      this.y -= y;
      this.z -= z;
      return this;
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = FiguraVec3.class, argumentNames = "vec"),
            @LuaMethodOverload(argumentTypes = {Double.class, Double.class, Double.class}, argumentNames = {"x", "y", "z"})
      },
      value = "vector_n.sub"
   )
   public FiguraVec3 sub(Object x, double y, double z) {
      return this.subtract(LuaUtils.parseVec3("sub", x, y, z));
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(argumentTypes = Double.class, argumentNames = "factor", returnType = FiguraVec3.class),
      value = "vector_n.offset"
   )
   public FiguraVec3 offset(double factor) {
      this.x += factor;
      this.y += factor;
      this.z += factor;
      return this;
   }

   public FiguraVec3 multiply(FiguraVec3 other) {
      return this.multiply(other.x, other.y, other.z);
   }

   public FiguraVec3 multiply(double x, double y, double z) {
      this.x *= x;
      this.y *= y;
      this.z *= z;
      return this;
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = FiguraVec3.class, argumentNames = "vec"),
            @LuaMethodOverload(argumentTypes = {Double.class, Double.class, Double.class}, argumentNames = {"x", "y", "z"})
      },
      value = "vector_n.mul"
   )
   public FiguraVec3 mul(Object x, double y, double z) {
      return this.multiply(LuaUtils.parseVec3("mul", x, y, z));
   }

   public FiguraVec3 divide(FiguraVec3 other) {
      return this.divide(other.x, other.y, other.z);
   }

   public FiguraVec3 divide(double x, double y, double z) {
      this.x /= x;
      this.y /= y;
      this.z /= z;
      return this;
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = FiguraVec3.class, argumentNames = "vec"),
            @LuaMethodOverload(argumentTypes = {Double.class, Double.class, Double.class}, argumentNames = {"x", "y", "z"})
      },
      value = "vector_n.div"
   )
   public FiguraVec3 div(Object x, double y, double z) {
      return this.divide(LuaUtils.parseVec3("div", x, y, z));
   }

   public FiguraVec3 reduce(FiguraVec3 other) {
      return this.reduce(other.x, other.y, other.z);
   }

   public FiguraVec3 reduce(double x, double y, double z) {
      this.x = (this.x % x + x) % x;
      this.y = (this.y % y + y) % y;
      this.z = (this.z % z + z) % z;
      return this;
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = FiguraVec3.class, argumentNames = "vec"),
            @LuaMethodOverload(argumentTypes = {Double.class, Double.class, Double.class}, argumentNames = {"x", "y", "z"})
      },
      value = "vector_n.reduce"
   )
   public FiguraVec3 reduce(Object x, double y, double z) {
      return this.reduce(LuaUtils.parseVec3("reduce", x, y, z));
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(argumentTypes = Double.class, argumentNames = "factor", returnType = FiguraVec3.class),
      value = "vector_n.scale"
   )
   public FiguraVec3 scale(double factor) {
      this.x *= factor;
      this.y *= factor;
      this.z *= factor;
      return this;
   }

   @LuaWhitelist
   @LuaMethodDoc("vector_n.unpack")
   @Override
   public double[] unpack() {
      return new double[]{this.x, this.y, this.z};
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(argumentTypes = FiguraMat3.class, argumentNames = "mat", returnType = FiguraVec3.class),
      value = "vector_n.transform"
   )
   public FiguraVec3 transform(@LuaNotNil FiguraMat3 mat) {
      return this.set(
         mat.v11 * this.x + mat.v12 * this.y + mat.v13 * this.z,
         mat.v21 * this.x + mat.v22 * this.y + mat.v23 * this.z,
         mat.v31 * this.x + mat.v32 * this.y + mat.v33 * this.z
      );
   }

   @LuaWhitelist
   @LuaMethodDoc("vector_n.length_squared")
   @Override
   public double lengthSquared() {
      return this.x * this.x + this.y * this.y + this.z * this.z;
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(returnType = FiguraVec3.class), value = "vector_n.copy")
   public FiguraVec3 copy() {
      return of(this.x, this.y, this.z);
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = FiguraVec3.class, argumentNames = "vec"), value = "vector_n.dot")
   public double dot(@LuaNotNil FiguraVec3 other) {
      return this.x * other.x + this.y * other.y + this.z * other.z;
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(returnType = FiguraVec3.class), value = "vector_n.normalize")
   public FiguraVec3 normalize() {
      return (FiguraVec3)super.normalize();
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(returnType = FiguraVec3.class), value = "vector_n.normalized")
   public FiguraVec3 normalized() {
      return (FiguraVec3)super.normalized();
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(argumentTypes = {Double.class, Double.class}, argumentNames = {"minLength", "maxLength"}, returnType = FiguraVec3.class),
      value = "vector_n.clamp_length"
   )
   public FiguraVec3 clampLength(Double min, Double max) {
      return (FiguraVec3)super.clampLength(min, max);
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(argumentTypes = {Double.class, Double.class}, argumentNames = {"minLength", "maxLength"}, returnType = FiguraVec3.class),
      value = "vector_n.clamped"
   )
   public FiguraVec3 clamped(Double min, Double max) {
      return (FiguraVec3)super.clamped(min, max);
   }

   @LuaWhitelist
   @LuaMethodDoc("vector_n.length")
   @Override
   public double length() {
      return super.length();
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(returnType = FiguraVec3.class), value = "vector_n.to_rad")
   public FiguraVec3 toRad() {
      return (FiguraVec3)super.toRad();
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(returnType = FiguraVec3.class), value = "vector_n.to_deg")
   public FiguraVec3 toDeg() {
      return (FiguraVec3)super.toDeg();
   }

   @LuaWhitelist
   @LuaMethodDoc("vector_n.floor")
   public FiguraVec3 floor() {
      return of(Math.floor(this.x), Math.floor(this.y), Math.floor(this.z));
   }

   @LuaWhitelist
   @LuaMethodDoc("vector_n.ceil")
   public FiguraVec3 ceil() {
      return of(Math.ceil(this.x), Math.ceil(this.y), Math.ceil(this.z));
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = LuaFunction.class, argumentNames = "func"), value = "vector_n.apply_func")
   public FiguraVec3 applyFunc(@LuaNotNil LuaFunction function) {
      this.x = function.call(LuaValue.valueOf(this.x), LuaValue.valueOf(1)).todouble();
      this.y = function.call(LuaValue.valueOf(this.y), LuaValue.valueOf(2)).todouble();
      this.z = function.call(LuaValue.valueOf(this.z), LuaValue.valueOf(3)).todouble();
      return this;
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = {@LuaMethodOverload, @LuaMethodOverload(argumentTypes = Double.class, argumentNames = "value")}, value = "vector_n.augmented")
   public FiguraVec4 augmented(Double d) {
      return FiguraVec4.of(this.x, this.y, this.z, d == null ? 1.0 : d);
   }

   @Override
   public int size() {
      return 3;
   }

   @Override
   public double x() {
      return this.x;
   }

   @Override
   public double y() {
      return this.y;
   }

   @Override
   public double z() {
      return this.z;
   }

   @Override
   public double index(int i) {
      return switch (i) {
         case 0 -> this.x;
         case 1 -> this.y;
         case 2 -> this.z;
         default -> throw new IndexOutOfBoundsException(i);
      };
   }

   @Override
   public boolean equals(Object other) {
      return other instanceof FiguraVec3 vec && this.x == vec.x && this.y == vec.y && this.z == vec.z;
   }

   @LuaWhitelist
   @Override
   public String toString() {
      return getString(this.x, this.y, this.z);
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = FiguraVec3.class, argumentNames = "other"), value = "vector3.cross")
   public FiguraVec3 cross(@LuaNotNil FiguraVec3 other) {
      double nx = this.y * other.z - this.z * other.y;
      double ny = this.z * other.x - this.x * other.z;
      double nz = this.x * other.y - this.y * other.x;
      this.set(nx, ny, nz);
      return this;
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = FiguraVec3.class, argumentNames = "other"), value = "vector3.crossed")
   public FiguraVec3 crossed(@LuaNotNil FiguraVec3 other) {
      return this.copy().cross(other);
   }

   public BlockPos asBlockPos() {
      return new BlockPos((int)Math.floor(this.x), (int)Math.floor(this.y), (int)Math.floor(this.z));
   }

   public static FiguraVec3 fromBlockPos(BlockPos pos) {
      return of(pos.getX(), pos.getY(), pos.getZ());
   }

   public Vec3 asVec3() {
      return new Vec3(this.x, this.y, this.z);
   }

   public static FiguraVec3 fromVec3(Vec3 vec) {
      return of(vec.x, vec.y, vec.z);
   }

   public Vector3f asVec3f() {
      return new Vector3f((float)this.x, (float)this.y, (float)this.z);
   }

   public static FiguraVec3 fromVec3f(Vector3f vec) {
      return of(vec.x(), vec.y(), vec.z());
   }

   public boolean notNaN() {
      return !Double.isNaN(this.x) && !Double.isNaN(this.y) && !Double.isNaN(this.z);
   }

   @LuaWhitelist
   @LuaMetamethodDoc(
      overloads = {
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, FiguraVec3.class, FiguraVec3.class}),
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, FiguraVec3.class, Double.class}),
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, Double.class, FiguraVec3.class})
      }
   )
   public static FiguraVec3 __add(@LuaNotNil Object a, @LuaNotNil Object b) {
      if (a instanceof FiguraVec3 vec) {
         if (b instanceof FiguraVec3 vec2) {
            return vec.plus(vec2);
         }

         if (b instanceof Number d) {
            return vec.offseted(d.doubleValue());
         }
      } else if (a instanceof Number d && b instanceof FiguraVec3 vec) {
         return vec.offseted(d.doubleValue());
      }

      String var10002 = a.getClass().getSimpleName();
      throw new LuaError("Invalid types to __add: " + var10002 + ", " + b.getClass().getSimpleName());
   }

   @LuaWhitelist
   @LuaMetamethodDoc(
      overloads = {
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, FiguraVec3.class, FiguraVec3.class}),
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, FiguraVec3.class, Double.class}),
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, Double.class, FiguraVec3.class})
      }
   )
   public static FiguraVec3 __sub(@LuaNotNil Object a, @LuaNotNil Object b) {
      if (a instanceof FiguraVec3 vec) {
         if (b instanceof FiguraVec3 vec2) {
            return vec.minus(vec2);
         }

         if (b instanceof Number d) {
            return vec.offseted(-d.doubleValue());
         }
      } else if (a instanceof Number d && b instanceof FiguraVec3 vec) {
         return vec.scaled(-1.0).offset(d.doubleValue());
      }

      String var10002 = a.getClass().getSimpleName();
      throw new LuaError("Invalid types to __sub: " + var10002 + ", " + b.getClass().getSimpleName());
   }

   @LuaWhitelist
   @LuaMetamethodDoc(
      overloads = {
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, FiguraVec3.class, FiguraVec3.class}),
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, FiguraVec3.class, Double.class}),
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, FiguraVec3.class, FiguraMat3.class}),
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, Double.class, FiguraVec3.class})
      }
   )
   public static FiguraVec3 __mul(@LuaNotNil Object a, @LuaNotNil Object b) {
      if (a instanceof FiguraVec3 vec) {
         if (b instanceof FiguraVec3 vec2) {
            return vec.times(vec2);
         }

         if (b instanceof Number d) {
            return vec.scaled(d.doubleValue());
         }

         if (b instanceof FiguraMat3 mat) {
            return vec.copy().transform(mat);
         }
      } else if (a instanceof Number d && b instanceof FiguraVec3 vec) {
         return vec.scaled(d.doubleValue());
      }

      String var10002 = a.getClass().getSimpleName();
      throw new LuaError("Invalid types to __mul: " + var10002 + ", " + b.getClass().getSimpleName());
   }

   @LuaWhitelist
   @LuaMetamethodDoc(
      overloads = {
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, FiguraVec3.class, FiguraVec3.class}),
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, FiguraVec3.class, Double.class})
      }
   )
   public static FiguraVec3 __div(@LuaNotNil Object lhs, @LuaNotNil Object rhs) {
      if (lhs instanceof FiguraVec3 lvec) {
         if (rhs instanceof FiguraVec3 rvec) {
            return lvec.dividedBy(rvec);
         }

         if (rhs instanceof Number n) {
            double d = n.doubleValue();
            if (d == 0.0) {
               throw new LuaError("Attempt to divide vector by 0");
            }

            return lvec.scaled(1.0 / d);
         }
      } else if (lhs instanceof Number n && rhs instanceof FiguraVec3 rvec) {
         double d = n.doubleValue();
         return of(d / rvec.x, d / rvec.y, d / rvec.z);
      }

      String var10002 = lhs.getClass().getSimpleName();
      throw new LuaError("Invalid types to __div: " + var10002 + ", " + rhs.getClass().getSimpleName());
   }

   @LuaWhitelist
   @LuaMetamethodDoc(
      overloads = {
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, FiguraVec3.class, FiguraVec3.class}),
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, FiguraVec3.class, Double.class})
      }
   )
   public FiguraVec3 __mod(@LuaNotNil Object rhs) {
      if (rhs instanceof Number n) {
         double d = n.doubleValue();
         if (d == 0.0) {
            throw new LuaError("Attempt to reduce vector by 0");
         }

         FiguraVec3 modulus = of(d, d, d);
         return this.mod(modulus);
      } else if (rhs instanceof FiguraVec3 vec) {
         return this.mod(vec);
      } else {
         String var10002 = this.getClass().getSimpleName();
         throw new LuaError("Invalid types to __mod: " + var10002 + ", " + rhs.getClass().getSimpleName());
      }
   }

   @LuaWhitelist
   @LuaMetamethodDoc(overloads = @LuaMetamethodDoc.LuaMetamethodOverload(types = {Boolean.class, FiguraVec3.class, FiguraVec3.class}))
   public boolean __eq(FiguraVec3 other) {
      return this.equals(other);
   }

   @LuaWhitelist
   @LuaMetamethodDoc(overloads = @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVec3.class, FiguraVec3.class}))
   public FiguraVec3 __unm() {
      return this.scaled(-1.0);
   }

   @LuaWhitelist
   @LuaMetamethodDoc(overloads = @LuaMetamethodDoc.LuaMetamethodOverload(types = {Integer.class, FiguraVec3.class}))
   public int __len() {
      return this.size();
   }

   @LuaWhitelist
   @LuaMetamethodDoc(overloads = @LuaMetamethodDoc.LuaMetamethodOverload(types = {Boolean.class, FiguraVec3.class, FiguraVec3.class}))
   public boolean __lt(@LuaNotNil FiguraVec3 r) {
      return this.x < r.x && this.y < r.y && this.z < r.z;
   }

   @LuaWhitelist
   @LuaMetamethodDoc(overloads = @LuaMetamethodDoc.LuaMetamethodOverload(types = {Boolean.class, FiguraVec3.class, FiguraVec3.class}))
   public boolean __le(@LuaNotNil FiguraVec3 r) {
      return this.x <= r.x && this.y <= r.y && this.z <= r.z;
   }

   @LuaWhitelist
   @LuaMetamethodDoc(overloads = @LuaMetamethodDoc.LuaMetamethodOverload(types = {String.class, FiguraVec3.class}))
   public String __tostring() {
      return this.toString();
   }

   @LuaWhitelist
   @LuaMetamethodDoc(
      overloads = {
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {Double.class, FiguraVec3.class, Integer.class}),
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {Double.class, FiguraVec3.class, String.class}),
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {FiguraVector.class, FiguraVec3.class, String.class}, comment = "vector_n.comments.swizzle")
      }
   )
   public Object __index(Object arg) {
      if (arg == null) {
         return null;
      }

      String str = arg.toString();
      int len = str.length();
      if (len == 1) {
         return switch (str.charAt(0)) {
            case '1', 'r', 'x' -> this.x;
            case '2', 'g', 'y' -> this.y;
            case '3', 'b', 'z' -> this.z;
            case '_' -> 0;
            default -> null;
         };
      } else {
         if (len > 4) {
            return null;
         }

         double[] vals = new double[len];
         boolean fail = false;

         for (int i = 0; i < len; i++) {
            vals[i] = switch (str.charAt(i)) {
               case '1', 'r', 'x' -> this.x;
               case '2', 'g', 'y' -> this.y;
               case '3', 'b', 'z' -> this.z;
               case '_' -> 0.0;
               default -> {
                  fail = true;
                  yield 0.0;
               }
            };
         }

         return fail ? null : MathUtils.sizedVector(vals);
      }
   }

   @LuaWhitelist
   @LuaMetamethodDoc(
      overloads = {
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {void.class, FiguraVec3.class, Integer.class, Double.class}),
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {void.class, FiguraVec3.class, String.class, Double.class}),
            @LuaMetamethodDoc.LuaMetamethodOverload(types = {void.class, FiguraVec3.class, String.class, FiguraVector.class})
      }
   )
   public void __newindex(@LuaNotNil String key, Object value) {
      int len = key.length();
      if (len == 1) {
         if (!(value instanceof Number n)) {
            throw new LuaError("Invalid call to __newindex - value assigned to key " + key + " must be number.");
         }

         double d = n.doubleValue();
         switch (key) {
            case "1":
            case "x":
            case "r":
               this.x = d;
               break;
            case "2":
            case "y":
            case "g":
               this.y = d;
               break;
            case "3":
            case "z":
            case "b":
               this.z = d;
            case "_":
               break;
            default:
               throw new LuaError("Invalid key to vector __newindex: " + key);
         }
      } else {
         if (!(value instanceof FiguraVector<?, ?> vecVal) || len != vecVal.size()) {
            throw new LuaError("Invalid call to __newindex - vector swizzles must be the same size.");
         }

         double[] vals = new double[]{vecVal.x(), vecVal.y(), vecVal.z(), vecVal.w()};

         for (int i = 0; i < len; i++) {
            switch (key.charAt(i)) {
               case '1':
               case 'r':
               case 'x':
                  this.x = vals[i];
                  break;
               case '2':
               case 'g':
               case 'y':
                  this.y = vals[i];
                  break;
               case '3':
               case 'b':
               case 'z':
                  this.z = vals[i];
               case '_':
                  break;
               default:
                  char var10002 = key.charAt(i);
                  throw new LuaError("Invalid key to __newindex: invalid swizzle character: " + var10002);
            }
         }
      }
   }
}
