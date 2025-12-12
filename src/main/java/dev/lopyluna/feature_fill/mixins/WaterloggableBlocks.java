package dev.lopyluna.feature_fill.mixins;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.piston.MovingPistonBlock;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.world.level.block.piston.PistonHeadBlock;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = {
        BeaconBlock.class,
        FlowerPotBlock.class,
        SkullBlock.class, //gsfp
        WallSkullBlock.class, //gsfp
        TripWireBlock.class, //gsfp
        TripWireHookBlock.class, //gsfp
        TurtleEggBlock.class, //gsfp
        VineBlock.class, //gsfp
        MovingPistonBlock.class,
        PistonHeadBlock.class,
        PistonBaseBlock.class, //gsfp
        DragonEggBlock.class,
        DoorBlock.class, //gsfp
        BedBlock.class, //gsfp
        PressurePlateBlock.class,
        WeightedPressurePlateBlock.class,
        ButtonBlock.class, //gsfp extended
        DiodeBlock.class, //gsfp
        GrindstoneBlock.class, //gsfp extended
        AnvilBlock.class, //gsfp
        EndRodBlock.class, //gsfp
        LeverBlock.class, //gsfp extended
        BrewingStandBlock.class,
        BellBlock.class, //gsfp
        LecternBlock.class, //gsfp
        EndPortalBlock.class,
        EndPortalFrameBlock.class, //gsfp
        FenceGateBlock.class, //gsfp
        StonecutterBlock.class, //gsfp
        EnchantingTableBlock.class,
        DaylightDetectorBlock.class,
        HopperBlock.class, //gsfp
        BannerBlock.class, //gsfp
        WallBannerBlock.class, //gsfp
        ShulkerBoxBlock.class, //gsfp
        SnifferEggBlock.class,
        SpawnerBlock.class,
        TrialSpawnerBlock.class,
        VaultBlock.class //gsfp
})

public interface WaterloggableBlocks extends SimpleWaterloggedBlock { }
