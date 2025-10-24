package Abstraction;

public class Triangle extends Shape {

    double base;
    double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    // Abstract method must be implemented by its children...
    @Override
    double area() {
        return 0.5 * base * height;
    }
}
