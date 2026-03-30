package net.mobilelize.fabriclib.command;

import net.mobilelize.fabriclib.network.LzConnection;
import net.mobilelize.fabriclib.network.LzPlayerInfo;
import net.mobilelize.fabriclib.registry.LzRegistry;
import net.minecraft.command.CommandSource;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Command argument suggestion helpers.
 *
 * 1.21 (Yarn): net.minecraft.command.CommandSource.shouldSuggest(input, candidate)
 * 26.1 (Mojang): net.minecraft.commands.SharedSuggestionProvider.matchesSubStr(input, candidate)
 */
public final class LzSuggestions {

    private LzSuggestions() {}

    /**
     * Returns true if {@code candidate} matches the typed {@code input} prefix.
     * 1.21: CommandSource.shouldSuggest(input, candidate)
     */
    public static boolean matchesSub(String input, String candidate) {
        return CommandSource.shouldSuggest(input, candidate);
    }

    /** Returns the names of all online players — useful for tab-completion. */
    public static List<String> onlinePlayerNames() {
        return LzConnection.onlinePlayers().stream()
            .map(LzPlayerInfo::name)
            .collect(Collectors.toList());
    }

    /** Returns all registered entity type ID strings — useful for tab-completion. */
    public static Set<String> entityTypeIds() {
        return LzRegistry.entityTypeIds();
    }

    /**
     * Returns true if {@code id} (in {@code "namespace:path"} form) matches the typed
     * {@code input} against the full ID, the path component, or the namespace component.
     *
     * <p>Useful for entity-type and registry-ID command completions so players can type
     * just {@code "creeper"} instead of {@code "minecraft:creeper"}.
     */
    public static boolean matchesId(String input, String id) {
        int colon = id.indexOf(':');
        String namespace = colon == -1 ? "" : id.substring(0, colon);
        String path = colon == -1 ? id : id.substring(colon + 1);
        String lower = input.toLowerCase();
        return matchesSub(lower, id.toLowerCase())
            || matchesSub(lower, path.toLowerCase())
            || matchesSub(lower, namespace.toLowerCase());
    }
}
