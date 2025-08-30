package com.example.geometry;

public class Triangle {
    private final double a, b, c;

    public Triangle(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) throw new IllegalArgumentException("sides must be > 0");
        if (a + b <= c || a + c <= b || b + c <= a) throw new IllegalArgumentException("triangle inequality violated");
        this.a = a; this.b = b; this.c = c;
    }

    public double getPerimeter() { return a + b + c; }

    public double getArea() {
        double s = getPerimeter() / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
}
