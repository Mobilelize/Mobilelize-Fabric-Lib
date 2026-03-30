package net.mobilelize.fabriclib.network;

import net.mobilelize.fabriclib.client.LzClient;
import net.mobilelize.fabriclib.world.LzWorld;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;

import java.util.Collection;
import java.util.Collections;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Bridge for server connection and tab-list player info.
 *
 * 1.21 (Yarn):
 *   client.getNetworkHandler()              → ClientPlayNetworkHandler
 *   handler.getPlayerList()                 → Collection<PlayerListEntry>
 *   handler.getPlayerListEntry(uuid)        → PlayerListEntry
 *
 * 26.1 (Mojang):
 *   client.getConnection()                  → ClientPacketListener
 *   connection.getOnlinePlayers()
 *   connection.getPlayerInfo(uuid)
 */
public final class LzConnection {

    private LzConnection() {}

    /**
     * Returns all players visible in the tab list.
     * Returns an empty collection if not connected to a server.
     */
    public static Collection<LzPlayerInfo> onlinePlayers() {
        ClientPlayNetworkHandler handler = LzClient.mc().getNetworkHandler();
        if (handler == null) return Collections.emptyList();
        return handler.getPlayerList().stream()
            .map(LzPlayerInfo::new)
            .collect(Collectors.toList());
    }

    /**
     * Returns tab-list info for a specific player by UUID.
     * Returns {@link Optional#empty()} if not connected or the player is not in the list.
     */
    public static Optional<LzPlayerInfo> playerInfo(UUID uuid) {
        ClientPlayNetworkHandler handler = LzClient.mc().getNetworkHandler();
        if (handler == null) return Optional.empty();
        PlayerListEntry entry = handler.getPlayerListEntry(uuid);
        return Optional.ofNullable(entry).map(LzPlayerInfo::new);
    }

    /**
     * Returns tab-list info for a player by name (case-insensitive).
     * Returns {@link Optional#empty()} if not connected or the player is not in the list.
     */
    public static Optional<LzPlayerInfo> playerInfoByName(String name) {
        ClientPlayNetworkHandler handler = LzClient.mc().getNetworkHandler();
        if (handler == null) return Optional.empty();
        return handler.getPlayerList().stream()
            .filter(e -> e.getProfile().getName().equalsIgnoreCase(name))
            .map(LzPlayerInfo::new)
            .findFirst();
    }

    // ── Ping convenience ─────────────────────────────────────────────────────

    /**
     * Returns the ping (ms) for a player by UUID.
     * Returns {@code -1} if not connected or the player is not in the tab list.
     */
    public static int pingByUuid(UUID uuid) {
        return playerInfo(uuid).map(LzPlayerInfo::ping).orElse(-1);
    }

    /**
     * Returns the ping (ms) for a player by name (case-insensitive).
     * Returns {@code -1} if not connected or the player is not in the tab list.
     */
    public static int pingByName(String name) {
        return playerInfoByName(name).map(LzPlayerInfo::ping).orElse(-1);
    }

    /**
     * Returns the ping (ms) for a player by their client-world entity ID.
     * Looks up the player in the world, then resolves ping by UUID.
     * Returns {@code -1} if not connected or the player is not found.
     */
    public static int pingByEntityId(int entityId) {
        return LzWorld.players().stream()
            .filter(p -> p.entityId() == entityId)
            .map(p -> pingByUuid(p.uuid()))
            .findFirst().orElse(-1);
    }
}
