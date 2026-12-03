package klodovka.daamky.utility.mixin.accessors;

import net.minecraft.core.component.PatchedDataComponentMap;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ItemStack.class})
public interface ItemStackAccessor {
   @Accessor("components")
   PatchedDataComponentMap getComponents();
}
