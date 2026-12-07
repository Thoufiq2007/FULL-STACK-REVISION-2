
import java.util.Scanner;

class Course {
    int courseId;
    String courseName;
    double courseFee;

    Course(int courseId, String courseName, double courseFee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFee = courseFee;
    }

    void displayInfo() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Course Fee: " + courseFee);
    }
}

class OnlineCourse extends Course {
    String platformName;
    int duration;

    OnlineCourse(int id, String name, double fee, String platform, int duration) {
        super(id, name, fee);
        this.platformName = platform;
        this.duration = duration;
    }

    double calculateFinalFee() {
        return courseFee + (courseFee * 0.05);
    }

    void displayInfo() {
        System.out.println("\n----- Online Course Details -----");
        super.displayInfo();
        System.out.println("Platform Name: " + platformName);
        System.out.println("Duration: " + duration + " Months");
        System.out.println("Final Fee: " + calculateFinalFee());
    }
}

class OfflineCourse extends Course {
    String classroomLocation;
    String batchTiming;

    OfflineCourse(int id, String name, double fee, String location, String timing) {
        super(id, name, fee);
        this.classroomLocation = location;
        this.batchTiming = timing;
    }

    double calculateFinalFee() {
        return courseFee + (courseFee * 0.10);
    }

    void displayInfo() {
        System.out.println("\n----- Offline Course Details -----");
        super.displayInfo();
        System.out.println("Classroom Location: " + classroomLocation);
        System.out.println("Batch Timing: " + batchTiming);
        System.out.println("Final Fee: " + calculateFinalFee());
    }
}

public class W3T14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Online Course");
        System.out.println("2. Offline Course");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course Fee: ");
        double fee = sc.nextDouble();
        sc.nextLine();

        if (choice == 1) {
            System.out.print("Enter Platform Name: ");
            String platform = sc.nextLine();

            System.out.print("Enter Duration in Months: ");
            int duration = sc.nextInt();

            OnlineCourse online = new OnlineCourse(id, name, fee, platform, duration);
            online.displayInfo();

        } else if (choice == 2) {
            System.out.print("Enter Classroom Location: ");
            String location = sc.nextLine();

            System.out.print("Enter Batch Timing: ");
            String timing = sc.nextLine();

            OfflineCourse offline = new OfflineCourse(id, name, fee, location, timing);
            offline.displayInfo();

        } else {
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
