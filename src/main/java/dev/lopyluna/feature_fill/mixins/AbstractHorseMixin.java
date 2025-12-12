package dev.lopyluna.feature_fill.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractHorse.class)
public abstract class AbstractHorseMixin extends Animal {
    protected AbstractHorseMixin(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @SuppressWarnings("deprecation")
    @Inject(method = "tickRidden", at = @At(value = "TAIL"))
    protected void tickRidden(Player player, Vec3 travelVector, CallbackInfo ci) {
        if (this.isInWater() && this.getFluidHeight(FluidTags.WATER) > this.getFluidJumpThreshold()) {
            this.setDeltaMovement(getDeltaMovement().add(0, 0.08, 0));
        }
    }

    @ModifyExpressionValue(method = "createBaseHorseAttributes", at = @At(value = "CONSTANT", args = "doubleValue=1.0"))
    private static double modifyStepHeight(double original) {
        return 1.2;
    }
}
