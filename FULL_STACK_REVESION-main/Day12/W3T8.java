
import java.util.Scanner;

class Patient {
    private int patientId;
    private String name;
    private int age;
    private String disease;
    private double consultationFee;

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age > 0 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Invalid Age");
            this.age = 0;
        }
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public void setConsultationFee(double consultationFee) {
        if (consultationFee >= 0) {
            this.consultationFee = consultationFee;
        } else {
            System.out.println("Invalid Consultation Fee");
            this.consultationFee = 0;
        }
    }

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDisease() {
        return disease;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    void displayPatientInfo() {
        System.out.println("\n----- Patient Details -----");
        System.out.println("Patient ID: " + getPatientId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Disease: " + getDisease());
        System.out.println("Consultation Fee: " + getConsultationFee());
    }
}

public class W3T8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Patient p = new Patient();

        System.out.print("Enter Patient ID: ");
        p.setPatientId(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        p.setName(sc.nextLine());

        System.out.print("Enter Patient Age: ");
        p.setAge(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Disease: ");
        p.setDisease(sc.nextLine());

        System.out.print("Enter Consultation Fee: ");
        p.setConsultationFee(sc.nextDouble());

        p.displayPatientInfo();

        sc.close();
    }
}
