package dev.lopyluna.feature_fill;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.material.Fluid;

public class Utils {
    public static boolean hasAtLeast2FluidsAndConvertToSource(Level level, BlockPos pos, Fluid fluid) {
        return hasAtLeast2Fluids(level, pos, fluid) && fluid.getFluidType().canConvertToSource(level.getFluidState(pos), level, pos);
    }

    public static boolean hasAtLeast2Fluids(LevelAccessor level, BlockPos pos, Fluid fluid) {
        int i = 0;
        for (var dir : Direction.values()) {
            if (dir == Direction.DOWN) continue;
            if (level.getFluidState(pos.relative(dir)).getType() == fluid) i++;
            if (i >= 2) return true;
        }
        return false;
    }
}
