package dev.lopyluna.feature_fill.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.lopyluna.feature_fill.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.BubbleColumnBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BubbleColumnBlock.class)
public class BubbleColumnBlockMixin {

    @WrapOperation(method = "pickupBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/LevelAccessor;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z"))
    public boolean pickupBlock(LevelAccessor instance, BlockPos pos, BlockState state, int i, Operation<Boolean> original) {
        if (instance instanceof Level level && Utils.hasAtLeast2FluidsAndConvertToSource(level, pos, Fluids.WATER)) return true;
        return original.call(instance, pos, state, i);
    }
}
