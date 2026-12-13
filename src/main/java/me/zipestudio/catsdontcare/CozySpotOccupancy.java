package me.zipestudio.catsdontcare;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.phys.AABB;

import java.util.List;

//? if >=1.21.11 {
import net.minecraft.world.entity.animal.feline.Cat;
//?} else {
/*import net.minecraft.world.entity.animal.Cat;
*///?}

public final class CozySpotOccupancy {

    public static boolean isTaken(PathfinderMob self, BlockPos pos) {
        AABB block = new AABB(pos).expandTowards(0.0D, 1.0D, 0.0D);
        List<Cat> resting = self.level().getEntitiesOfClass(Cat.class, block,
                other -> other != self && (other.isLying() || other.isInSittingPose()));
        return !resting.isEmpty();
    }

}