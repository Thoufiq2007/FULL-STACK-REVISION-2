class W3T25 {

    static abstract class LeaveManagement {
        abstract int calculateLeaveBalance();

        void displayLeaveDetails() {
            System.out.println("Remaining Leave Balance: " + calculateLeaveBalance());
        }
    }

    static class PermanentEmployee extends LeaveManagement {
        int leaveTaken;

        PermanentEmployee(int leaveTaken) {
            this.leaveTaken = leaveTaken;
        }

        int calculateLeaveBalance() {
            return 24 - leaveTaken;
        }
    }

    static class ContractEmployee extends LeaveManagement {
        int leaveTaken;

        ContractEmployee(int leaveTaken) {
            this.leaveTaken = leaveTaken;
        }

        int calculateLeaveBalance() {
            return 12 - leaveTaken;
        }
    }

    public static void main(String[] args) {

        LeaveManagement l;

        l = new PermanentEmployee(5);
        System.out.println("Permanent Employee:");
        l.displayLeaveDetails();

        l = new ContractEmployee(3);
        System.out.println("Contract Employee:");
        l.displayLeaveDetails();
    }
}