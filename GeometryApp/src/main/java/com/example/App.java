package com.example;

import com.example.geometry.Circle;
import com.example.geometry.Rectangle;
import com.example.geometry.Triangle;
import com.example.threeD.Cube;
import com.example.threeD.Sphere;
import com.example.utils.ShapeComparator;
import com.example.utils.UnitConverter;

public class App {
    public static void main(String[] args) {
        Circle circle = new Circle(5);
        Rectangle rectangle = new Rectangle(4, 6);
        Triangle triangle = new Triangle(3, 4, 5);

        System.out.printf("Circle: area=%.4f, perimeter=%.4f%n", circle.getArea(), circle.getPerimeter());
        System.out.printf("Rectangle: area=%.4f, perimeter=%.4f%n", rectangle.getArea(), rectangle.getPerimeter());
        System.out.printf("Triangle: area=%.4f, perimeter=%.4f%n", triangle.getArea(), triangle.getPerimeter());

        int comparison = ShapeComparator.compareAreas(circle.getArea(), rectangle.getArea());
        if (comparison > 0) {
            System.out.println("Circle is larger than Rectangle by area.");
        } else if (comparison < 0) {
            System.out.println("Rectangle is larger than Circle by area.");
        } else {
            System.out.println("Circle and Rectangle have equal areas.");
        }

        System.out.println("150 cm in meters: " + UnitConverter.cmToM(150));
        System.out.println("2 meters in cm: " + UnitConverter.mToCm(2));

        Cube cube = new Cube(3);
        Sphere sphere = new Sphere(5);

        System.out.println(cube);
        System.out.println("Cube space diagonal: " + cube.getSpaceDiagonal());

        System.out.println(sphere);
        System.out.println("Sphere diameter: " + sphere.getDiameter());
    }
}
