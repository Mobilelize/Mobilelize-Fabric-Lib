package net.mobilelize.fabriclib.registry;

import net.minecraft.util.Identifier;

import java.util.Optional;

/**
 * Resource location / identifier creation and parsing.
 *
 * 1.21 (Yarn): net.minecraft.util.Identifier
 *   of(ns, path):  Identifier.of(namespace, path)
 *   tryParse:      Identifier.tryParse(combined)
 *
 * 26.1 (Mojang): net.minecraft.resources.ResourceLocation
 *   of(ns, path):  ResourceLocation.fromNamespaceAndPath(namespace, path)
 *   tryParse:      ResourceLocation.tryBuild(namespace, path)  (split on ":")
 *
 * path / namespace / string are unchanged across versions.
 */
public final class LzId {

    private LzId() {}

    /** Creates an identifier from explicit namespace and path components. */
    public static Identifier of(String namespace, String path) {
        return Identifier.of(namespace, path);
    }

    /**
     * Parses a combined "namespace:path" string.
     * Returns {@link Optional#empty()} if the format is invalid.
     */
    public static Optional<Identifier> tryParse(String combined) {
        return Optional.ofNullable(Identifier.tryParse(combined));
    }

    public static String path(Identifier id) {
        return id.getPath();
    }

    public static String namespace(Identifier id) {
        return id.getNamespace();
    }

    public static String string(Identifier id) {
        return id.toString();
    }
}
