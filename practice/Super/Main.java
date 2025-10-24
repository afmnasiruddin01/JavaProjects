package Super;

public class Main {
    public static void main(String[] args) {
        Person p = new Person("John", "Doe");
        p.showName();

        Student s = new Student("Jane", "Smith", "XYZ University");
        s.showName();
    }
}
