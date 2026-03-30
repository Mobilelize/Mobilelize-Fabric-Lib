package net.mobilelize.fabriclib.math;

import net.minecraft.util.math.Box;

/**
 * Stable wrapper for an axis-aligned bounding box (AABB).
 *
 * 1.21 (Yarn): net.minecraft.util.math.Box
 * 26.1 (Mojang): net.minecraft.world.phys.AABB
 *
 * Both the package and the class name change between mappings.
 *
 * Method renames:
 *   width/height/depth  1.21: box.getLengthX/Y/Z()
 *                       26.1: box.getXsize/Ysize/Zsize()
 *   offset              1.21: box.offset(x, y, z)
 *                       26.1: box.move(x, y, z)
 *   contains(Vec3)      1.21: box.contains(Vec3d)
 *                       26.1: box.contains(Vec3)    (stable, class renamed)
 */
public final class LzBox {

    private final Box box;

    public LzBox(Box box) {
        this.box = box;
    }

    // ── Factories ────────────────────────────────────────────────────────────

    /** Creates a box from two corner points. */
    public static LzBox of(double x1, double y1, double z1, double x2, double y2, double z2) {
        return new LzBox(new Box(x1, y1, z1, x2, y2, z2));
    }

    /** Wraps an existing MC Box / AABB. */
    public static LzBox of(Box box) {
        return new LzBox(box);
    }

    /**
     * Creates a 1×1×1 box that exactly covers the given block position.
     * Avoids the {@code new Box(BlockPos)} constructor, which was removed in some versions.
     */
    public static LzBox ofBlock(LzBlockPos pos) {
        return LzBox.of(pos.x(), pos.y(), pos.z(), pos.x() + 1, pos.y() + 1, pos.z() + 1);
    }

    /** Creates a box centered at the given point with the given half-extents. */
    public static LzBox centered(double cx, double cy, double cz, double halfW, double halfH, double halfD) {
        return LzBox.of(cx - halfW, cy - halfH, cz - halfD, cx + halfW, cy + halfH, cz + halfD);
    }

    /** Creates a box centered at the given vector with the given half-extents. */
    public static LzBox centered(LzVec3 center, double halfW, double halfH, double halfD) {
        return centered(center.x(), center.y(), center.z(), halfW, halfH, halfD);
    }

    // ── Corners ──────────────────────────────────────────────────────────────

    public double minX() { return box.minX; }
    public double minY() { return box.minY; }
    public double minZ() { return box.minZ; }
    public double maxX() { return box.maxX; }
    public double maxY() { return box.maxY; }
    public double maxZ() { return box.maxZ; }

    // ── Dimensions ───────────────────────────────────────────────────────────

    /**
     * Size along the X axis.
     * 1.21: box.getLengthX()    26.1: box.getXsize()
     */
    public double width() { return box.getLengthX(); }

    /**
     * Size along the Y axis.
     * 1.21: box.getLengthY()    26.1: box.getYsize()
     */
    public double height() { return box.getLengthY(); }

    /**
     * Size along the Z axis.
     * 1.21: box.getLengthZ()    26.1: box.getZsize()
     */
    public double depth() { return box.getLengthZ(); }

    /** Center of this box as a 3D vector. */
    public LzVec3 center() {
        return LzVec3.of(
            (box.minX + box.maxX) / 2.0,
            (box.minY + box.maxY) / 2.0,
            (box.minZ + box.maxZ) / 2.0
        );
    }

    // ── Checks ───────────────────────────────────────────────────────────────

    /** Returns {@code true} if the point (x, y, z) is inside this box. */
    public boolean contains(double x, double y, double z) {
        return box.contains(x, y, z);
    }

    /** Returns {@code true} if the given vector is inside this box. */
    public boolean contains(LzVec3 point) {
        return box.contains(point.mc());
    }

    /** Returns {@code true} if this box overlaps with another. */
    public boolean intersects(LzBox other) {
        return box.intersects(other.box);
    }

    // ── Transformations ──────────────────────────────────────────────────────

    /** Expands all six faces outward by {@code amount}. */
    public LzBox expand(double amount) {
        return new LzBox(box.expand(amount));
    }

    /** Expands each axis independently. */
    public LzBox expand(double x, double y, double z) {
        return new LzBox(box.expand(x, y, z));
    }

    /**
     * Translates this box by (dx, dy, dz).
     * 1.21: box.offset(dx, dy, dz)
     * 26.1: box.move(dx, dy, dz)
     */
    public LzBox offset(double dx, double dy, double dz) {
        return new LzBox(box.offset(dx, dy, dz));
    }

    /** Translates this box by the given vector. */
    public LzBox offset(LzVec3 delta) {
        return offset(delta.x(), delta.y(), delta.z());
    }

    /** Returns the underlying MC Box / AABB. */
    public Box mc() { return box; }

    // ── Object ───────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return "[(" + minX() + ", " + minY() + ", " + minZ() + ") → ("
             + maxX() + ", " + maxY() + ", " + maxZ() + ")]";
    }

    @Override
    public boolean equals(Object o) { return o instanceof LzBox other && box.equals(other.box); }

    @Override
    public int hashCode() { return box.hashCode(); }
}
