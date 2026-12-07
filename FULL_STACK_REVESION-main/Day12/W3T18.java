
import java.util.Scanner;

class EmployeeBonus {

    double calculateBonus(double salary, int rating) {
        if (rating == 5)
            return salary * 0.20;
        else if (rating == 4)
            return salary * 0.15;
        else if (rating == 3)
            return salary * 0.10;
        else if (rating == 2)
            return salary * 0.05;
        else
            return 0;
    }

    double calculateBonus(double salary, int experience) {
        if (experience >= 10)
            return salary * 0.20;
        else if (experience >= 5)
            return salary * 0.15;
        else if (experience >= 2)
            return salary * 0.10;
        else
            return salary * 0.05;
    }

    double calculateBonus(double salary, int rating, int experience) {
        double bonus = calculateBonus(salary, rating);

        if (experience >= 5)
            bonus += salary * 0.05;

        return bonus;
    }
}

public class W3T18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        EmployeeBonus emp = new EmployeeBonus();

        System.out.print("Enter employee salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter performance rating (1-5): ");
        int rating = sc.nextInt();

        System.out.print("Enter years of experience: ");
        int experience = sc.nextInt();

        System.out.println("Bonus based on performance rating: " +
                emp.calculateBonus(salary, rating));

        System.out.println("Bonus based on experience: " +
                emp.calculateBonus(salary, experience));

        System.out.println("Bonus based on rating and experience: " +
                emp.calculateBonus(salary, rating, experience));

        sc.close();
    }
}
