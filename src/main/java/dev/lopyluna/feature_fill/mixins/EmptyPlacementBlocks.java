package dev.lopyluna.feature_fill.mixins;

import net.minecraft.world.level.block.*;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = {
        BaseTorchBlock.class,
        SnowLayerBlock.class,
        MushroomBlock.class,
        RedStoneWireBlock.class,
        VegetationBlock.class,
        SugarCaneBlock.class,
        TwistingVinesBlock.class,
        TwistingVinesPlantBlock.class,
        WeepingVinesBlock.class,
        WeepingVinesPlantBlock.class,
        CaveVinesBlock.class,
        CaveVinesPlantBlock.class
})
public interface EmptyPlacementBlocks {}
