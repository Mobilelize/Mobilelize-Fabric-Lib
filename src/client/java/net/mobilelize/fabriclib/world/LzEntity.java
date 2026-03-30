package net.mobilelize.fabriclib.world;

import net.mobilelize.fabriclib.client.LzClient;
import net.mobilelize.fabriclib.player.LzPlayer;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;

/**
 * Stable wrapper for a world entity, also providing static utility methods.
 * Combines the instance wrapper (previously EntityWrapper) and
 * the static utilities (previously EntityBridge).
 *
 * 1.21 (Yarn): net.minecraft.entity.Entity / EntityType
 * 26.1 (Mojang): net.minecraft.world.entity.Entity / EntityType
 *
 * Method/API renames:
 *   typeId  1.21: EntityType.getId(e.getType()).toString()
 *           26.1: BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).toString()
 *   isLocalPlayer  1.21: instanceof check + isMainPlayer()
 *                  26.1: instanceof check + isLocalPlayer()
 *   isInRange  1.21: entity.isInRange(player, radius)
 *              26.1: entity.isWithinRangeOfCamera(radius)  (TODO: VERIFY 26.1)
 */
public final class LzEntity {

    private final Entity entity;

    public LzEntity(Entity entity) {
        this.entity = entity;
    }

    // ── Instance methods ────────────────────────────────────────────────────

    /** Returns the entity's numeric entity ID (unique per world session). */
    public int id() {
        return entity.getId();
    }

    /** Returns the entity's UUID. */
    public java.util.UUID uuid() {
        return entity.getUuid();
    }

    /** Returns the underlying MC Entity object. */
    public Entity mc() {
        return entity;
    }

    // ── Static utilities ────────────────────────────────────────────────────

    /**
     * Returns the stable "namespace:path" registry ID for the entity's type.
     * Always returns a string — callers never see Identifier or ResourceLocation.
     */
    public static String typeId(Entity entity) {
        return EntityType.getId(entity.getType()).toString();
    }

    /** LzEntity overload — delegates to {@link #typeId(Entity)}. */
    public static String typeId(LzEntity entity) {
        return typeId(entity.mc());
    }

    /** Returns true if the entity is the local player. */
    public static boolean isLocalPlayer(Entity entity) {
        return entity instanceof AbstractClientPlayerEntity p && p.isMainPlayer();
    }

    /** LzEntity overload — delegates to {@link #isLocalPlayer(Entity)}. */
    public static boolean isLocalPlayer(LzEntity entity) {
        return isLocalPlayer(entity.mc());
    }

    /**
     * Returns true if the entity is within {@code radius} blocks of the local player.
     * Returns false if no world/player is loaded.
     */
    public static boolean isInRange(Entity entity, double radius) {
        var client = LzClient.mc();
        if (client.player == null) return false;
        return entity.isInRange(client.player, radius);
    }

    /** LzEntity overload — delegates to {@link #isInRange(Entity, double)}. */
    public static boolean isInRange(LzEntity entity, double radius) {
        return isInRange(entity.mc(), radius);
    }

    /** LzPlayer overload — delegates to {@link #isInRange(Entity, double)}. */
    public static boolean isInRange(LzPlayer player, double radius) {
        return isInRange(player.mc(), radius);
    }
}
