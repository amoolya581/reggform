// App.java
import java.util.Scanner;

class Calculator {
    int a, b;

    // Parameterized constructor
    Calculator(int a, int b) {
        this.a = a;
        this.b = b;
    }

    // Method to perform addition
    int add() {
        return a + b;
    }

    // Method to perform multiplication
    int multiply() {
        return a * b;
    }
}

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first value: ");
        int a = sc.nextInt();

        System.out.print("Enter second value: ");
        int b = sc.nextInt();

        // Create Calculator object with parameterized constructor
        Calculator calc = new Calculator(a, b);

        // Display results
        System.out.println("Sum: " + calc.add());
        System.out.println("Multiplication: " + calc.multiply());

        sc.close();
    }
}
