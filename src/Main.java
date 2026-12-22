public class Main {
    public static void main(String[] args) {
        Researcher r = new Researcher("Ananya", 23, "CS101", "M.Tech CSE", "Machine Learning");
        System.out.println("\n--- Complete Profile ---");
        r.printProfile();

        System.out.println("\n--- Invalid age test ---");
        try {
            new Researcher("Ravi", -5, "CS102", "M.Tech CSE", "Networks");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
