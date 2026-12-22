package com.gogo.visuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class GogoVisuals implements ClientModInitializer {
    public static boolean stretchEnabled = true;
    public static float stretchAmount = 1.35f;

    private static KeyBinding toggleStretchKey;

    @Override
    public void onInitializeClient() {
        toggleStretchKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.gogo_visuals.toggle_stretch",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_R,
                "category.gogo_visuals"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleStretchKey.wasPressed()) {
                stretchEnabled = !stretchEnabled;
            }
        });

        HudRenderCallback.EVENT.register(this::renderHud);
    }

    private void renderHud(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.options.hudHidden || client.player == null) return;

        TextRenderer tr = client.textRenderer;
        int fps = client.getCurrentFps();
        String state = stretchEnabled ? "ON" : "OFF";
        String text = "GOGO VISUALS  |  " + fps + " FPS  |  STRETCH: " + state;

        int x = 8;
        int y = 8;
        int paddingX = 6;
        int width = tr.getWidth(text) + paddingX * 2;
        int height = 16;

        context.fill(x, y, x + width, y + height, 0xCC121218);
        context.fill(x, y, x + width, y + 2, 0xFF7B61FF);
        context.drawTextWithShadow(tr, text, x + paddingX, y + 5, 0xFFFFFFFF);
    }
}
