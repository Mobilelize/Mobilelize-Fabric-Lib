package net.mobilelize.fabriclib.math;

import net.minecraft.util.math.BlockPos;

/**
 * Stable wrapper for a block position.
 *
 * 1.21 (Yarn): net.minecraft.util.math.BlockPos
 * 26.1 (Mojang): net.minecraft.core.BlockPos
 *
 * Package rename: util.math → core
 *
 * Method renames:
 *   getX/Y/Z       1.21: pos.getX()          26.1: pos.getX()          (stable)
 *   squaredDist    1.21: pos.getSquaredDistance(other)
 *                  26.1: pos.distSqr(other)
 *   offset(dir)    1.21: pos.offset(Direction) or pos.north() etc.
 *                  26.1: pos.relative(Direction)
 */
public final class LzBlockPos {

    private final BlockPos pos;

    public LzBlockPos(BlockPos pos) {
        this.pos = pos;
    }

    // ── Factories ────────────────────────────────────────────────────────────

    /** Creates a block position at (x, y, z). */
    public static LzBlockPos of(int x, int y, int z) {
        return new LzBlockPos(new BlockPos(x, y, z));
    }

    /** Wraps an existing MC BlockPos. */
    public static LzBlockPos of(BlockPos pos) {
        return new LzBlockPos(pos);
    }

    /** The block at world origin. */
    public static LzBlockPos origin() {
        return new LzBlockPos(BlockPos.ORIGIN);
    }

    // ── Accessors ────────────────────────────────────────────────────────────

    /** Block X coordinate. */
    public int x() { return pos.getX(); }

    /** Block Y coordinate. */
    public int y() { return pos.getY(); }

    /** Block Z coordinate. */
    public int z() { return pos.getZ(); }

    // ── Navigation ───────────────────────────────────────────────────────────

    /** One block up. */
    public LzBlockPos up() { return new LzBlockPos(pos.up()); }

    /** {@code n} blocks up. */
    public LzBlockPos up(int n) { return new LzBlockPos(pos.up(n)); }

    /** One block down. */
    public LzBlockPos down() { return new LzBlockPos(pos.down()); }

    /** {@code n} blocks down. */
    public LzBlockPos down(int n) { return new LzBlockPos(pos.down(n)); }

    /** One block north (−Z). */
    public LzBlockPos north() { return new LzBlockPos(pos.north()); }

    /** One block south (+Z). */
    public LzBlockPos south() { return new LzBlockPos(pos.south()); }

    /** One block east (+X). */
    public LzBlockPos east() { return new LzBlockPos(pos.east()); }

    /** One block west (−X). */
    public LzBlockPos west() { return new LzBlockPos(pos.west()); }

    /** Offset by the given LzDirection. */
    public LzBlockPos offset(LzDirection dir) {
        // 1.21: pos.offset(Direction)   26.1: pos.relative(Direction)
        return new LzBlockPos(pos.offset(dir.mc()));
    }

    // ── Math ─────────────────────────────────────────────────────────────────

    /** Returns a new position offset by (dx, dy, dz). */
    public LzBlockPos add(int dx, int dy, int dz) {
        return new LzBlockPos(pos.add(dx, dy, dz));
    }

    /**
     * Squared block distance to another position (no sqrt — use for comparisons).
     * 1.21: pos.getSquaredDistance(other)
     * 26.1: pos.distSqr(other)
     */
    public double squaredDistanceTo(LzBlockPos other) {
        return pos.getSquaredDistance(other.pos);
    }

    /** Euclidean distance to another block position. */
    public double distanceTo(LzBlockPos other) {
        return Math.sqrt(squaredDistanceTo(other));
    }

    // ── Conversions ──────────────────────────────────────────────────────────

    /** The chunk this block is in. */
    public LzChunkPos chunk() {
        return LzChunkPos.of(pos.getX() >> 4, pos.getZ() >> 4);
    }

    /**
     * The center of this block as a 3D vector.
     * Useful for distance checks and rendering.
     */
    public LzVec3 center() {
        return LzVec3.of(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5);
    }

    /** Returns the underlying MC BlockPos. */
    public BlockPos mc() { return pos; }

    // ── Object ───────────────────────────────────────────────────────────────

    @Override
    public String toString() { return "(" + x() + ", " + y() + ", " + z() + ")"; }

    @Override
    public boolean equals(Object o) { return o instanceof LzBlockPos other && pos.equals(other.pos); }

    @Override
    public int hashCode() { return pos.hashCode(); }
}
