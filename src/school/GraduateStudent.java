package school;

class GraduateStudent extends Student {
    String researchTopic;

    GraduateStudent(String name, String course, String researchTopic) {
        super(name, course);
        this.researchTopic = researchTopic;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Research Topic: " + researchTopic);
    }
}
