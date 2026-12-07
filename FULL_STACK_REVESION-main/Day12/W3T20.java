class W3T20 {

    static class Payment {
        void processPayment() {
            System.out.println("Processing Payment");
        }
    }

    static class UPIPayment extends Payment {
        String upiId;

        UPIPayment(String upiId) {
            this.upiId = upiId;
        }

        void processPayment() {
            System.out.println("UPI ID: " + upiId);
            System.out.println("UPI Payment Successful");
        }
    }

    static class CardPayment extends Payment {
        String cardNumber;

        CardPayment(String cardNumber) {
            this.cardNumber = cardNumber;
        }

        void processPayment() {
            System.out.println("Card Number: " + cardNumber);
            System.out.println("Card Payment Successful");
        }
    }

    static class NetBankingPayment extends Payment {
        String bankName;

        NetBankingPayment(String bankName) {
            this.bankName = bankName;
        }

        void processPayment() {
            System.out.println("Bank Name: " + bankName);
            System.out.println("Net Banking Payment Successful");
        }
    }

    public static void main(String[] args) {

        Payment p;

        p = new UPIPayment("thoufiq@upi");
        p.processPayment();

        p = new CardPayment("1234567890123456");
        p.processPayment();

        p = new NetBankingPayment("SBI");
        p.processPayment();
    }
}