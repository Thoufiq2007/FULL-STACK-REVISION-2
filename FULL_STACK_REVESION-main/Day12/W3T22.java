class W3T22 {

    static abstract class Attendance {
        abstract double calculateWorkingHours();

        void displayAttendance() {
            System.out.println("Working Hours: " + calculateWorkingHours());
        }
    }

    static class OfficeAttendance extends Attendance {
        double loginTime, logoutTime;

        OfficeAttendance(double loginTime, double logoutTime) {
            this.loginTime = loginTime;
            this.logoutTime = logoutTime;
        }

        double calculateWorkingHours() {
            return logoutTime - loginTime - 1;
        }
    }

    static class RemoteAttendance extends Attendance {
        double startTime, endTime;

        RemoteAttendance(double startTime, double endTime) {
            this.startTime = startTime;
            this.endTime = endTime;
        }

        double calculateWorkingHours() {
            return endTime - startTime;
        }
    }

    public static void main(String[] args) {

        Attendance a;

        a = new OfficeAttendance(9, 18);
        System.out.println("Office Attendance Report:");
        a.displayAttendance();

        a = new RemoteAttendance(10, 17);
        System.out.println("Remote Attendance Report:");
        a.displayAttendance();
    }
}