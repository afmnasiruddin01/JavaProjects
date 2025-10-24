package Super;

public class Student extends Person {
    String school;

    Student(String frist, String last, String school) {
        super(frist, last);
        this.school = school;
    }

    void showSchool() {
        System.out.println(school);
    }

}
