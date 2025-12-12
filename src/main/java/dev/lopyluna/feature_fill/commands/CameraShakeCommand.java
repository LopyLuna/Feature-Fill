package dev.lopyluna.feature_fill.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import dev.lopyluna.feature_fill.content.CameraShakeInstance;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.server.command.EnumArgument;

import java.util.Collection;

public class CameraShakeCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext buildCtx) {
        dispatcher.register(Commands.literal("camerashake").requires(s -> s.hasPermission(2)).then(
                Commands.literal("add").then(
                Commands.argument("targets", EntityArgument.entities()).then(
                Commands.argument("intensity", DoubleArgumentType.doubleArg(0, 4)).then(
                Commands.argument("duration", DoubleArgumentType.doubleArg(0, 999999999)).then(
                Commands.argument("type", EnumArgument.enumArgument(CameraShakeInstance.CameraShakeType.class)).executes(ctx -> {
                    var intensity = DoubleArgumentType.getDouble(ctx, "intensity");
                    var duration = DoubleArgumentType.getDouble(ctx, "duration");
                    var type = ctx.getArgument("type", CameraShakeInstance.CameraShakeType.class);
                    return add(ctx.getSource(), EntityArgument.getEntities(ctx, "targets"), intensity, duration, type);
                }))))
        )));
        dispatcher.register(Commands.literal("camerashake").requires(s -> s.hasPermission(2)).then(
                Commands.argument("removal", EnumArgument.enumArgument(SelectorRemoval.class)).then(
                Commands.argument("targets", EntityArgument.entities()).executes(ctx -> {
                    var removal = ctx.getArgument("removal", SelectorRemoval.class);
                    var targets = EntityArgument.getEntities(ctx, "targets");
                    return switch (removal) {
                        case remove_current -> removeFirst(ctx.getSource(), targets);
                        case remove_recent -> removeLast(ctx.getSource(), targets);
                        case clear -> clear(ctx.getSource(), targets);
                    };
                }))
        ));
    }

    public static int add(CommandSourceStack source, Collection<? extends Entity> targets, double intensity, double duration, CameraShakeInstance.CameraShakeType type) {
        for (var entity : targets) CameraShakeInstance.add(source.getLevel(), entity.getId(), (float) intensity, (float) duration, type);
        if (targets.size() == 1) source.sendSuccess(() -> Component.literal("Added camera shake to ").append(targets.iterator().next().getDisplayName()), true);
        else source.sendSuccess(() -> Component.literal("Added camera shake to %d entities".replace("%d", String.valueOf(targets.size()))), true);
        return targets.size();
    }

    public static int removeFirst(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (var entity : targets) CameraShakeInstance.removeFirst(source.getLevel(), entity.getId());
        if (targets.size() == 1) source.sendSuccess(() -> Component.literal("Removed current camera shake from ").append(targets.iterator().next().getDisplayName()), true);
        else source.sendSuccess(() -> Component.literal("Removed current camera shake from %d entities".replace("%d", String.valueOf(targets.size()))), true);
        return targets.size();
    }

    public static int removeLast(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (var entity : targets) CameraShakeInstance.removeLast(source.getLevel(), entity.getId());
        if (targets.size() == 1) source.sendSuccess(() -> Component.literal("Removed recent camera shake from ").append(targets.iterator().next().getDisplayName()), true);
        else source.sendSuccess(() -> Component.literal("Removed recent camera shake from %d entities".replace("%d", String.valueOf(targets.size()))), true);
        return targets.size();
    }

    public static int clear(CommandSourceStack source, Collection<? extends Entity> targets) {
        for (var entity : targets) CameraShakeInstance.clear(source.getLevel(), entity.getId());
        if (targets.size() == 1) source.sendSuccess(() -> Component.literal("Cleared camera shaking from ").append(targets.iterator().next().getDisplayName()), true);
        else source.sendSuccess(() -> Component.literal("Cleared camera shaking from %d entities".replace("%d", String.valueOf(targets.size()))), true);
        return targets.size();
    }

    public enum SelectorRemoval {
        remove_current,
        remove_recent,
        clear;
    }
}
