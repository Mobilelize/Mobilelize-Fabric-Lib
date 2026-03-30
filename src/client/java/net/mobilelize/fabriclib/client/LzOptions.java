package net.mobilelize.fabriclib.client;

/**
 * Utilities for reading MC game options.
 * 1.21 (Yarn): options.getGamma().getValue()
 * 26.1 (Mojang): options.gamma().get()
 *
 * Note: Mutating SimpleOption/OptionInstance requires a mod-local mixin interface
 * (ISimpleOption). That stays in each mod — not in the library.
 */
public final class LzOptions {

    private LzOptions() {}

    /**
     * Returns the current gamma (brightness) value.
     * 1.21: client.options.getGamma().getValue()
     */
    public static double gamma() {
        return LzClient.mc().options.getGamma().getValue();
    }
}
