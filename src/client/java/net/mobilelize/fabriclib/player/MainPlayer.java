package net.mobilelize.fabriclib.player;

import net.mobilelize.fabriclib.client.LzClient;
import net.mobilelize.fabriclib.game.LzGameMode;
import net.mobilelize.fabriclib.network.LzConnection;
import net.mobilelize.fabriclib.network.LzPlayerInfo;
import net.mobilelize.fabriclib.text.LzText;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;

/**
 * Static utilities for the local (self) player.
 *
 * All methods return sensible defaults (null / empty) when no world is loaded
 * (e.g. on the main menu).
 *
 * Method renames:
 *   blockPos()      1.21: getBlockPos()         26.1: blockPosition()
 *   mainHandItem()  1.21: getMainHandStack()     26.1: getMainHandItem()
 */
public final class MainPlayer {

    private MainPlayer() {}

    /**
     * Returns the raw MC local player entity, or {@code null} if no world is loaded.
     */
    @Nullable
    public static AbstractClientPlayerEntity mc() {
        return LzClient.mc().player;
    }

    /** Returns the local player's name, or {@code null} if not loaded. */
    @Nullable
    public static String name() {
        var p = mc();
        if (p == null) return null;
        return p.getGameProfile().getName();
    }

    /** Returns the local player's UUID, or {@code null} if not loaded. */
    @Nullable
    public static UUID uuid() {
        var p = mc();
        if (p == null) return null;
        return p.getUuid();
    }

    /** Returns the local player's profile UUID (same as uuid() for local player), or {@code null}. */
    @Nullable
    public static UUID profileId() {
        var p = mc();
        if (p == null) return null;
        return p.getGameProfile().getId();
    }

    /** Returns the local player's entity ID, or -1 if not loaded. */
    public static int entityId() {
        var p = mc();
        if (p == null) return -1;
        return p.getId();
    }

    /** Returns the local player's position, or {@code null} if not loaded. */
    @Nullable
    public static Vec3d pos() {
        var p = mc();
        if (p == null) return null;
        return p.getPos();
    }

    /** 1.21: player.getBlockPos(). Returns {@code null} if not loaded. */
    @Nullable
    public static BlockPos blockPos() {
        var p = mc();
        if (p == null) return null;
        return p.getBlockPos();
    }

    /** 1.21: player.getMainHandStack(). Returns {@code null} if not loaded. */
    @Nullable
    public static ItemStack mainHandItem() {
        var p = mc();
        if (p == null) return null;
        return p.getMainHandStack();
    }

    /**
     * Returns the current game mode.
     * Returns {@link LzGameMode#SURVIVAL} if no world is loaded.
     * 1.21 (Yarn): client.interactionManager.getCurrentGameMode()
     */
    public static LzGameMode gameMode() {
        var manager = LzClient.mc().interactionManager;
        if (manager == null) return LzGameMode.SURVIVAL;
        return LzGameMode.fromMC(manager.getCurrentGameMode());
    }

    public static boolean isCreative() {
        return gameMode() == LzGameMode.CREATIVE;
    }

    /**
     * Sends a message or action bar text to the local player.
     * Does nothing if no player is loaded.
     * 1.21: player.sendMessage(text, actionBar)
     * 26.1: player.sendSystemMessage(text) / player.displayClientMessage(text, actionBar)
     *
     * @param text      the text to display
     * @param actionBar true to show above the hotbar, false to send to chat
     */
    public static void sendMessage(LzText text, boolean actionBar) {
        var p = mc();
        if (p == null) return;
        p.sendMessage(text.mc(), actionBar);
    }

    /**
     * Returns the player's ping from the tab list.
     * Returns {@link Optional#empty()} if not connected.
     */
    public static Optional<Integer> ping() {
        UUID id = uuid();
        if (id == null) return Optional.empty();
        return LzConnection.playerInfo(id).map(LzPlayerInfo::ping);
    }
}
