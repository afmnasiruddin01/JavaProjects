package Abstraction;

public class Main {
    public static void main(String[] args) {
        // Abstract class can not be instansitated..

        Circle circle = new Circle(5);
        Triangle triangle = new Triangle(4, 3);
        Rectangle rectangle = new Rectangle(3, 6);
        circle.display();

        System.out.println(circle.area());
        System.out.println(triangle.area());
        System.out.println(rectangle.area());

    }
}
