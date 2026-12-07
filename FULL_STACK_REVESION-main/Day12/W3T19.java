class W3T19 {

    static class Notification {
        void sendNotification() {
            System.out.println("Sending Notification");
        }
    }

    static class EmailNotification extends Notification {
        void sendNotification() {
            System.out.println("Sending Email Notification");
        }
    }

    static class SMSNotification extends Notification {
        void sendNotification() {
            System.out.println("Sending SMS Notification");
        }
    }

    static class PushNotification extends Notification {
        void sendNotification() {
            System.out.println("Sending Push Notification");
        }
    }

    public static void main(String[] args) {

        Notification n;

        n = new EmailNotification();
        n.sendNotification();

        n = new SMSNotification();
        n.sendNotification();

        n = new PushNotification();
        n.sendNotification();
    }
}