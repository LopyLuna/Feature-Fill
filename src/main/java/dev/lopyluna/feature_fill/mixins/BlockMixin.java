package dev.lopyluna.feature_fill.mixins;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public abstract class BlockMixin {
    @Shadow private BlockState defaultBlockState;

    @Inject(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;createBlockStateDefinition(Lnet/minecraft/world/level/block/state/StateDefinition$Builder;)V", shift = At.Shift.AFTER))
    private void initRegisterStateDefinition(BlockBehaviour.Properties properties, CallbackInfo ci, @Local StateDefinition.Builder<Block, BlockState> builder) {
        if (this instanceof WaterloggableBlocks) builder.add(BlockStateProperties.WATERLOGGED);
    }

    @Inject(method = "<init>", at = @At(value = "TAIL"))
    private void init(BlockBehaviour.Properties properties, CallbackInfo ci) {
        if (this instanceof WaterloggableBlocks && defaultBlockState.hasProperty(BlockStateProperties.WATERLOGGED))
            defaultBlockState = defaultBlockState.setValue(BlockStateProperties.WATERLOGGED, false);
    }

    @Inject(method = "defaultBlockState", at = @At(value = "TAIL"), cancellable = true)
    private void defaultBlockState(CallbackInfoReturnable<BlockState> cir) {
        if (this instanceof WaterloggableBlocks && defaultBlockState.hasProperty(BlockStateProperties.WATERLOGGED))
            cir.setReturnValue(defaultBlockState.setValue(BlockStateProperties.WATERLOGGED, false));
    }

    @Inject(method = "getStateForPlacement", at = @At(value = "RETURN"), cancellable = true)
    public void getStateForPlacement(BlockPlaceContext ctx, CallbackInfoReturnable<BlockState> cir) {
        var returnValue = cir.getReturnValue();
        if (this instanceof WaterloggableBlocks && returnValue != null && returnValue.hasProperty(BlockStateProperties.WATERLOGGED))
            cir.setReturnValue(returnValue.setValue(BlockStateProperties.WATERLOGGED, ctx.getLevel().getFluidState(ctx.getClickedPos()).getType() == Fluids.WATER));
    }
}
