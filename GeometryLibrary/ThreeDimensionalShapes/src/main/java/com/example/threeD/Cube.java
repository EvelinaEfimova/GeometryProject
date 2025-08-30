package com.example.threeD;

public class Cube {
    private final double side;

    public Cube(double side) {
        if (side < 0) throw new IllegalArgumentException("side must be >= 0");
        this.side = side;
    }

    public double getSide() { return side; }

    public double getSurfaceArea() { return 6 * side * side; }

    public double getVolume() { return side * side * side; }

    public double getSpaceDiagonal() { return Math.sqrt(3) * side; }

    @Override
    public String toString() {
        return "Cube{side=" + side + ", diag=" + getSpaceDiagonal() +
                ", area=" + getSurfaceArea() + ", volume=" + getVolume() + "}";
    }
}
