package me.zipestudio.catsdontcare.mixin;

import me.zipestudio.catsdontcare.CatsDontCare;
import me.zipestudio.catsdontcare.CozySpotOccupancy;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//? if >=1.21.11 {
import net.minecraft.world.entity.animal.feline.Cat;
//?} else {
/*import net.minecraft.world.entity.animal.Cat;
*///?}

//? if >=26.3 {
import net.minecraft.world.entity.ai.goal.CatLieOnBlockGoal;
//?} else {
/*import net.minecraft.world.entity.ai.goal.CatLieOnBedGoal;
*///?}

//? if >=26.3 {
@Mixin(CatLieOnBlockGoal.class)
//?} else {
/*@Mixin(CatLieOnBedGoal.class)
*///?}
public class CatLieOnBedGoalMixin {

    @Shadow
    @Final
    private Cat cat;

    @Inject(method = "isValidTarget", at = @At("RETURN"), cancellable = true)
    private void cdc$allowCozySpots(LevelReader level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValue()) return;
        if (!level.getBlockState(pos).is(CatsDontCare.COZY_SPOTS)) return;
        if (!level.getBlockState(pos.above()).isAir()) return;
        if (CozySpotOccupancy.isTaken(this.cat, pos)) return;
        cir.setReturnValue(true);
    }

}