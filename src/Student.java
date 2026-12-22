/** Level 2: a Person who is enrolled. */
public class Student extends Person {
    private final String rollNo;
    private final String course;

    public Student(String name, int age, String rollNo, String course) {
        super(name, age); // initialise the Person part first
        this.rollNo = rollNo;
        this.course = course;
        System.out.println("Student constructor called");
    }

    @Override
    public void printProfile() {
        super.printProfile();
        System.out.println("Roll No       : " + rollNo);
        System.out.println("Course        : " + course);
    }
}
