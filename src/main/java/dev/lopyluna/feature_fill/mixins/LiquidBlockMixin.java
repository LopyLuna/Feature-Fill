package dev.lopyluna.feature_fill.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.lopyluna.feature_fill.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LiquidBlock.class)
public abstract class LiquidBlockMixin {
    @Shadow @Final public FlowingFluid fluid;
    @Shadow protected abstract FluidState getFluidState(BlockState state);
    @Shadow @Final public static IntegerProperty LEVEL;

    @WrapOperation(method = "pickupBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/LevelAccessor;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z"))
    public boolean pickupBlock(LevelAccessor instance, BlockPos pos, BlockState airState, int i, Operation<Boolean> original, @Local(argsOnly = true) BlockState state) {
        if (state.hasProperty(LEVEL) && this.fluid.isSource(getFluidState(state)) && instance instanceof Level level && Utils.hasAtLeast2FluidsAndConvertToSource(level, pos, this.fluid)) return true;
        return original.call(instance, pos, airState, i);
    }
}
