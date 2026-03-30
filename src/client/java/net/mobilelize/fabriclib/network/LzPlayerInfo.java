package net.mobilelize.fabriclib.network;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.network.encryption.PublicPlayerSession;
import net.minecraft.network.message.MessageVerifier;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.world.GameMode;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Stable wrapper for a player's network/tab-list info.
 *
 * 1.21 (Yarn): net.minecraft.client.network.PlayerListEntry
 * 26.1 (Mojang): net.minecraft.client.multiplayer.PlayerInfo
 */
public final class LzPlayerInfo {

    private final PlayerListEntry entry;

    public LzPlayerInfo(PlayerListEntry entry) {
        this.entry = entry;
    }

    public UUID uuid() {
        return entry.getProfile().getId();
    }

    public String name() {
        return entry.getProfile().getName();
    }

    public GameProfile profile() {
        return entry.getProfile();
    }

    /** Returns the player's ping in milliseconds. */
    public int ping() {
        return entry.getLatency();
    }

    public GameMode gameMode() {
        return entry.getGameMode();
    }

    public SkinTextures skinTextures() {
        return entry.getSkinTextures();
    }

    @Nullable
    public Team scoreboardTeam() {
        return entry.getScoreboardTeam();
    }

    @Nullable
    public Text displayName() {
        return entry.getDisplayName();
    }

    @Nullable
    public PublicPlayerSession session() {
        return entry.getSession();
    }

    public MessageVerifier messageVerifier() {
        return entry.getMessageVerifier();
    }

    public boolean hasPublicKey() {
        return entry.hasPublicKey();
    }

    /** Returns the underlying MC PlayerListEntry object. */
    public PlayerListEntry mc() {
        return entry;
    }
}
