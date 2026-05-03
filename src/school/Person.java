package school;

class Person {
    protected String name;

    Person(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Name: " + name);
    }

    final void finalMethod() {
        System.out.println("This method cannot be overridden");
    }

    static void staticMethod() {
        System.out.println("Static method in Person");
    }
}