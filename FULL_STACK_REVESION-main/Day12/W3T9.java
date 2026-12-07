
import java.util.Scanner;

class MobileRecharge {
    private String mobileNumber;
    private String operator;
    private double rechargeAmount;
    private int validity;

    MobileRecharge(String mobileNumber, String operator) {
        this.mobileNumber = mobileNumber;
        this.operator = operator;
        this.rechargeAmount = 0;
        this.validity = 0;
    }

    boolean validateMobileNumber() {
        return mobileNumber.matches("[6-9][0-9]{9}");
    }

    void recharge(double amount, int days) {
        if (!validateMobileNumber()) {
            System.out.println("Invalid Mobile Number");
        } else if (amount <= 0 || days <= 0) {
            System.out.println("Invalid Recharge Amount or Validity");
        } else {
            rechargeAmount = amount;
            validity = days;

            System.out.println("\n----- Recharge Successful -----");
            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Operator: " + operator);
            System.out.println("Recharge Amount: " + rechargeAmount);
            System.out.println("Validity: " + validity + " Days");
        }
    }
}

public class W3T9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Mobile Number: ");
        String mobile = sc.nextLine();

        System.out.print("Enter Operator: ");
        String operator = sc.nextLine();

        MobileRecharge recharge = new MobileRecharge(mobile, operator);

        System.out.print("Enter Recharge Amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter Validity in Days: ");
        int days = sc.nextInt();

        recharge.recharge(amount, days);

        sc.close();
    }
}
