package net.mobilelize.fabriclib.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

/**
 * Stable base class for custom screens. Mods extend LzScreen instead of MC's Screen
 * so the import path doesn't change across MC versions.
 *
 * 1.21 (Yarn): net.minecraft.client.gui.screen.Screen
 * 26.1 (Mojang): net.minecraft.client.gui.screens.Screen
 */
public abstract class LzScreen extends Screen {

    protected LzScreen(String title) {
        super(Text.literal(title));
    }
}
