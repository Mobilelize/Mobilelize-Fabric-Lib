package net.mobilelize.fabriclib.world;

import net.mobilelize.fabriclib.client.LzClient;
import net.mobilelize.fabriclib.player.LzPlayer;
import net.minecraft.client.world.ClientWorld;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Utilities for accessing the client-side world/level and its players/entities.
 * Combines the functionality previously split between LevelBridge and OnlinePlayersBridge.
 *
 * 1.21 (Yarn):
 *   net.minecraft.client.world.ClientWorld
 *   client.world.getPlayers()
 *   client.world.getEntities()
 *
 * 26.1 (Mojang):
 *   net.minecraft.client.multiplayer.ClientLevel
 *   client.level.players()
 *   client.level.entitiesForRendering()  (TODO: VERIFY 26.1)
 */
public final class LzWorld {

    private LzWorld() {}

    // ── Players ─────────────────────────────────────────────────────────────

    /**
     * Returns all players currently tracked in the client world.
     * Returns an empty list if no world is loaded.
     */
    public static List<LzPlayer> players() {
        ClientWorld world = LzClient.mc().world;
        if (world == null) return Collections.emptyList();
        return world.getPlayers().stream()
            .map(LzPlayer::new)
            .collect(Collectors.toList());
    }

    /**
     * Returns the player with the given UUID, or empty if not found / no world loaded.
     */
    public static Optional<LzPlayer> byUUID(UUID uuid) {
        if (uuid == null) return Optional.empty();
        return players().stream()
            .filter(p -> uuid.equals(p.uuid()))
            .findFirst();
    }

    /**
     * Returns the player with the given name, or empty if not found / no world loaded.
     */
    public static Optional<LzPlayer> byName(String name) {
        return players().stream()
            .filter(p -> p.name().equals(name))
            .findFirst();
    }

    /**
     * Returns the player with the given entity ID, or empty if not found / no world loaded.
     */
    public static Optional<LzPlayer> byId(int entityId) {
        return players().stream()
            .filter(p -> p.entityId() == entityId)
            .findFirst();
    }

    // ── Entities ─────────────────────────────────────────────────────────────

    /**
     * Returns all entities currently loaded in the client world as LzEntity instances.
     * Returns an empty list if no world is loaded.
     * 1.21: world.getEntities()
     */
    public static List<LzEntity> entities() {
        ClientWorld world = LzClient.mc().world;
        if (world == null) return Collections.emptyList();
        List<LzEntity> result = new ArrayList<>();
        for (var entity : world.getEntities()) {
            result.add(new LzEntity(entity));
        }
        return result;
    }

    /**
     * Returns the entity with the given entity ID, or empty if not found / no world loaded.
     * Searches all entities (players included).
     */
    public static Optional<LzEntity> entityById(int entityId) {
        return entities().stream()
            .filter(e -> e.id() == entityId)
            .findFirst();
    }

    /**
     * Returns the entity with the given UUID, or empty if not found / no world loaded.
     * Searches all entities (players included).
     */
    public static Optional<LzEntity> entityByUUID(UUID uuid) {
        if (uuid == null) return Optional.empty();
        return entities().stream()
            .filter(e -> uuid.equals(e.uuid()))
            .findFirst();
    }
}
