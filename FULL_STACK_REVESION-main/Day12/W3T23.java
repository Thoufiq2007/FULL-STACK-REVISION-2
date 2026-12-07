class W3T23 {

    interface PaymentGateway {
        void makePayment();
        void refundPayment();
    }

    static class UPI implements PaymentGateway {
        public void makePayment() {
            System.out.println("UPI Payment Successful");
            System.out.println("Transaction ID: UPI123");
        }

        public void refundPayment() {
            System.out.println("UPI Refund Successful");
        }
    }

    static class CreditCard implements PaymentGateway {
        public void makePayment() {
            System.out.println("Credit Card Payment Successful");
            System.out.println("Transaction ID: CC123");
        }

        public void refundPayment() {
            System.out.println("Credit Card Refund Successful");
        }
    }

    static class DebitCard implements PaymentGateway {
        public void makePayment() {
            System.out.println("Debit Card Payment Successful");
            System.out.println("Transaction ID: DC123");
        }

        public void refundPayment() {
            System.out.println("Debit Card Refund Successful");
        }
    }

    public static void main(String[] args) {

        PaymentGateway p;

        p = new UPI();
        p.makePayment();
        p.refundPayment();

        p = new CreditCard();
        p.makePayment();
        p.refundPayment();

        p = new DebitCard();
        p.makePayment();
        p.refundPayment();
    }
}