package net.mobilelize.fabriclib.math;

import net.minecraft.util.math.Vec3d;

/**
 * Stable wrapper for a 3D floating-point vector/position.
 *
 * 1.21 (Yarn): net.minecraft.util.math.Vec3d
 * 26.1 (Mojang): net.minecraft.world.phys.Vec3
 *
 * Both package and class name change between mappings.
 *
 * Method renames:
 *   scale    1.21: vec.multiply(x, y, z)  (no single-arg overload)
 *            26.1: vec.scale(double)
 *   dot      1.21: vec.dotProduct(other)
 *            26.1: vec.dot(other)
 *   cross    1.21: vec.crossProduct(other)
 *            26.1: vec.cross(other)
 */
public final class LzVec3 {

    private final Vec3d vec;

    public LzVec3(Vec3d vec) {
        this.vec = vec;
    }

    // ── Factories ────────────────────────────────────────────────────────────

    /** Creates a vector at (x, y, z). */
    public static LzVec3 of(double x, double y, double z) {
        return new LzVec3(new Vec3d(x, y, z));
    }

    /** Wraps an existing MC Vec3d. */
    public static LzVec3 of(Vec3d vec) {
        return new LzVec3(vec);
    }

    /** The zero vector (0, 0, 0). */
    public static LzVec3 zero() {
        return new LzVec3(Vec3d.ZERO);
    }

    // ── Components ───────────────────────────────────────────────────────────

    /** X component. */
    public double x() { return vec.x; }

    /** Y component. */
    public double y() { return vec.y; }

    /** Z component. */
    public double z() { return vec.z; }

    // ── Math ─────────────────────────────────────────────────────────────────

    /** Adds (dx, dy, dz) and returns a new vector. */
    public LzVec3 add(double dx, double dy, double dz) {
        return new LzVec3(vec.add(dx, dy, dz));
    }

    /** Adds another vector and returns a new vector. */
    public LzVec3 add(LzVec3 other) {
        return new LzVec3(vec.add(other.vec));
    }

    /** Subtracts another vector and returns a new vector. */
    public LzVec3 subtract(LzVec3 other) {
        return new LzVec3(vec.subtract(other.vec));
    }

    /**
     * Uniform scale — multiplies all components by {@code factor}.
     * 1.21: vec.multiply(factor, factor, factor)
     * 26.1: vec.scale(factor)
     */
    public LzVec3 scale(double factor) {
        return new LzVec3(vec.multiply(factor, factor, factor));
    }

    /** Returns the unit vector in the same direction. */
    public LzVec3 normalize() {
        return new LzVec3(vec.normalize());
    }

    /** Length (magnitude) of this vector. */
    public double length() {
        return vec.length();
    }

    /** Squared length — cheaper than {@link #length()} for comparisons. */
    public double squaredLength() {
        return vec.lengthSquared();
    }

    /**
     * Euclidean distance to another vector.
     * 1.21: vec.distanceTo(other)    26.1: vec.distanceTo(other)  (stable)
     */
    public double distanceTo(LzVec3 other) {
        return vec.distanceTo(other.vec);
    }

    /** Squared distance — cheaper than {@link #distanceTo} for comparisons. */
    public double squaredDistanceTo(LzVec3 other) {
        double dx = vec.x - other.vec.x;
        double dy = vec.y - other.vec.y;
        double dz = vec.z - other.vec.z;
        return dx * dx + dy * dy + dz * dz;
    }

    /**
     * Dot product with another vector.
     * 1.21: vec.dotProduct(other)    26.1: vec.dot(other)
     */
    public double dot(LzVec3 other) {
        return vec.dotProduct(other.vec);
    }

    /**
     * Cross product with another vector.
     * 1.21: vec.crossProduct(other)    26.1: vec.cross(other)
     */
    public LzVec3 cross(LzVec3 other) {
        return new LzVec3(vec.crossProduct(other.vec));
    }

    /**
     * Linear interpolation between this and {@code other}.
     * {@code t = 0} returns this; {@code t = 1} returns other.
     */
    public LzVec3 lerp(LzVec3 other, double t) {
        return LzVec3.of(
            vec.x + (other.vec.x - vec.x) * t,
            vec.y + (other.vec.y - vec.y) * t,
            vec.z + (other.vec.z - vec.z) * t
        );
    }

    /** Returns the underlying MC Vec3d. */
    public Vec3d mc() { return vec; }

    // ── Object ───────────────────────────────────────────────────────────────

    @Override
    public String toString() { return "(" + x() + ", " + y() + ", " + z() + ")"; }

    @Override
    public boolean equals(Object o) { return o instanceof LzVec3 other && vec.equals(other.vec); }

    @Override
    public int hashCode() { return vec.hashCode(); }
}
