package dev.lopyluna.feature_fill.network.packet;

import dev.lopyluna.feature_fill.FeatureFill;
import dev.lopyluna.feature_fill.client.CameraShakingHandler;
import dev.lopyluna.feature_fill.content.CameraShakeInstance;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jetbrains.annotations.NotNull;

public record CameraShakeS2C(int selector, CameraShakeInstance instance) implements CustomPacketPayload {
    public static final Type<CameraShakeS2C> TYPE = new Type<>(FeatureFill.loc("camera_shake"));
    public static final StreamCodec<RegistryFriendlyByteBuf, CameraShakeS2C> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, CameraShakeS2C::selector,
            CameraShakeInstance.STREAM_CODEC, CameraShakeS2C::instance,
            CameraShakeS2C::new
    );
    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
    public static void handle(CameraShakeS2C packet, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
           switch (packet.selector()) {
               case 0 -> CameraShakingHandler.cameraShakeInstances.addLast(packet.instance());
               case 1 -> {
                   CameraShakingHandler.cameraShakeInstances.removeFirst();
                   CameraShakingHandler.shakeDuration = 0;
               }
               case 2 -> CameraShakingHandler.cameraShakeInstances.removeLast();
               case 3 -> {
                   CameraShakingHandler.cameraShakeInstances.clear();
                   CameraShakingHandler.shakeDuration = 0;
               }
           }
        });
    }
}
