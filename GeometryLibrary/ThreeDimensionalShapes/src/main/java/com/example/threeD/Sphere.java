package com.example.threeD;

public class Sphere {
    private final double radius;

    public Sphere(double radius) {
        if (radius < 0) throw new IllegalArgumentException("radius must be >= 0");
        this.radius = radius;
    }

    public double getRadius() { return radius; }

    public double getSurfaceArea() { return 4 * Math.PI * radius * radius; }

    public double getVolume() { return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3); }

    public double getDiameter() { return 2 * radius; }

    @Override
    public String toString() {
        return "Sphere{r=" + radius + ", d=" + getDiameter() +
                ", area=" + getSurfaceArea() + ", volume=" + getVolume() + "}";
    }
}
