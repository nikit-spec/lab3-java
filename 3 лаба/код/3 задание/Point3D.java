package ru.dianin.task3;

import ru.dianin.task6.Point;

public class Point3D extends Point {
    private final int z;

    public Point3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    @Override
    public boolean equals(Object other) {
        return super.equals(other) && z == ((Point3D) other).z;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + z;
    }

    @Override
    public String toString() {
        return "{" + x + ";" + y + ";" + z + "}";
    }
}
