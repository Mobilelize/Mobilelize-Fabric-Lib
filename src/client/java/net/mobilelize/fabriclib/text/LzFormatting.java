package net.mobilelize.fabriclib.text;

import net.minecraft.util.Formatting;

/**
 * Stable enum re-exporting MC color/formatting codes.
 * Also contains the formatting-code parser previously in FormattingBridge.
 *
 * 1.21 (Yarn): net.minecraft.util.Formatting
 * 26.1 (Mojang): net.minecraft.ChatFormatting
 */
public enum LzFormatting {

    BLACK(Formatting.BLACK),
    DARK_BLUE(Formatting.DARK_BLUE),
    DARK_GREEN(Formatting.DARK_GREEN),
    DARK_AQUA(Formatting.DARK_AQUA),
    DARK_RED(Formatting.DARK_RED),
    DARK_PURPLE(Formatting.DARK_PURPLE),
    GOLD(Formatting.GOLD),
    GRAY(Formatting.GRAY),
    DARK_GRAY(Formatting.DARK_GRAY),
    BLUE(Formatting.BLUE),
    GREEN(Formatting.GREEN),
    AQUA(Formatting.AQUA),
    RED(Formatting.RED),
    LIGHT_PURPLE(Formatting.LIGHT_PURPLE),
    YELLOW(Formatting.YELLOW),
    WHITE(Formatting.WHITE),
    OBFUSCATED(Formatting.OBFUSCATED),
    BOLD(Formatting.BOLD),
    STRIKETHROUGH(Formatting.STRIKETHROUGH),
    UNDERLINE(Formatting.UNDERLINE),
    ITALIC(Formatting.ITALIC),
    RESET(Formatting.RESET);

    private final Formatting formatting;

    LzFormatting(Formatting formatting) {
        this.formatting = formatting;
    }

    /** Returns the underlying MC Formatting value. */
    public Formatting mc() {
        return formatting;
    }

    // ── Static helper (previously FormattingBridge) ─────────────────────────

    /**
     * Applies a single lowercase formatting code character to the given style.
     * Handles color codes 0-9, a-f and format codes k-o, r.
     *
     * Maps Minecraft color/format codes (&0-&f, &k-&r) to LzStyle.
     */
    public static LzStyle applyCode(LzStyle current, char code) {
        return switch (code) {
            case '0' -> current.withFormatting(Formatting.BLACK);
            case '1' -> current.withFormatting(Formatting.DARK_BLUE);
            case '2' -> current.withFormatting(Formatting.DARK_GREEN);
            case '3' -> current.withFormatting(Formatting.DARK_AQUA);
            case '4' -> current.withFormatting(Formatting.DARK_RED);
            case '5' -> current.withFormatting(Formatting.DARK_PURPLE);
            case '6' -> current.withFormatting(Formatting.GOLD);
            case '7' -> current.withFormatting(Formatting.GRAY);
            case '8' -> current.withFormatting(Formatting.DARK_GRAY);
            case '9' -> current.withFormatting(Formatting.BLUE);
            case 'a' -> current.withFormatting(Formatting.GREEN);
            case 'b' -> current.withFormatting(Formatting.AQUA);
            case 'c' -> current.withFormatting(Formatting.RED);
            case 'd' -> current.withFormatting(Formatting.LIGHT_PURPLE);
            case 'e' -> current.withFormatting(Formatting.YELLOW);
            case 'f' -> current.withFormatting(Formatting.WHITE);
            case 'k' -> current.withObfuscated(true);
            case 'l' -> current.withBold(true);
            case 'm' -> current.withStrikethrough(true);
            case 'n' -> current.withUnderline(true);
            case 'o' -> current.withItalic(true);
            case 'r' -> LzStyle.EMPTY;
            default  -> current;
        };
    }
}
