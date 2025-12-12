package dev.lopyluna.feature_fill;

import com.mojang.logging.LogUtils;
import dev.lopyluna.feature_fill.commands.args.LimitedStringArgumentType;
import dev.lopyluna.feature_fill.network.AllNetworks;
import net.minecraft.commands.synchronization.ArgumentTypeInfo;
import net.minecraft.commands.synchronization.ArgumentTypeInfos;
import net.minecraft.commands.synchronization.SingletonArgumentInfo;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

@SuppressWarnings("unused")
@Mod(FeatureFill.MOD_ID)
public class FeatureFill {
    public static final String MOD_ID = "feature_fill";
    private static final Logger LOGGER = LogUtils.getLogger();

    public FeatureFill(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("Feature Fill is loading");

        COMMAND_ARGUMENT_TYPES.register(modEventBus);
        modEventBus.addListener(AllNetworks::onRegisterPayloadHandlers);
    }

    public static ResourceLocation loc(String loc) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, loc);
    }
    public static ResourceLocation loc(String modID, String loc) {
        return ResourceLocation.fromNamespaceAndPath(modID, loc);
    }
    public static ResourceLocation locMC(String loc) {
        return ResourceLocation.withDefaultNamespace(loc);
    }
    public static ResourceLocation empty() {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "empty");
    }

    private static final DeferredRegister<ArgumentTypeInfo<?, ?>> COMMAND_ARGUMENT_TYPES = DeferredRegister.create(BuiltInRegistries.COMMAND_ARGUMENT_TYPE, MOD_ID);
    public static final DeferredHolder<ArgumentTypeInfo<?, ?>, SingletonArgumentInfo<LimitedStringArgumentType>> LIMITED_STRING_ARGUMENT_TYPE =
            COMMAND_ARGUMENT_TYPES.register("limited_string", () ->
                    ArgumentTypeInfos.registerByClass(LimitedStringArgumentType.class, SingletonArgumentInfo.contextFree(LimitedStringArgumentType::string)));
}
