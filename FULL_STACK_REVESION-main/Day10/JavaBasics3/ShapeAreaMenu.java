import java.util.Scanner;

public class ShapeAreaMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Square 2.Circle 3.Rectangle 4.Trapezium");
        System.out.print("Choose shape: ");
        int ch = sc.nextInt();
        double area = 0;
        switch (ch) {
            case 1:
                System.out.print("Enter side: "); double s = sc.nextDouble();
                area = s * s; break;
            case 2:
                System.out.print("Enter radius: "); double r = sc.nextDouble();
                area = Math.PI * r * r; break;
            case 3:
                System.out.print("Enter length and breadth: "); double l = sc.nextDouble(), b = sc.nextDouble();
                area = l * b; break;
            case 4:
                System.out.print("Enter parallel sides and height: "); double x = sc.nextDouble(), y = sc.nextDouble(), h = sc.nextDouble();
                area = (x + y) * h / 2; break;
            default: System.out.println("Invalid choice."); return;
        }
        if (area < 0) System.out.println("Invalid dimensions.");
        else System.out.printf("Area: %.2f%n", area);
    }
}
