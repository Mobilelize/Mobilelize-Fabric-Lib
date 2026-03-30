package net.mobilelize.fabriclib.registry;

import net.minecraft.registry.Registries;

import java.util.Set;
import java.util.stream.Collectors;

/**
 * Registry lookups.
 *
 * 1.21 (Yarn): net.minecraft.registry.Registries.ENTITY_TYPE
 *              registry.getIds()  →  Set<Identifier>
 *
 * 26.1 (Mojang): net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE
 *                registry.keySet()  →  Set<ResourceKey<...>>  (TODO: VERIFY return type)
 *
 * Always returns Set<String> — callers never see Identifier or ResourceKey.
 */
public final class LzRegistry {

    private LzRegistry() {}

    /**
     * Returns all registered entity type IDs in stable "namespace:path" string form.
     */
    public static Set<String> entityTypeIds() {
        return Registries.ENTITY_TYPE.getIds().stream()
            .map(Object::toString)
            .collect(Collectors.toSet());
    }
}
