package Composition;

public class Main {
    public static void main(String[] args) {

        Car car = new Car("BMW", "V8", 2020);
        System.out.println("Car model: " + car.model);
        System.out.println("Engine type: " + car.engine.type);
        System.out.println("Manufacture year: " + car.year);
        car.start();

    }
}
