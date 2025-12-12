package dev.lopyluna.feature_fill.commands.args;

import com.mojang.brigadier.LiteralMessage;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;

import java.util.Arrays;
import java.util.Collection;

public class LimitedStringArgumentType implements ArgumentType<String> {
    private static final Dynamic2CommandExceptionType TOO_SMALL =
            new Dynamic2CommandExceptionType((found, min) -> new LiteralMessage("Length must not be less than " + min + ", found " + found));
    private static final Dynamic2CommandExceptionType TOO_BIG =
            new Dynamic2CommandExceptionType((found, max) -> new LiteralMessage("Length must not be more than " + max + ", found " + found));
    private static final DynamicCommandExceptionType INVALID =
            new DynamicCommandExceptionType(o -> new LiteralMessage("Invalid Characters: " + o));

    private final Collection<String> EXAMPLES = Arrays.asList("\"quoted phrase\"", "word", "\"\"");

    private final int min;
    private final int max;

    private LimitedStringArgumentType(int min, int max) {
        this.min = Math.max(0, min);
        this.max = Math.max(this.min, max);
    }


    public static LimitedStringArgumentType string() {
        return new LimitedStringArgumentType(0, Integer.MAX_VALUE);
    }

    public static LimitedStringArgumentType string(int min, int max) {
        return new LimitedStringArgumentType(min, max);
    }

    public static String getString(final CommandContext<?> context, final String name) {
        return context.getArgument(name, String.class);
    }

    @Override
    public String parse(final StringReader reader) throws CommandSyntaxException {
        final int start = reader.getCursor();
        final String string = reader.readString();
        final int length = string.length();
        if (length < min) {
            reader.setCursor(start);
            throw TOO_SMALL.createWithContext(reader, length, min);
        }
        if (length > max) {
            reader.setCursor(start);
            throw TOO_BIG.createWithContext(reader, length, max);
        }
        if (string.contains(" ") || string.matches(".*[^a-zA-Z0-9_].*")) {
            reader.setCursor(start);
            throw INVALID.createWithContext(reader, string);
        }
        return string;
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof LimitedStringArgumentType other) return min == other.min && max == other.max;
        return false;
    }

    @Override
    public int hashCode() {
        return 31 * min + max;
    }

    @Override
    public String toString() {
        return "string(" + min + ", " + max + ")";
    }

    @Override
    public Collection<String> getExamples() {
        return EXAMPLES;
    }
}
