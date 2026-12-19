package moe.paring.createlogisticsbackport.mixin;

import com.simibubi.create.foundation.ponder.PonderWorld;
import com.simibubi.create.foundation.ponder.element.ParrotElement.ParrotPose;
import net.minecraft.world.entity.animal.Parrot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ParrotPose.class)
public interface ParrotPoseInvoker {
    @Invoker("create")
    Parrot invokeCreate(PonderWorld world);
}
