package school;

class Student extends Person {
    protected String course;

    Student(String name, String course) {
        super(name);
        this.course = course;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Course: " + course);
    }

    static void staticMethod() {
        System.out.println("Static method in Student (method hiding)");
    }
}