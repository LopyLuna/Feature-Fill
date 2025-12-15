package dev.lopyluna.feature_fill.mixins;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = {
        BaseTorchBlock.class,
        WallTorchBlock.class,
        SnowLayerBlock.class,
        MushroomBlock.class,
        RedStoneWireBlock.class,
        VegetationBlock.class,
        LeafLitterBlock.class,
        SugarCaneBlock.class,
        GrowingPlantBlock.class
})
public abstract class CanSurviveFix extends Block {
    public CanSurviveFix(Properties properties) {
        super(properties);
    }

    @Inject(method = "canSurvive(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;)Z", at = @At(value = "RETURN"), cancellable = true)
    protected void canSurvive(BlockState state, LevelReader reader, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (this instanceof EmptyPlacementBlocks && !state.hasProperty(BlockStateProperties.WATERLOGGED) && getFluidState(state).getType() != Fluids.WATER) cir.setReturnValue(cir.getReturnValue() && reader.getFluidState(pos).getType() == Fluids.EMPTY);
    }
}
