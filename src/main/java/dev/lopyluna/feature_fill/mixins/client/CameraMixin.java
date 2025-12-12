package dev.lopyluna.feature_fill.mixins.client;

import dev.lopyluna.feature_fill.client.CameraShakingHandler;
import net.minecraft.client.Camera;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraMixin {

    @Shadow protected abstract void move(float zoom, float dy, float dx);

    @Inject(method = "setup", at = @At(value = "HEAD"))
    public void setupPre(BlockGetter level, Entity entity, boolean detached, boolean thirdPersonReverse, float partialTick, CallbackInfo ci) {
        var offset = CameraShakingHandler.setupPre((Camera) (Object) this, level, entity, detached, thirdPersonReverse, partialTick);
        this.move((float) offset.x, (float) offset.y, (float) offset.z);
    }
    @Inject(method = "setup", at = @At(value = "TAIL"))
    public void setupPost(BlockGetter level, Entity entity, boolean detached, boolean thirdPersonReverse, float partialTick, CallbackInfo ci) {
        var offset = CameraShakingHandler.setupPost((Camera) (Object) this, level, entity, detached, thirdPersonReverse, partialTick);
        this.move((float) offset.x, (float) offset.y, (float) offset.z);
    }
}
