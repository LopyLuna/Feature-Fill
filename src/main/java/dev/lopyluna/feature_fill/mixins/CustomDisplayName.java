package dev.lopyluna.feature_fill.mixins;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Player.class)
public abstract class CustomDisplayName extends LivingEntity {
    protected CustomDisplayName(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "getDisplayName()Lnet/minecraft/network/chat/Component;", at = @At(value = "HEAD"), cancellable = true)
    public void customDisplayName(CallbackInfoReturnable<Component> cir) {
        if (hasCustomName()) cir.setReturnValue(getCustomName());
    }
}
