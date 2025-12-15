package dev.lopyluna.feature_fill.client;

import dev.lopyluna.feature_fill.FeatureFill;
import dev.lopyluna.feature_fill.content.CameraShakeInstance;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import org.joml.Vector3f;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings({"unused", "removal"})
@EventBusSubscriber(modid = FeatureFill.MOD_ID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public class CameraShakingHandler {
    public static List<CameraShakeInstance> cameraShakeInstances = new ArrayList<>();

    private static @Nullable Minecraft mc = Minecraft.getInstance();

    public static Vector3f cameraOffset = new Vector3f(0, 0, 0);
    public static Vector3f cameraRotation = new Vector3f(0, 0, 0);

    // Velocity for physics-based shake
    private static Vector3f offsetVelocity = new Vector3f(0, 0, 0);
    private static Vector3f rotationVelocity = new Vector3f(0, 0, 0);

    public static float shakeChance = 0.25f;
    public static float shakeIntensity = 0f;
    public static float shakeFallOff = 0.75f;
    public static int shakeDuration = 0;
    public static int shakeFade = 0;
    public static CameraShakeInstance.CameraShakeType shakeType = CameraShakeInstance.CameraShakeType.positional_fade;
    public static boolean shakeFading = false;

    private static final float VELOCITY_DAMPING = 0.25f;

    @SubscribeEvent
    public static void onRenderGuiOverlay(RenderGuiEvent.Post event) {
        if (mc == null) {
            mc = Minecraft.getInstance();
            return;
        }
        var player = mc.player;
        var level = mc.level;
        if (player == null || level == null || mc.getConnection() == null) return;
        var gui = event.getGuiGraphics();
        var font = mc.font;
        gui.pose().pushPose();
        //gui.drawString(font, "Camera Shake: " + cameraShakeInstances.size(), 10, 10, 0xFFFFFF);
        //gui.drawString(font, "Shake Duration: " + shakeDuration, 10, 20, 0xFFFFFF);
        //gui.drawString(font, "Shake Intensity: " + shakeIntensity, 10, 30, 0xFFFFFF);
        //gui.drawString(font, "Shake Type: " + shakeType, 10, 40, 0xFFFFFF);
        //gui.drawString(font, "Shake Fading: " + shakeFading, 10, 50, 0xFFFFFF);
        //gui.drawString(font, "Shake Offset: " + String.format("%.2f, %.2f, %.2f", cameraOffset.x, cameraOffset.y, cameraOffset.z), 10, 60, 0xFFFFFF);
        //gui.drawString(font, "Shake Rotation: " + String.format("%.2f, %.2f, %.2f", cameraRotation.x, cameraRotation.y, cameraRotation.z), 10, 70, 0xFFFFFF);
        //gui.drawString(font, "Shake Fall Off: " + shakeFallOff, 10, 80, 0xFFFFFF);
        //gui.drawString(font, "Shake Fade: " + shakeFade, 10, 90, 0xFFFFFF);
        //gui.drawString(font, "Shake Chance: " + shakeChance, 10, 100, 0xFFFFFF);
        //gui.drawString(font, "Shake Fall Off: " + shakeFallOff, 10, 110, 0xFFFFFF);
        //gui.drawString(font, "Shake Fading: " + shakeFading, 10, 120, 0xFFFFFF);
        //gui.drawString(font, "Shake Damping: " + VELOCITY_DAMPING, 10, 130, 0xFFFFFF);

        gui.pose().popPose();
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (mc == null) {
            mc = Minecraft.getInstance();
            return;
        }
        var empty = cameraShakeInstances.isEmpty();
        if (shakeDuration <= 0 && !empty) {
            var shakeInstance = cameraShakeInstances.getFirst();

            shakeIntensity = (shakeInstance.intensity());
            shakeDuration = Math.round(shakeInstance.duration() * 20);
            shakeFade = Math.round(shakeInstance.duration() * 20);
            shakeFading = shakeInstance.type().isFade();
            shakeType = shakeInstance.type();

            shakeChance = 100f;
        }
        shakeDuration--;
        shakeDuration = Math.max(shakeDuration, 0);

        if (shakeDuration == 0 && !empty) cameraShakeInstances.removeFirst();

        var player = mc.player;
        var level = mc.level;
        if (player == null || level == null) return;

        cameraOffset.add(offsetVelocity);
        cameraRotation.add(rotationVelocity);

        offsetVelocity.mul(VELOCITY_DAMPING);
        rotationVelocity.mul(VELOCITY_DAMPING);

        cameraOffset.mul(shakeFallOff);
        cameraRotation.mul(shakeFallOff);

        if (cameraShakeInstances.isEmpty() || shakeDuration <= 0) return;

        if (shakeType.isPositional()) {
            float maxOffset = 0.5f / 16f;
            if (level.random.nextFloat() <= shakeChance) offsetVelocity.x += (level.random.nextFloat() - 0.5f) * 2f * maxOffset * shakeIntensity;
            if (level.random.nextFloat() <= shakeChance) offsetVelocity.y += (level.random.nextFloat() - 0.5f) * 2f * maxOffset * shakeIntensity;
            if (level.random.nextFloat() <= shakeChance) offsetVelocity.z += (level.random.nextFloat() - 0.5f) * 2f * maxOffset * shakeIntensity;
        }
        if (shakeType.isRotational()) {
            float maxAngle = 0.5f;
            if (level.random.nextFloat() <= shakeChance) rotationVelocity.x += (level.random.nextFloat() - 0.5f) * 2f * maxAngle * shakeIntensity;
            if (level.random.nextFloat() <= shakeChance) rotationVelocity.y += (level.random.nextFloat() - 0.5f) * 2f * maxAngle * shakeIntensity;
            if (level.random.nextFloat() <= shakeChance) rotationVelocity.z += (level.random.nextFloat() - 0.5f) * 2f * maxAngle * shakeIntensity;
        }
    }

    @SubscribeEvent
    public static void onCameraSetup(ViewportEvent.ComputeCameraAngles event) {
        float fade = shakeFading ? (float) shakeDuration / shakeFade : 1f;

        event.setPitch(event.getPitch() + cameraRotation.x * fade);
        event.setYaw(event.getYaw() + cameraRotation.y * fade);
        event.setRoll(event.getRoll() + cameraRotation.z * fade);
    }

    public static Vec3 setupPre(Camera instance, BlockGetter getter, Entity entity, boolean detached, boolean thirdPersonReverse, float partialTick) {
        return Vec3.ZERO;
    }

    public static Vec3 setupPost(Camera instance, BlockGetter getter, Entity entity, boolean detached, boolean thirdPersonReverse, float partialTick) {
        return new Vec3(cameraOffset).scale(shakeFading ? (float) shakeDuration / shakeFade : 1f);
    }
}
