import java.util.*;

class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class Records {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> list = new ArrayList<>();
        HashMap<Integer, Student> map = new HashMap<>();

        int choice;

        do {
            System.out.println("\n1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Display Students");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    if (map.containsKey(id)) {
                        System.out.println("Student ID already exists");
                        break;
                    }

                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    Student s = new Student(id, name, marks);
                    list.add(s);
                    map.put(id, s);

                    System.out.println("Student added");
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();

                    if (map.containsKey(id)) {
                        map.get(id).display();
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();

                    if (map.containsKey(id)) {
                        sc.nextLine();
                        System.out.print("Enter New Name: ");
                        name = sc.nextLine();

                        System.out.print("Enter New Marks: ");
                        marks = sc.nextInt();

                        map.get(id).name = name;
                        map.get(id).marks = marks;

                        System.out.println("Student updated");
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();

                    if (map.containsKey(id)) {
                        Student st = map.remove(id);
                        list.remove(st);
                        System.out.println("Student deleted");
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 5:
                    if (list.isEmpty()) {
                        System.out.println("No student records");
                    } else {
                        for (Student st : list) {
                            st.display();
                            System.out.println();
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);
    }
}