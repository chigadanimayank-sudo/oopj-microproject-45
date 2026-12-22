/** Level 1: basic personal details. */
public class Person {
    private final String name;
    private final int age;

    public Person(String name, int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive, got " + age);
        }
        this.name = name;
        this.age = age;
        System.out.println("Person constructor called");
    }

    public void printProfile() {
        System.out.println("Name          : " + name);
        System.out.println("Age           : " + age);
    }
}
