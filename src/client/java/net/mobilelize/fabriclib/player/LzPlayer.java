package net.mobilelize.fabriclib.player;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

import java.util.UUID;

/**
 * Stable wrapper for any online player (local or remote).
 *
 * 1.21 (Yarn): net.minecraft.client.network.AbstractClientPlayerEntity
 * 26.1 (Mojang): net.minecraft.client.player.AbstractClientPlayer
 *
 * Method renames:
 *   uuid()          1.21: getUuid()          26.1: getUUID()
 *   isLocalPlayer() 1.21: isMainPlayer()     26.1: isLocalPlayer()
 *   pos()           1.21: getPos()           26.1: position()
 */
public class LzPlayer {

    protected final AbstractClientPlayerEntity player;

    public LzPlayer(AbstractClientPlayerEntity player) {
        this.player = player;
    }

    /** 1.21: player.getUuid() */
    public UUID uuid() {
        return player.getUuid();
    }

    /** Unchanged: player.getGameProfile().getName() */
    public String name() {
        return player.getGameProfile().getName();
    }

    /** Unchanged: player.getGameProfile().getId() */
    public UUID profileId() {
        return player.getGameProfile().getId();
    }

    /** 1.21: player.isMainPlayer() */
    public boolean isLocalPlayer() {
        return player.isMainPlayer();
    }

    /** Unchanged: player.getId() */
    public int entityId() {
        return player.getId();
    }

    /** 1.21: player.getPos() */
    public Vec3d pos() {
        return player.getPos();
    }

    /** Returns the underlying MC entity object. */
    public AbstractClientPlayerEntity mc() {
        return player;
    }

    /**
     * Returns true if {@code name} matches the standard Minecraft username format:
     * 3–16 characters, each alphanumeric or an underscore.
     * Useful for distinguishing real players from NPCs/bots.
     */
    public static boolean isValidUsername(String name) {
        return name != null && name.matches("^[a-zA-Z0-9_]{3,16}$");
    }
}
