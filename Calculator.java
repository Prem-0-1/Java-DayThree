import java.util.Scanner;

class Calculator {
    int a, b;

    // Parameterized constructor
    Calculator(int a, int b) {
        this.a = a;
        this.b = b;
    }

    void calculate(int choice) {
        switch (choice) {
            case 1:
                System.out.println("Sum = " + (a + b));
                break;
            case 2:
                System.out.println("Multiplication = " + (a * b));
                break;
            case 3:
                if (b != 0)
                    System.out.println("Division = " + (a / b));
                else
                    System.out.println("Division by zero not allowed");
                break;
            case 4:
                System.out.println("Subtraction = " + (a - b));
                break;
            default:
                System.out.println("Invalid Choice");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("1. Sum");
        System.out.println("2. Multiplication");
        System.out.println("3. Division");
        System.out.println("4. Subtraction");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        Calculator c = new Calculator(a, b);
        c.calculate(choice);
    }
}
