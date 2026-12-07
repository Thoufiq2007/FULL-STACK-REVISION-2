
import java.util.Scanner;

class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    double add(int a, double b) {
        return a + b;
    }

    int multiply(int a, int b) {
        return a * b;
    }

    int multiply(int a, int b, int c) {
        return a * b * c;
    }

    double multiply(double a, double b) {
        return a * b;
    }

    double multiply(int a, double b) {
        return a * b;
    }
}

public class W3T17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Calculator cal = new Calculator();

        System.out.println("----- ADDITION -----");

        System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Addition: " + cal.add(a, b));

        System.out.print("Enter three integers: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();
        System.out.println("Addition: " + cal.add(x, y, z));

        System.out.print("Enter two double values: ");
        double d1 = sc.nextDouble();
        double d2 = sc.nextDouble();
        System.out.println("Addition: " + cal.add(d1, d2));

        System.out.print("Enter an integer and a double: ");
        int num = sc.nextInt();
        double value = sc.nextDouble();
        System.out.println("Addition: " + cal.add(num, value));

        System.out.println("\n----- MULTIPLICATION -----");

        System.out.print("Enter two integers: ");
        a = sc.nextInt();
        b = sc.nextInt();
        System.out.println("Multiplication: " + cal.multiply(a, b));

        System.out.print("Enter three integers: ");
        x = sc.nextInt();
        y = sc.nextInt();
        z = sc.nextInt();
        System.out.println("Multiplication: " + cal.multiply(x, y, z));

        System.out.print("Enter two double values: ");
        d1 = sc.nextDouble();
        d2 = sc.nextDouble();
        System.out.println("Multiplication: " + cal.multiply(d1, d2));

        System.out.print("Enter an integer and a double: ");
        num = sc.nextInt();
        value = sc.nextDouble();
        System.out.println("Multiplication: " + cal.multiply(num, value));

        sc.close();
    }
}
