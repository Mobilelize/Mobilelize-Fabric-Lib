package net.mobilelize.fabriclib.render;

import net.minecraft.client.util.SkinTextures;
import net.mobilelize.fabriclib.client.LzClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.text.Text;

/**
 * General-purpose draw utilities for custom MC screens.
 * Wraps the version-sensitive {@link DrawContext} and {@link TextRenderer} APIs
 * so mod screens don't import MC rendering classes directly.
 *
 * 1.21 (Yarn):
 *   ctx.fill(x1,y1,x2,y2,colour)
 *   ctx.fillGradient(x1,y1,x2,y2,colourTop,colourBottom)
 *   ctx.enableScissor(x1,y1,x2,y2)  /  ctx.disableScissor()
 *   ctx.drawTextWithShadow(tr, text, x, y, colour)
 *   ctx.drawCenteredTextWithShadow(tr, text, x, y, colour)
 *   ctx.drawText(tr, text, x, y, colour, shadow)
 *   tr.getWidth(text)
 *   PlayerSkinDrawer.draw(ctx, skin, x, y, size)
 *
 * 26.1 (Mojang): TODO — verify class/method renames for DrawContext and TextRenderer
 */
public final class LzDraw {

    private LzDraw() {}

    private static TextRenderer tr() {
        return LzClient.mc().textRenderer;
    }

    // ── Solid fills ───────────────────────────────────────────────────────

    /**
     * Fills a rectangle with a solid colour.
     * Colour format: 0xAARRGGBB.
     */
    public static void fill(DrawContext ctx, int x1, int y1, int x2, int y2, int colour) {
        ctx.fill(x1, y1, x2, y2, colour);
    }

    /**
     * Fills a rectangle with a vertical gradient.
     * Colours are 0xAARRGGBB.
     */
    public static void fillGradientV(DrawContext ctx, int x1, int y1, int x2, int y2,
                                     int colourTop, int colourBottom) {
        ctx.fillGradient(x1, y1, x2, y2, colourTop, colourBottom);
    }

    // ── Scissor ───────────────────────────────────────────────────────────

    /**
     * Enables a scissor (clip) region.
     * All rendering outside this rectangle is discarded until
     * {@link #disableScissor(DrawContext)} is called.
     */
    public static void enableScissor(DrawContext ctx, int x1, int y1, int x2, int y2) {
        ctx.enableScissor(x1, y1, x2, y2);
    }

    /** Disables the current scissor region. */
    public static void disableScissor(DrawContext ctx) {
        ctx.disableScissor();
    }

    // ── Text ──────────────────────────────────────────────────────────────

    /** Draws a string with a drop shadow. */
    public static void drawText(DrawContext ctx, String text, int x, int y, int colour) {
        ctx.drawTextWithShadow(tr(), text, x, y, colour);
    }

    /** Draws a {@link Text} component with a drop shadow. */
    public static void drawText(DrawContext ctx, Text text, int x, int y, int colour) {
        ctx.drawTextWithShadow(tr(), text, x, y, colour);
    }

    /** Draws a string without a shadow. */
    public static void drawTextNoShadow(DrawContext ctx, String text, int x, int y, int colour) {
        ctx.drawText(tr(), text, x, y, colour, false);
    }

    /**
     * Draws a string centred horizontally around {@code centerX}, with a drop shadow.
     */
    public static void drawCenteredText(DrawContext ctx, String text, int centerX, int y, int colour) {
        ctx.drawCenteredTextWithShadow(tr(), text, centerX, y, colour);
    }

    /**
     * Draws a {@link Text} component centred horizontally around {@code centerX},
     * with a drop shadow.
     */
    public static void drawCenteredText(DrawContext ctx, Text text, int centerX, int y, int colour) {
        ctx.drawCenteredTextWithShadow(tr(), text, centerX, y, colour);
    }

    /** Returns the pixel width of the given string using the current font renderer. */
    public static int textWidth(String text) {
        return tr().getWidth(text);
    }

    /** Returns the pixel width of the given {@link Text} using the current font renderer. */
    public static int textWidth(Text text) {
        return tr().getWidth(text);
    }

    // ── Player skin ───────────────────────────────────────────────────────

    /**
     * Draws a player's face (face layer + hat layer) from a skin texture.
     * Delegates to {@link PlayerSkinDrawer#draw}.
     *
     * @param skin Skin texture identifier (from SkinTextures.getTexture()).
     *             Passing {@code null} is safe — nothing is drawn.
     * @param size Pixel size of the drawn head (square).
     *
     * 1.21 (Yarn): PlayerSkinDrawer.draw(ctx, skin, x, y, size)
     * 26.1 (Mojang): TODO — verify PlayerSkinDrawer rename
     */
    public static void drawPlayerHead(DrawContext ctx, SkinTextures skin, int x, int y, int size) {
        if (skin == null) return;
        PlayerSkinDrawer.draw(ctx, skin, x, y, size);
    }
}
