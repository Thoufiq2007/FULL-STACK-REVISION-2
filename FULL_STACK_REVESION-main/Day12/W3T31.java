import java.util.ArrayList;

class W3T31 {

    static class Employee {
        private int id;
        private String name;

        Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }
    }

    static class Project {
        private String projectName;
        private int duration;
        private String status;

        Project(String projectName, int duration, String status) {
            this.projectName = projectName;
            this.duration = duration;
            this.status = status;
        }

        public String getProjectName() {
            return projectName;
        }

        public int getDuration() {
            return duration;
        }

        public String getStatus() {
            return status;
        }
    }

    static class Team {
        private ArrayList<Employee> members = new ArrayList<>();

        void addEmployee(Employee e) {
            for (Employee emp : members) {
                if (emp.getId() == e.getId()) {
                    System.out.println("Employee already allocated!");
                    return;
                }
            }

            members.add(e);
            System.out.println(e.getName() + " allocated successfully");
        }

        void displayTeam() {
            for (Employee e : members) {
                System.out.println(e.getId() + " - " + e.getName());
            }
        }
    }

    static class ProjectManager extends Employee {
        private Project project;
        private Team team;

        ProjectManager(int id, String name, Project project) {
            super(id, name);
            this.project = project;
            this.team = new Team();
        }

        void allocateEmployee(Employee e) {
            team.addEmployee(e);
        }

        void displayReport() {
            System.out.println("\nProject Allocation Report");
            System.out.println("Manager: " + getName());
            System.out.println("Project: " + project.getProjectName());
            System.out.println("Duration: " + project.getDuration() + " months");
            System.out.println("Status: " + project.getStatus());
            System.out.println("Team Members:");

            team.displayTeam();
        }
    }

    public static void main(String[] args) {

        Project p = new Project("Online Shopping System", 6, "In Progress");

        ProjectManager manager = new ProjectManager(101, "Thoufiq", p);

        Employee e1 = new Employee(102, "Rahul");
        Employee e2 = new Employee(103, "Arun");
        Employee e3 = new Employee(104, "Kiran");

        manager.allocateEmployee(e1);
        manager.allocateEmployee(e2);
        manager.allocateEmployee(e3);

        manager.allocateEmployee(e1);

        manager.displayReport();
    }
}