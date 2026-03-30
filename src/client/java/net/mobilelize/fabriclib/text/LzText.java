package net.mobilelize.fabriclib.text;

import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

/**
 * Stable wrapper for MC Text (1.21: net.minecraft.text.Text).
 * Also contains static factory methods (previously in TextBridge) and
 * the format-code parser (previously in TextFormatter).
 *
 * Supported format codes (for {@link #format(String)}):
 *   &0-&9, &a-&f  — color codes (maps to Minecraft Formatting)
 *   &k-&o, &r     — obfuscated, bold, strikethrough, underline, italic, reset
 *   &#RRGGBB      — 6-digit hex RGB color
 */
public class LzText {

    protected final Text text;

    public LzText(Text text) {
        this.text = text;
    }

    // ── Instance methods ────────────────────────────────────────────────────

    /** Returns the underlying MC Text object. */
    public Text mc() {
        return text;
    }

    /** Returns a new LzMutableText by copying and appending the given text. */
    public LzMutableText append(LzText other) {
        MutableText copy = text.copy();
        copy.append(other.text);
        return new LzMutableText(copy);
    }

    /** Returns a new LzMutableText by copying and appending the given String. */
    public LzMutableText append(String other) {
        MutableText copy = text.copy();
        copy.append(other);
        return new LzMutableText(copy);
    }

    /**
     * Returns a mutable copy of this text.
     * 1.21: Text.copy() → MutableText
     * 26.1: Component.copy() → MutableComponent
     */
    public LzMutableText copy() {
        return new LzMutableText(text.copy());
    }

    public String string() {
        return text.getString();
    }

    // ── Static factory methods (previously TextBridge) ──────────────────────

    /**
     * Converts an UPPER_CASE enum name to Title Case display text.
     * e.g. "VERY_GOOD" → "Very Good", "WHITELIST_2" → "Whitelist 2"
     */
    public static String enumName(String name) {
        String[] parts = name.split("_");
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty()) continue;
            sb.append(Character.toUpperCase(part.charAt(0)))
              .append(part.substring(1).toLowerCase())
              .append(" ");
        }
        return sb.toString().trim();
    }

    /** 1.21: Text.literal(text) */
    public static LzMutableText literal(String text) {
        return new LzMutableText(Text.literal(text));
    }

    /** 1.21: Text.empty() */
    public static LzMutableText empty() {
        return new LzMutableText(Text.empty());
    }

    /** 1.21: Text.translatable(key) */
    public static LzMutableText translatable(String key) {
        return new LzMutableText(Text.translatable(key));
    }

    /** 1.21: a.append(b) — appends b into a copy of a */
    public static LzMutableText append(LzText a, LzText b) {
        return new LzMutableText(a.mc().copy().append(b.mc()));
    }

    /**
     * Wraps an existing MC Text in a LzText.
     * Use only at mixin boundaries where raw MC Text objects are received.
     */
    public static LzText wrapMc(Text text) {
        return new LzText(text);
    }

    // ── Format-code parser (previously TextFormatter) ───────────────────────

    /**
     * Parses Minecraft-style color/format codes (&a, &l, &#RRGGBB, etc.)
     * into a styled LzMutableText.
     *
     * @param input the string containing format codes
     * @return a fully styled LzMutableText
     */
    public static LzMutableText format(String input) {
        LzMutableText finalText = LzText.empty();
        LzStyle currentStyle = LzStyle.EMPTY;

        int i = 0;
        while (i < input.length()) {
            char c = input.charAt(i);

            // Check for hex code indicator "&#"
            if (c == '&' && i + 1 < input.length() && input.charAt(i + 1) == '#') {
                // Check if there are enough characters for a full hex sequence ("&#" + 6 digits = 8 characters)
                if (i + 8 <= input.length()) {
                    String hexPart = input.substring(i + 2, i + 8);
                    try {
                        int color = Integer.parseInt(hexPart, 16);
                        currentStyle = currentStyle.withColor(color);
                        i += 8;
                        continue;
                    } catch (NumberFormatException e) {
                        // Invalid hex: append literal "&#" and only consume these 2 characters.
                        finalText.append(LzText.literal("&#").withStyle(currentStyle));
                        i += 2;
                        continue;
                    }
                } else {
                    // Not enough characters for a full hex sequence.
                    finalText.append(LzText.literal("&#").withStyle(currentStyle));
                    i += 2;
                    continue;
                }
            }
            // Check for standard formatting codes (like &a, &l, etc.)
            else if (c == '&' && i + 1 < input.length()) {
                char code = Character.toLowerCase(input.charAt(i + 1));
                currentStyle = LzFormatting.applyCode(currentStyle, code);
                i += 2;
                continue;
            }

            // Normal character: append it with the current style.
            finalText.append(LzText.literal(String.valueOf(c)).withStyle(currentStyle));
            i++;
        }

        return finalText;
    }
}
