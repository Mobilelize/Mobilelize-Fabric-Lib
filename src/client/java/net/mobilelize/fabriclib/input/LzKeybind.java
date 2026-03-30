package net.mobilelize.fabriclib.input;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;

/**
 * Stable wrapper for a key binding. Mods use this instead of MC's KeyBinding/KeyMapping.
 *
 * 1.21 (Yarn): net.minecraft.client.option.KeyBinding
 * 26.1 (Mojang): net.minecraft.client.KeyMapping
 *
 * InputUtil renames:
 *   1.21: InputUtil.Type.KEYSYM
 *   26.1: InputConstants.Type.KEYSYM
 *
 * Category type:
 *   1.21: plain String
 *   26.1: TODO — may remain a String or become KeyMapping.Category
 */
public final class LzKeybind {

    private final KeyBinding binding;

    private LzKeybind(KeyBinding binding) {
        this.binding = binding;
    }

    /**
     * Creates a new key binding (not yet registered — call {@link #register()} afterward).
     *
     * @param translationKey  the i18n key shown in the keybinds screen
     * @param keyCode         GLFW key code (e.g. {@code GLFW.GLFW_KEY_R})
     * @param category        translation key for the category group
     */
    public static LzKeybind create(String translationKey, int keyCode, String category) {
        return new LzKeybind(
            new KeyBinding(translationKey, InputUtil.Type.KEYSYM, keyCode, category)
        );
    }

    /** Returns true if the key is currently held down. */
    public boolean isDown() {
        return LzKeybind.isDown(binding);
    }

    /** Forces the key's pressed state (useful for virtual input). */
    public void setDown(boolean value) {
        LzKeybind.setDown(binding, value);
    }

    /**
     * Registers this key binding with Fabric's KeyBindingHelper.
     * Call once, typically in your ClientModInitializer.
     * Returns {@code this} for chaining.
     */
    public LzKeybind register() {
        LzKeybind.register(binding);
        return this;
    }

    /** Returns the underlying MC KeyBinding object. */
    public KeyBinding mc() {
        return binding;
    }

    /**
     * Returns true if the key was pressed since the last call, consuming the event.
     * Preferred over {@link #isDown()} in tick handlers for one-shot toggle actions
     * — no manual {@link #setDown(boolean)} reset needed.
     * 1.21: binding.wasPressed()
     */
    public boolean wasPressed() {
        return binding.wasPressed();
    }

    // ── Static low-level helpers ────────────────────────────────────────────

    /** Registers a key binding via Fabric API. */
    public static KeyBinding register(KeyBinding binding) {
        return KeyBindingHelper.registerKeyBinding(binding);
    }

    /** 1.21: binding.isPressed() */
    public static boolean isDown(KeyBinding binding) {
        return binding.isPressed();
    }

    /** 1.21: binding.setPressed(value) */
    public static void setDown(KeyBinding binding, boolean value) {
        binding.setPressed(value);
    }

    /** Static overload — delegates to {@code binding.wasPressed()}. */
    public static boolean wasPressed(KeyBinding binding) {
        return binding.wasPressed();
    }
}
