class W3T28 {

    static class Person {
        String name;
        int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }

    static class Doctor extends Person {
        String specialization;

        Doctor(String name, int age, String specialization) {
            super(name, age);
            this.specialization = specialization;
        }
    }

    static class Patient extends Person {
        String disease;

        Patient(String name, int age, String disease) {
            super(name, age);
            this.disease = disease;
        }
    }

    static class Appointment {
        Doctor doctor;
        Patient patient;
        String date;
        double consultationFee;
        boolean booked;

        Appointment(Doctor doctor, Patient patient, String date, double consultationFee) {
            this.doctor = doctor;
            this.patient = patient;
            this.date = date;
            this.consultationFee = consultationFee;
            this.booked = false;
        }

        void bookAppointment() {
            if (!booked) {
                booked = true;
                System.out.println("Appointment Booked Successfully");
            } else {
                System.out.println("Appointment Slot Already Booked!");
            }
        }

        void displayDetails() {
            System.out.println("Doctor Name: " + doctor.name);
            System.out.println("Specialization: " + doctor.specialization);
            System.out.println("Patient Name: " + patient.name);
            System.out.println("Patient Disease: " + patient.disease);
            System.out.println("Appointment Date: " + date);
            System.out.println("Consultation Fee: " + consultationFee);
        }
    }

    public static void main(String[] args) {

        Doctor d = new Doctor("Dr. Kumar", 40, "Cardiologist");
        Patient p = new Patient("Thoufiq", 20, "Fever");

        Appointment a = new Appointment(d, p, "10-12-2026", 500);

        a.bookAppointment();
        a.displayDetails();

        a.bookAppointment();
    }
}