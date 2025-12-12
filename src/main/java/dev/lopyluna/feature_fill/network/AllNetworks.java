package dev.lopyluna.feature_fill.network;

import dev.lopyluna.feature_fill.network.packet.CameraShakeS2C;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.HandlerThread;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

import static dev.lopyluna.feature_fill.FeatureFill.MOD_ID;

public class AllNetworks {
    public static void onRegisterPayloadHandlers(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(MOD_ID);
        registrar = registrar.executesOn(HandlerThread.NETWORK);

        registrar.playToClient(CameraShakeS2C.TYPE, CameraShakeS2C.CODEC, CameraShakeS2C::handle);
    }
}
