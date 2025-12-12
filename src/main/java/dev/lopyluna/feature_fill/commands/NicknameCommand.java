package dev.lopyluna.feature_fill.commands;

import com.mojang.brigadier.CommandDispatcher;
import dev.lopyluna.feature_fill.commands.args.LimitedStringArgumentType;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;

public class NicknameCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext buildCtx) {
        dispatcher.register(Commands.literal("nickname")
                .then(Commands.literal("set")
                .then(Commands.argument("nickname", LimitedStringArgumentType.string(3, 16))
                .executes(ctx -> {
                    var nickname = LimitedStringArgumentType.getString(ctx, "nickname");
                    ctx.getSource().getEntityOrException().setCustomName(Component.literal(nickname));
                    return 1;
                }).requires(s -> s.hasPermission(2))
                .then(Commands.argument("targets", EntityArgument.entities())
                .executes(ctx -> {
                    var targets = EntityArgument.getEntities(ctx, "targets");
                    var nickname = LimitedStringArgumentType.getString(ctx, "nickname");
                    for (var entity : targets) entity.setCustomName(Component.literal(nickname));
                    return targets.size();
                }))))
        );

        dispatcher.register(Commands.literal("nickname")
                .then(Commands.literal("clear")
                .executes(ctx -> {
                    ctx.getSource().getEntityOrException().setCustomName(null);
                    return 1;
                }).requires(s -> s.hasPermission(2))
                .then(Commands.argument("targets", EntityArgument.entities())
                .executes(ctx -> {
                    var targets = EntityArgument.getEntities(ctx, "targets");
                    for (var entity : targets) entity.setCustomName(null);
                    return targets.size();
                })))
        );
    }
}
