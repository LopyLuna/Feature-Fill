package dev.lopyluna.feature_fill.mixins.blocks;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FlowerPotBlock.class)
public class FlowerPotBlockMixin {

    @WrapOperation(method = "useItemOn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z"))
    protected boolean useItemOn(Level instance, BlockPos pos, BlockState newState, int flags, Operation<Boolean> original) {
        if (newState.hasProperty(BlockStateProperties.WATERLOGGED)) return original.call(instance, pos, newState.setValue(BlockStateProperties.WATERLOGGED, instance.getFluidState(pos).getType() == Fluids.WATER), flags);
        return original.call(instance, pos, newState, flags);
    }

    @WrapOperation(method = "useWithoutItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z"))
    protected boolean useWithoutItem(Level instance, BlockPos pos, BlockState newState, int flags, Operation<Boolean> original) {
        if (newState.hasProperty(BlockStateProperties.WATERLOGGED)) return original.call(instance, pos, newState.setValue(BlockStateProperties.WATERLOGGED, instance.getFluidState(pos).getType() == Fluids.WATER), flags);
        return original.call(instance, pos, newState, flags);
    }
}
