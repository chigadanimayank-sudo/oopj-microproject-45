/** Level 3: a Student with a research area. */
public class Researcher extends Student {
    private final String researchArea;

    public Researcher(String name, int age, String rollNo, String course, String researchArea) {
        super(name, age, rollNo, course); // initialise the Student part first
        this.researchArea = researchArea;
        System.out.println("Researcher constructor called");
    }

    @Override
    public void printProfile() {
        super.printProfile();
        System.out.println("Research Area : " + researchArea);
    }
}
