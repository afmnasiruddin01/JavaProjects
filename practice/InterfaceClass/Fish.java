package InterfaceClass;

public class Fish implements Pray, Preditor {
    @Override
    public void flee() {
        System.out.println("fish is fleeing");
    }

    @Override
    public void hunt() {
        System.out.println("Fish is hunting small fish");
    }
}
