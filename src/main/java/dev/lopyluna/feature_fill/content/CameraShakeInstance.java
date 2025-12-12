package dev.lopyluna.feature_fill.content;

import dev.lopyluna.feature_fill.network.packet.CameraShakeS2C;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.IntFunction;

public record CameraShakeInstance(float intensity, float duration, CameraShakeType type) {
    public static final CameraShakeInstance EMPTY = new CameraShakeInstance(0, 0, CameraShakeType.both);
    public static StreamCodec<RegistryFriendlyByteBuf, CameraShakeInstance> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.FLOAT, CameraShakeInstance::intensity,
            ByteBufCodecs.FLOAT, CameraShakeInstance::duration,
            CameraShakeType.STREAM_CODEC, CameraShakeInstance::type,
            CameraShakeInstance::new
    );

    public static void sync(ServerLevel level, List<Integer> entityIds, int selector, float intensity, float duration, CameraShakeType type) {
        level.getPlayers(p -> entityIds.contains(p.getId())).forEach(p -> PacketDistributor.sendToPlayer(p, new CameraShakeS2C(selector, new CameraShakeInstance(intensity, duration, type))));
    }
    public static void sync(ServerLevel level, List<Integer> entityIds, int selector, CameraShakeInstance instance) {
        level.getPlayers(p -> entityIds.contains(p.getId())).forEach(p -> PacketDistributor.sendToPlayer(p, new CameraShakeS2C(selector, instance)));
    }
    public static void sync(ServerLevel level, int entityId, int selector, float intensity, float duration, CameraShakeType type) {
        sync(level, List.of(entityId), selector, intensity, duration, type);
    }
    public static void sync(ServerLevel level, int entityId, int selector, CameraShakeInstance instance) {
        sync(level, List.of(entityId), selector, instance);
    }

    public static void add(ServerLevel level, List<Integer> entityIds, float intensity, float duration, CameraShakeType type) {
        sync(level, entityIds, 0, intensity, duration, type);
    }
    public static void add(ServerLevel level, List<Integer> entityIds, CameraShakeInstance instance) {
        sync(level, entityIds, 0, instance);
    }
    public static void add(ServerLevel level, int entityId, float intensity, float duration, CameraShakeType type) {
        add(level, List.of(entityId), intensity, duration, type);
    }
    public static void add(ServerLevel level, int entityId, CameraShakeInstance instance) {
        add(level, List.of(entityId), instance);
    }

    public static void removeFirst(ServerLevel level, List<Integer> entityIds) {
        sync(level, entityIds, 1, EMPTY);
    }
    public static void removeFirst(ServerLevel level, int entityId) {
        removeFirst(level, List.of(entityId));
    }
    public static void removeLast(ServerLevel level, List<Integer> entityIds) {
        sync(level, entityIds, 2, EMPTY);
    }
    public static void removeLast(ServerLevel level, int entityId) {
        removeLast(level, List.of(entityId));
    }
    public static void clear(ServerLevel level, List<Integer> entityIds) {
        sync(level, entityIds, 3, EMPTY);
    }
    public static void clear(ServerLevel level, int entityId) {
        clear(level, List.of(entityId));
    }

    public enum CameraShakeType implements StringRepresentable {
        both_fade,
        both,
        positional_fade,
        positional,
        rotational_fade,
        rotational;
        public static final IntFunction<CameraShakeType> BY_ID = ByIdMap.continuous(CameraShakeType::ordinal, values(), ByIdMap.OutOfBoundsStrategy.WRAP);
        public static final StreamCodec<ByteBuf, CameraShakeType> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, CameraShakeType::ordinal);

        private final String name;

        CameraShakeType() {
            this.name = name().toLowerCase();
        }

        @Override
        public @NotNull String getSerializedName() {
            return name;
        }

        public boolean isFade() {
            return this == both_fade || this == positional_fade || this == rotational_fade;
        }
        public boolean isPositional() {
            return this == both || this == both_fade || this == positional || this == positional_fade;
        }
        public boolean isRotational() {
            return this == both || this == both_fade || this == rotational || this == rotational_fade;
        }
    }
}
