class W3T30 {

    static abstract class Insurance {
        private String insuranceName;
        private double amount;

        Insurance(String insuranceName, double amount) {
            this.insuranceName = insuranceName;
            this.amount = amount;
        }

        public String getInsuranceName() {
            return insuranceName;
        }

        public double getAmount() {
            return amount;
        }

        abstract double calculatePremium();

        void displayDetails() {
            System.out.println("Insurance Type: " + insuranceName);
            System.out.println("Insurance Amount: " + amount);
            System.out.println("Premium Amount: " + calculatePremium());
            System.out.println();
        }
    }

    static class CarInsurance extends Insurance {

        CarInsurance(double amount) {
            super("Car Insurance", amount);
        }

        double calculatePremium() {
            return getAmount() * 0.05;
        }
    }

    static class BikeInsurance extends Insurance {

        BikeInsurance(double amount) {
            super("Bike Insurance", amount);
        }

        double calculatePremium() {
            return getAmount() * 0.03;
        }
    }

    static class HealthInsurance extends Insurance {

        HealthInsurance(double amount) {
            super("Health Insurance", amount);
        }

        double calculatePremium() {
            return getAmount() * 0.08;
        }
    }

    public static void main(String[] args) {

        Insurance i;

        i = new CarInsurance(500000);
        i.displayDetails();

        i = new BikeInsurance(100000);
        i.displayDetails();

        i = new HealthInsurance(300000);
        i.displayDetails();
    }
}