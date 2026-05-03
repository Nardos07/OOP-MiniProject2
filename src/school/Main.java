package school;

public class Main {
    public static void main(String[] args) {

        //School Management System

        Student s = new Student("Nardos", "Java");
        GraduateStudent g = new GraduateStudent("Abel", "AI", "Machine Learning");
        Teacher t = new Teacher("Sara", "Math");

        s.display();
        System.out.println();

        g.display();
        System.out.println();

        t.display();
        System.out.println();

        Person.staticMethod();
        Student.staticMethod();
    }
}
