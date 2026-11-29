package com.example.totempointer;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import org.lwjgl.glfw.GLFW;

public class TotemPointerClient implements ClientModInitializer {
    private static KeyBinding openKey;
    private int delay = 0;

    @Override
    public void onInitializeClient() {
        openKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.totempointer.open",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_R,
                "category.totempointer"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openKey.wasPressed()) {
                if (client.player == null) return;
                if (!(client.currentScreen instanceof InventoryScreen)) {
                    client.setScreen(new InventoryScreen(client.player));
                }
                delay = 2;
            }
            if (delay > 0 && client.currentScreen instanceof InventoryScreen screen) {
                delay--;
                if (delay == 0) pointToTotem(client, screen);
            }
        });
    }

    private void pointToTotem(MinecraftClient client, InventoryScreen screen) {
        Window window = client.getWindow();
        int left = (screen.width - 176) / 2;
        int top = (screen.height - 166) / 2;

        for (Slot slot : screen.getScreenHandler().slots) {
            if (slot.getStack().isOf(Items.TOTEM_OF_UNDYING)) {
                double guiX = left + slot.x + 8;
                double guiY = top + slot.y + 8;
                double px = guiX * window.getWidth() / window.getScaledWidth();
                double py = guiY * window.getHeight() / window.getScaledHeight();
                GLFW.glfwSetCursorPos(window.getHandle(), px, py);
                return;
            }
        }
    }
}
