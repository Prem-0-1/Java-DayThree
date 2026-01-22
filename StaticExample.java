public class StaticExample {
    static String collegeName = "Symbiosis Institute of Technology";

    static void displayCollege() { // static method
        System.out.println("College Name: " + collegeName);
    }

    public static void main(String[] args) {
        StaticExample.displayCollege();
    }
}
 