package dev.lopyluna.feature_fill.mixins.blocks;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.TripWireHookBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TripWireHookBlock.class)
public class TripWireHookBlockMixin {

    @Inject(method = "updateShape", at = @At(value = "RETURN"), cancellable = true)
    protected void updateShape(BlockState state, LevelReader level, ScheduledTickAccess scheduledTickAccess, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random, CallbackInfoReturnable<BlockState> cir) {
        var returnValue = cir.getReturnValue();
        if (returnValue != null && returnValue.hasProperty(BlockStateProperties.WATERLOGGED)) cir.setReturnValue(returnValue.setValue(BlockStateProperties.WATERLOGGED, level.getFluidState(pos).getType() == Fluids.WATER));
    }

    @WrapOperation(method = "calculateState", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z"))
    private static boolean calculateState(Level instance, BlockPos pos, BlockState newState, int flags, Operation<Boolean> original) {
        if (newState.hasProperty(BlockStateProperties.WATERLOGGED)) return original.call(instance, pos, newState.setValue(BlockStateProperties.WATERLOGGED, instance.getFluidState(pos).getType() == Fluids.WATER), flags);
        return original.call(instance, pos, newState, flags);
    }
}
