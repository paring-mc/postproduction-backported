package moe.paring.createlogisticsbackport.mixin;

import com.simibubi.create.foundation.ponder.element.ParrotElement;
import net.minecraft.world.entity.animal.Parrot;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ParrotElement.class)
public interface ParrotElementAccessor {

    @Accessor("location")
    Vec3 getLocation();

    @Accessor("entity")
    Parrot getEntity();

    @Accessor("pose")
    ParrotElement.ParrotPose getPose();

}