package com.example;

public class RectangleAreaCalculator {
    public double calculateArea(double width, double height) {
        if (width < 0 || height < 0) {
            throw new IllegalArgumentException("Dimensions cannot be negative");
        }
        return width * height;
    }
}
