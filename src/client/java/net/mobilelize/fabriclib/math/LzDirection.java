package net.mobilelize.fabriclib.math;

import net.minecraft.util.math.Direction;

/**
 * Stable direction enum. Mods never import MC's Direction directly.
 *
 * 1.21 (Yarn): net.minecraft.util.math.Direction
 * 26.1 (Mojang): net.minecraft.core.Direction
 *
 * Package rename: util.math → core
 *
 * Method renames:
 *   sign     1.21: direction.getDirection().offset()
 *            26.1: direction.getAxisDirection().step()
 *   axis     1.21: direction.getAxis().getName()
 *            26.1: direction.getAxis().getName()  (stable)
 *   opposite 1.21: direction.getOpposite()
 *            26.1: direction.getOpposite()        (stable)
 */
public enum LzDirection {

    DOWN (Direction.DOWN),
    UP   (Direction.UP),
    NORTH(Direction.NORTH),
    SOUTH(Direction.SOUTH),
    WEST (Direction.WEST),
    EAST (Direction.EAST);

    private final Direction mcDir;

    LzDirection(Direction mcDir) {
        this.mcDir = mcDir;
    }

    /** Returns the underlying MC Direction for this version. */
    public Direction mc() { return mcDir; }

    // ── Helpers ──────────────────────────────────────────────────────────────

    /**
     * The direction directly opposite to this one.
     * UP↔DOWN, NORTH↔SOUTH, WEST↔EAST.
     */
    public LzDirection opposite() {
        return fromMC(mcDir.getOpposite());
    }

    /**
     * The axis this direction lies on: {@code "x"}, {@code "y"}, or {@code "z"}.
     */
    public String axis() {
        return mcDir.getAxis().getName();
    }

    /**
     * Returns {@code +1} for the positive axis direction (UP, EAST, SOUTH),
     * or {@code -1} for the negative (DOWN, WEST, NORTH).
     *
     * 1.21: direction.getDirection().offset()
     * 26.1: direction.getAxisDirection().step()
     */
    public int sign() {
        return mcDir.getDirection().offset();
    }

    /** {@code true} if this direction is horizontal (NORTH, SOUTH, EAST, WEST). */
    public boolean isHorizontal() {
        return mcDir.getAxis().isHorizontal();
    }

    /** {@code true} if this direction is vertical (UP or DOWN). */
    public boolean isVertical() {
        return mcDir.getAxis().isVertical();
    }

    // ── Conversions ──────────────────────────────────────────────────────────

    public static LzDirection fromMC(Direction dir) {
        return switch (dir) {
            case DOWN  -> DOWN;
            case UP    -> UP;
            case NORTH -> NORTH;
            case SOUTH -> SOUTH;
            case WEST  -> WEST;
            case EAST  -> EAST;
        };
    }
}
