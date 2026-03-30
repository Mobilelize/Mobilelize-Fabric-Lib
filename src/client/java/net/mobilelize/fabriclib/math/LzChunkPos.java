package net.mobilelize.fabriclib.math;

import net.minecraft.util.math.ChunkPos;

/**
 * Stable wrapper for a chunk grid position.
 *
 * 1.21 (Yarn): net.minecraft.util.math.ChunkPos
 * 26.1 (Mojang): net.minecraft.world.level.ChunkPos
 *
 * Package rename: util.math → world.level
 *
 * Field/method renames:
 *   x, z fields   1.21: pos.x / pos.z
 *                 26.1: pos.x / pos.z               (stable so far)
 *   start/end     1.21: pos.getStartX() / pos.getEndX()
 *                 26.1: pos.getMinBlockX() / pos.getMaxBlockX()
 *   center block  1.21: pos.getCenterX() / pos.getCenterZ()
 *                 26.1: pos.getMiddleBlockX() / pos.getMiddleBlockZ()
 */
public final class LzChunkPos {

    private final ChunkPos pos;

    public LzChunkPos(ChunkPos pos) {
        this.pos = pos;
    }

    // ── Factories ────────────────────────────────────────────────────────────

    /** Creates a chunk position at chunk grid coordinates (x, z). */
    public static LzChunkPos of(int x, int z) {
        return new LzChunkPos(new ChunkPos(x, z));
    }

    /** Wraps an existing MC ChunkPos. */
    public static LzChunkPos of(ChunkPos pos) {
        return new LzChunkPos(pos);
    }

    // ── Chunk grid coordinates ────────────────────────────────────────────────

    /** Chunk X (in chunk grid units, not blocks). */
    public int x() { return pos.x; }

    /** Chunk Z (in chunk grid units, not blocks). */
    public int z() { return pos.z; }

    // ── Block boundaries ─────────────────────────────────────────────────────

    /**
     * X of the first (west) block column in this chunk.
     * 1.21: pos.getStartX()    26.1: pos.getMinBlockX()
     */
    public int startX() { return pos.getStartX(); }

    /**
     * Z of the first (north) block row in this chunk.
     * 1.21: pos.getStartZ()    26.1: pos.getMinBlockZ()
     */
    public int startZ() { return pos.getStartZ(); }

    /**
     * X of the last (east) block column in this chunk.
     * 1.21: pos.getEndX()    26.1: pos.getMaxBlockX()
     */
    public int endX() { return pos.getEndX(); }

    /**
     * Z of the last (south) block row in this chunk.
     * 1.21: pos.getEndZ()    26.1: pos.getMaxBlockZ()
     */
    public int endZ() { return pos.getEndZ(); }

    /**
     * X of the center block column in this chunk.
     * 1.21: pos.getCenterX()    26.1: pos.getMiddleBlockX()
     */
    public int centerX() { return pos.getCenterX(); }

    /**
     * Z of the center block row in this chunk.
     * 1.21: pos.getCenterZ()    26.1: pos.getMiddleBlockZ()
     */
    public int centerZ() { return pos.getCenterZ(); }

    // ── Utilities ────────────────────────────────────────────────────────────

    /**
     * Packs this chunk position into a single long.
     * Used internally by MC for chunk storage and lookup maps.
     */
    public long toLong() { return pos.toLong(); }

    /**
     * Returns the center-column block position at Y=0 for this chunk.
     * Useful for distance checks or as an anchor point.
     */
    public LzBlockPos centerBlock() {
        return LzBlockPos.of(centerX(), 0, centerZ());
    }

    /**
     * Returns {@code true} if the given block position is inside this chunk.
     */
    public boolean contains(LzBlockPos block) {
        return block.x() >= startX() && block.x() <= endX()
            && block.z() >= startZ() && block.z() <= endZ();
    }

    /** Chebyshev (chunk-grid) distance to another chunk. */
    public int distanceTo(LzChunkPos other) {
        return Math.max(Math.abs(x() - other.x()), Math.abs(z() - other.z()));
    }

    /** Returns the underlying MC ChunkPos. */
    public ChunkPos mc() { return pos; }

    // ── Object ───────────────────────────────────────────────────────────────

    @Override
    public String toString() { return "chunk(" + x() + ", " + z() + ")"; }

    @Override
    public boolean equals(Object o) { return o instanceof LzChunkPos other && pos.equals(other.pos); }

    @Override
    public int hashCode() { return pos.hashCode(); }
}
