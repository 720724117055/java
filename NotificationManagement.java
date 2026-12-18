class Notification {

    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {

    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotification extends Notification {
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class NotificationManagement{
    static void notifyEmployee(Notification n, String message) {
        n.sendNotification(message);
    }

    public static void main(String[] args) {

        Notification n;
        n = new EmailNotification();
        notifyEmployee(n, "Meeting at 10 AM");

        n = new SMSNotification();
        notifyEmployee(n, "Your salary has been credited");

        n = new PushNotification();
        notifyEmployee(n, "New announcement available");
    }
}
