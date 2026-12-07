class W3T24 {

    interface VehicleControl {
        void start();
        void stop();
        void accelerate();
    }

    static class Car implements VehicleControl {
        public void start() {
            System.out.println("Car Started");
        }

        public void stop() {
            System.out.println("Car Stopped");
        }

        public void accelerate() {
            System.out.println("Car is Accelerating");
        }
    }

    static class Bike implements VehicleControl {
        public void start() {
            System.out.println("Bike Started");
        }

        public void stop() {
            System.out.println("Bike Stopped");
        }

        public void accelerate() {
            System.out.println("Bike is Accelerating");
        }
    }

    static class ElectricScooter implements VehicleControl {
        public void start() {
            System.out.println("Electric Scooter Started");
        }

        public void stop() {
            System.out.println("Electric Scooter Stopped");
        }

        public void accelerate() {
            System.out.println("Electric Scooter is Accelerating");
        }
    }

    public static void main(String[] args) {

        VehicleControl v;

        v = new Car();
        v.start();
        v.accelerate();
        v.stop();

        v = new Bike();
        v.start();
        v.accelerate();
        v.stop();

        v = new ElectricScooter();
        v.start();
        v.accelerate();
        v.stop();
    }
}