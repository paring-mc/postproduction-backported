package moe.paring.createlogisticsbackport.ponder;

import moe.paring.createlogisticsbackport.content.logistics.box.PackageEntity;
import moe.paring.createlogisticsbackport.content.logistics.packager.PackagerBlockEntity;
import moe.paring.createlogisticsbackport.content.logistics.packagerLink.WiFiParticle;
import com.simibubi.create.foundation.ponder.SceneBuilder;


import com.simibubi.create.foundation.ponder.ElementLink;
import com.simibubi.create.foundation.ponder.element.EntityElement;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public class PonderHilo {

    public static void packagerCreate(SceneBuilder scene, BlockPos pos, ItemStack box) {
        scene.world.modifyBlockEntity(pos, PackagerBlockEntity.class, be -> {
                    be.animationTicks = PackagerBlockEntity.CYCLE;
                    be.animationInward = false;
                    be.heldBox = box;
                });
    }

    public static void packagerUnpack(SceneBuilder scene, BlockPos pos, ItemStack box) {
        scene.world.modifyBlockEntity(pos, PackagerBlockEntity.class, be -> {
                    be.animationTicks = PackagerBlockEntity.CYCLE;
                    be.animationInward = true;
                    be.previouslyUnwrapped = box;
                });
    }

    public static void packagerClear(SceneBuilder scene, BlockPos pos) {
        scene.world.modifyBlockEntity(pos, PackagerBlockEntity.class, be -> be.heldBox = ItemStack.EMPTY);
    }

    public static ElementLink<EntityElement> packageHopsOffBelt(SceneBuilder scene, BlockPos beltPos,
                                                                Direction side, ItemStack box) {
        scene.world.removeItemsFromBelt(beltPos);
        return scene.world.createEntity(l -> {
                    PackageEntity packageEntity = new PackageEntity(l, beltPos.getX() + 0.5 + side.getStepX() * 0.675,
                            beltPos.getY() + 0.875, beltPos.getZ() + 0.5 + side.getStepZ() * 0.675);
                    packageEntity.setDeltaMovement(new Vec3(side.getStepX(), 1f, side.getStepZ()).scale(0.125f));
                    packageEntity.box = box;
                    return packageEntity;
                });
    }

    public static void linkEffect(SceneBuilder scene, BlockPos pos) {
        scene.world.flashDisplayLink(pos);
        scene.addInstruction(s -> {
            Vec3 vec3 = Vec3.atCenterOf(pos);
            s.getWorld()
                    .addParticle(new WiFiParticle.Data(), vec3.x, vec3.y, vec3.z, 1, 1, 1);
        });
    }

    public static void requesterEffect(SceneBuilder scene, BlockPos pos) {
        scene.addInstruction(s -> {
            Vec3 vec3 = Vec3.atCenterOf(pos);
            s.getWorld()
                    .addParticle(new WiFiParticle.Data(), vec3.x, vec3.y, vec3.z, 1, 1, 1);
        });
    }

}