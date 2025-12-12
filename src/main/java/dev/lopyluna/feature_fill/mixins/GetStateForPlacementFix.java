package dev.lopyluna.feature_fill.mixins;

import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = {
        //extended
        FaceAttachedHorizontalDirectionalBlock.class,
        //main
        SkullBlock.class,
        WallSkullBlock.class,
        TripWireBlock.class,
        TripWireHookBlock.class,
        TurtleEggBlock.class,
        VineBlock.class,
        PistonBaseBlock.class,
        DoorBlock.class,
        BedBlock.class,
        DiodeBlock.class,
        AnvilBlock.class,
        EndRodBlock.class,
        BellBlock.class,
        LecternBlock.class,
        EndPortalFrameBlock.class,
        FenceGateBlock.class,
        StonecutterBlock.class,
        HopperBlock.class,
        BannerBlock.class,
        WallBannerBlock.class,
        ShulkerBoxBlock.class,
        VaultBlock.class
})
public abstract class GetStateForPlacementFix {
    @Inject(method = "getStateForPlacement", at = @At(value = "RETURN"), cancellable = true)
    public void getStateForPlacement(BlockPlaceContext ctx, CallbackInfoReturnable<BlockState> cir) {
        var returnValue = cir.getReturnValue();
        if (this instanceof WaterloggableBlocks && returnValue != null && returnValue.hasProperty(BlockStateProperties.WATERLOGGED))
            cir.setReturnValue(returnValue.setValue(BlockStateProperties.WATERLOGGED, ctx.getLevel().getFluidState(ctx.getClickedPos()).getType() == Fluids.WATER));
    }
}
