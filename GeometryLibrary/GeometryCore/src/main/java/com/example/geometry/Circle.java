package com.example.geometry;

public class Circle {
    private final double radius;

    public Circle(double radius) {
        if (radius < 0) throw new IllegalArgumentException("radius must be >= 0");
        this.radius = radius;
    }

    public double getRadius() { return radius; }
    public double getArea() { return Math.PI * radius * radius; }
    public double getPerimeter() { return 2 * Math.PI * radius; }

    @Override
    public String toString() {
        return "Circle{r=" + radius + ", area=" + getArea() + ", perimeter=" + getPerimeter() + "}";
    }
}
