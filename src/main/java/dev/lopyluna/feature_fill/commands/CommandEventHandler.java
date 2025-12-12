package dev.lopyluna.feature_fill.commands;

import dev.lopyluna.feature_fill.FeatureFill;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber(modid = FeatureFill.MOD_ID)
public class CommandEventHandler {
    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        var dispatcher = event.getDispatcher();
        var buildCtx = event.getBuildContext();

        CameraShakeCommand.register(dispatcher, buildCtx);
        NicknameCommand.register(dispatcher, buildCtx);
    }
}
