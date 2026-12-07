import java.util.ArrayList;

class W3T29 {

    static class MenuItem {
        private String name;
        private double price;

        MenuItem(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }
    }

    static class Customer {
        private String name;

        Customer(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    static class Order {
        private Customer customer;
        private ArrayList<MenuItem> items = new ArrayList<>();

        Order(Customer customer) {
            this.customer = customer;
        }

        void addItem(MenuItem item) {
            items.add(item);
        }

        double calculateTotal() {
            double total = 0;

            for (MenuItem item : items) {
                total += item.getPrice();
            }

            return total;
        }

        double calculateDiscount() {
            double total = calculateTotal();

            if (total >= 500) {
                return total * 0.10;
            }

            return 0;
        }

        void displayOrder() {
            System.out.println("Customer Name: " + customer.getName());

            for (MenuItem item : items) {
                System.out.println(item.getName() + " - Rs." + item.getPrice());
            }

            double total = calculateTotal();
            double discount = calculateDiscount();

            System.out.println("Total Bill: Rs." + total);
            System.out.println("Discount: Rs." + discount);
            System.out.println("Final Bill: Rs." + (total - discount));
        }
    }

    static class Restaurant {
        private ArrayList<MenuItem> menu = new ArrayList<>();

        void addMenuItem(MenuItem item) {
            menu.add(item);
        }

        void displayMenu() {
            System.out.println("Restaurant Menu:");

            for (MenuItem item : menu) {
                System.out.println(item.getName() + " - Rs." + item.getPrice());
            }
        }
    }

    public static void main(String[] args) {

        Restaurant restaurant = new Restaurant();

        MenuItem m1 = new MenuItem("Pizza", 300);
        MenuItem m2 = new MenuItem("Burger", 150);
        MenuItem m3 = new MenuItem("Juice", 100);

        restaurant.addMenuItem(m1);
        restaurant.addMenuItem(m2);
        restaurant.addMenuItem(m3);

        restaurant.displayMenu();

        Customer c = new Customer("Thoufiq");

        Order order = new Order(c);

        order.addItem(m1);
        order.addItem(m2);
        order.addItem(m3);

        System.out.println("\nOrder Details:");
        order.displayOrder();
    }
}
