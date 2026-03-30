package net.mobilelize.fabriclib.text;

import net.minecraft.text.Style;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;

/**
 * Stable wrapper for MC Style.
 * 1.21 (Yarn): net.minecraft.text.Style
 * 26.1 (Mojang): net.minecraft.network.chat.Style
 */
public final class LzStyle {

    public static final LzStyle EMPTY = new LzStyle(Style.EMPTY);

    private final Style style;

    public LzStyle(Style style) {
        this.style = style;
    }

    // ── Static factories ────────────────────────────────────────────────────

    /** Creates a style with the given RGB hex color (e.g. 0xFF5500). */
    public static LzStyle ofColor(int rgb) {
        return new LzStyle(Style.EMPTY.withColor(TextColor.fromRgb(rgb)));
    }

    /** Creates a style with the given formatting enum value. */
    public static LzStyle ofFormatting(LzFormatting formatting) {
        return new LzStyle(Style.EMPTY.withColor(formatting.mc()));
    }

    /** Returns an empty style instance. */
    public static LzStyle empty() {
        return EMPTY;
    }

    // ── Instance methods ────────────────────────────────────────────────────

    /** Sets an RGB hex color (e.g. 0xFF5500). */
    public LzStyle withColor(int rgb) {
        return new LzStyle(style.withColor(TextColor.fromRgb(rgb)));
    }

    /** Used internally by LzFormatting only — keeps Formatting inside the lib. */
    LzStyle withFormatting(Formatting formatting) {
        return new LzStyle(style.withColor(formatting));
    }

    public LzStyle withObfuscated(boolean value)    { return new LzStyle(style.withObfuscated(value)); }
    public LzStyle withBold(boolean value)          { return new LzStyle(style.withBold(value)); }
    public LzStyle withStrikethrough(boolean value) { return new LzStyle(style.withStrikethrough(value)); }
    public LzStyle withUnderline(boolean value)     { return new LzStyle(style.withUnderline(value)); }
    public LzStyle withItalic(boolean value)        { return new LzStyle(style.withItalic(value)); }

    /** Returns the underlying MC Style. */
    public Style mc() {
        return style;
    }
}
