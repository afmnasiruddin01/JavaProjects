package Composition;

public class Engine {
    String type;

    Engine(String typeEngine) {
        this.type = typeEngine;
    }

    void start() {
        System.out.println(this.type + "is starting");
    }
}
