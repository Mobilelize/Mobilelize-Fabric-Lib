package net.mobilelize.fabriclib.text;

import net.minecraft.text.MutableText;

/**
 * Stable wrapper for MC MutableText (1.21: net.minecraft.text.MutableText).
 * Mods import this instead of the MC class directly so porting only touches the lib.
 */
public final class LzMutableText extends LzText {

    private final MutableText mutable;

    public LzMutableText(MutableText mutable) {
        super(mutable);
        this.mutable = mutable;
    }

    /** Returns the underlying MC MutableText object. */
    @Override
    public MutableText mc() {
        return mutable;
    }

    @Override
    public LzMutableText append(LzText other) {
        mutable.append(other.mc());
        return this;
    }

    /** Returns a copy of this text as a new LzMutableText. */
    public LzMutableText copy() {
        return new LzMutableText(mutable.copy());
    }

    /** Applies a LzStyle to this text. */
    public LzMutableText withStyle(LzStyle style) {
        mutable.setStyle(style.mc());
        return this;
    }

    /**
     * Sets the color directly via an RGB int.
     * 1.21: MutableText.withColor(int)
     * 26.1: MutableText.withColor(int)  (same)
     */
    public LzMutableText withColor(int rgb) {
        mutable.withColor(rgb);
        return this;
    }
}
