package nl.cheatmenu;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class CheatClient implements ClientModInitializer {
    public static KeyBinding menuKey;
    // Freecam-positie
    public static double fx, fy, fz;

    @Override
    public void onInitializeClient() {
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Open cheat menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "Cheat Menu"));
        ClientTickEvents.END_CLIENT_TICK.register(this::tick);
        HudRenderCallback.EVENT.register(this::hud);
    }

    /** Wordt aangeroepen als een module aan/uit gaat. */
    public static void onToggle(Module m) {
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity p = mc.player;
        switch (m) {
            case XRAY -> { if (mc.worldRenderer != null) mc.worldRenderer.reload(); }
            case FREECAM -> {
                if (m.isEnabled() && mc.gameRenderer != null) {
                    Vec3d pos = mc.gameRenderer.getCamera().getPos();
                    fx = pos.x; fy = pos.y; fz = pos.z;
                }
            }
            case FULLBRIGHT -> {
                if (!m.isEnabled() && p != null) p.removeStatusEffect(StatusEffects.NIGHT_VISION);
            }
            case FLY -> {
                if (!m.isEnabled() && p != null && !p.isCreative() && !p.isSpectator()) {
                    p.getAbilities().allowFlying = false;
                    p.getAbilities().flying = false;
                }
            }
            default -> {}
        }
    }

    private void tick(MinecraftClient mc) {
        while (menuKey.wasPressed()) mc.setScreen(new CheatScreen());

        ClientPlayerEntity p = mc.player;
        if (p == null) return;

        if (Module.FULLBRIGHT.isEnabled()) {
            p.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 500, 0, false, false, false));
        }

        if (Module.FLY.isEnabled()) {
            p.getAbilities().allowFlying = true;
        }

        if (Module.SPRINT.isEnabled()
                && p.input.movementForward > 0 && !p.isSneaking() && !p.horizontalCollision) {
            p.setSprinting(true);
        }

        if (Module.SPEED.isEnabled() && !Module.FREECAM.isEnabled()) {
            Vec3d v = p.getVelocity();
            double hs = Math.sqrt(v.x * v.x + v.z * v.z);
            if (hs > 0.01 && hs < 0.6) p.setVelocity(v.x * 1.15, v.y, v.z * 1.15);
        }

        if (Module.FREECAM.isEnabled() && mc.currentScreen == null) {
            GameOptions o = mc.options;
            double speed = 0.8;
            Vec3d look = p.getRotationVector();
            double yaw = Math.toRadians(p.getYaw());
            Vec3d right = new Vec3d(-Math.cos(yaw), 0, -Math.sin(yaw));
            Vec3d move = Vec3d.ZERO;
            if (o.forwardKey.isPressed()) move = move.add(look);
            if (o.backKey.isPressed())    move = move.subtract(look);
            if (o.rightKey.isPressed())   move = move.add(right);
            if (o.leftKey.isPressed())    move = move.subtract(right);
            if (o.jumpKey.isPressed())    move = move.add(0, 1, 0);
            if (o.sneakKey.isPressed())   move = move.add(0, -1, 0);
            if (move.lengthSquared() > 0) {
                move = move.normalize().multiply(speed);
                fx += move.x; fy += move.y; fz += move.z;
            }
        }
    }

    private void hud(DrawContext ctx, net.minecraft.client.render.RenderTickCounter tick) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options.hudHidden || mc.player == null) return;
        int y = 4;
        ctx.drawTextWithShadow(mc.textRenderer, "Cheat Menu [Right Shift]", 4, y, 0xFFAA00);
        y += 11;
        for (Module m : Module.values()) {
            if (m.isEnabled()) {
                ctx.drawTextWithShadow(mc.textRenderer, "+ " + m.label, 4, y, 0x55FF55);
                y += 10;
            }
        }
    }
}
