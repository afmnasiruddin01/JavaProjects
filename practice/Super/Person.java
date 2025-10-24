package Super;

public class Person {
    String frist;
    String last;

    Person(String frist, String last) {
        this.frist = frist;
        this.last = last;
    }

    void showName() {
        System.out.println(frist + " " + last);
    }
}
