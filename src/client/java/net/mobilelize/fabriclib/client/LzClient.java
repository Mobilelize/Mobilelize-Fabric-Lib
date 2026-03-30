package net.mobilelize.fabriclib.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import org.jetbrains.annotations.Nullable;

/**
 * Core MinecraftClient utilities.
 * 1.21 (Yarn): net.minecraft.client.MinecraftClient
 * 26.1 (Mojang): net.minecraft.client.Minecraft
 *
 * Field renames:
 *   1.21: client.worldRenderer   →  26.1: client.levelRenderer
 *   1.21: client.world           →  26.1: client.level
 */
public final class LzClient {

    private LzClient() {}

    /**
     * Returns the MinecraftClient singleton.
     * 1.21 (Yarn): MinecraftClient.getInstance()
     * 26.1 (Mojang): Minecraft.getInstance()
     */
    public static MinecraftClient mc() {
        return MinecraftClient.getInstance();
    }

    /**
     * Reloads the world renderer (forces chunk/entity re-render).
     * 1.21: client.worldRenderer.reload()
     * 26.1: client.levelRenderer.allChanged()
     */
    public static void reloadRenderer() {
        mc().worldRenderer.reload();
    }

    /**
     * Schedules a task to run on the main game thread.
     * Unchanged across versions: client.execute(runnable)
     */
    public static void execute(Runnable runnable) {
        mc().execute(runnable);
    }

    /**
     * Returns the game's run directory (the .minecraft folder).
     * Use this to build config/data file paths without importing MinecraftClient.
     * 1.21: MinecraftClient.getInstance().runDirectory
     * 26.1: Minecraft.getInstance().gameDirectory  (TODO: VERIFY 26.1)
     */
    public static java.io.File runDir() {
        return mc().runDirectory;
    }

    /** Opens the given screen, or closes the current screen if null. */
    public static void openScreen(@Nullable Screen screen) {
        mc().setScreen(screen);
    }

    /**
     * Returns the current system clipboard text.
     * 1.21: client.keyboard.getClipboard()
     * 26.1: client.keyboardHandler.getClipboard()  (TODO: VERIFY 26.1)
     */
    public static String clipboard() {
        var mc = mc();
        return (mc != null && mc.keyboard != null) ? mc.keyboard.getClipboard() : "";
    }

    /**
     * Writes {@code text} to the system clipboard.
     * 1.21: client.keyboard.setClipboard(text)
     * 26.1: client.keyboardHandler.setClipboard(text)  (TODO: VERIFY 26.1)
     */
    public static void setClipboard(String text) {
        var mc = mc();
        if (mc != null && mc.keyboard != null) mc.keyboard.setClipboard(text);
    }
}
