package constructor;

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("Nasir", 40, 3.2);
        Student student2 = new Student("Parvin", 35, 3.8);

        System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student1.gpa);
        System.out.println(student1.isEnrolled);
        student1.study();
        System.out.println(student2.name);
        System.out.println(student2.age);
        System.out.println(student2.gpa);
        System.out.println(student2.isEnrolled);
        student2.study();

    }
}