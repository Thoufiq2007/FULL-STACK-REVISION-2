import java.util.Scanner;

public class Email {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        if (email.contains("@") &&
            email.indexOf("@") > 0 &&
            email.indexOf("@") == email.lastIndexOf("@") &&
            email.indexOf(".") > email.indexOf("@") + 1 &&
            email.lastIndexOf(".") < email.length() - 1 &&
            !email.contains(" ")) {
            System.out.println("Valid Email");
        } else {
            System.out.println("Invalid Email");
        }
    }
}