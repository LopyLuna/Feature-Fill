package dev.lopyluna.feature_fill.mixins.blocks;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PistonBaseBlock.class)
public class PistonBaseBlockMixin {

    @WrapOperation(method = "triggerEvent", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z"))
    public boolean setPlacedBySetBlock(Level instance, BlockPos pos, BlockState newState, int flags, Operation<Boolean> original) {
        if (newState.hasProperty(BlockStateProperties.WATERLOGGED)) return original.call(instance, pos, newState.setValue(BlockStateProperties.WATERLOGGED, instance.getFluidState(pos).getType() == Fluids.WATER), flags);
        return original.call(instance, pos, newState, flags);
    }

    @WrapOperation(method = "triggerEvent", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/piston/MovingPistonBlock;newMovingBlockEntity(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/Direction;ZZ)Lnet/minecraft/world/level/block/entity/BlockEntity;"))
    public BlockEntity setPlacedByNewMovingBlockEntity(BlockPos pos, BlockState blockState, BlockState movedState, Direction direction, boolean extending, boolean isSourcePiston, Operation<BlockEntity> original, @Local(argsOnly = true) Level level) {
        if (movedState.hasProperty(BlockStateProperties.WATERLOGGED)) return original.call(pos, blockState, movedState.setValue(BlockStateProperties.WATERLOGGED, level.getFluidState(pos).getType() == Fluids.WATER), direction, extending, isSourcePiston);
        return original.call(pos, blockState, movedState, direction, extending, isSourcePiston);
    }
}
