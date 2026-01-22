import java.util.Scanner;

class Details {
    String name;
    
    long prn;

    // Parameterized constructor
    Details(String name, long prn) {
        this.name = name;
        this.prn = prn;
    }

    void display() {
        System.out.println("Name   : " + name);
        System.out.println("PRN    : " + prn);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();


        System.out.print("Enter PRN: ");
        long prn = sc.nextLong();

        Details s = new Details(name, prn);
        s.display();
    }
}
