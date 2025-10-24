package Composition;

public class Car {
    String model;
    Engine engine;
    int year;

    Car(String model, String engineType, int year) {
        this.model = model;
        this.engine = new Engine(engineType);
        this.year = year;
    }

    void start() {
        System.out.println(this.model + " is starting");
        this.engine.start();
    }
}
