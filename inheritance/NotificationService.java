class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    Notification(Notification n) {
        this.recipient = n.recipient;
        this.message = n.message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(EmailNotification e) {
        super(e);
        this.subject = e.subject;
        this.attachment = e.attachment;
    }

    void send() {
        System.out.println("\n--- Email Notification ---");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phoneNumber, int characterLimit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    SMSNotification(SMSNotification s) {
        super(s);
        this.phoneNumber = s.phoneNumber;
        this.characterLimit = s.characterLimit;
    }

    void send() {
        System.out.println("\n--- SMS Notification ---");
        System.out.println("Recipient: " + recipient);

        if (message.length() > characterLimit) {
            message = message.substring(0, characterLimit);
        }

        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Message: " + message);
        System.out.println("Character Limit: " + characterLimit);
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    PushNotification(PushNotification p) {
        super(p);
        this.deviceId = p.deviceId;
        this.priority = p.priority;
    }

    void send() {
        System.out.println("\n--- Push Notification ---");
        super.send();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

public class NotificationService {
    public static void main(String[] args) {

        String recipient = "Rahul";
        String message = "Your order has been successfully delivered";
        EmailNotification email = new EmailNotification(recipient, message,"Order Update", true);

        SMSNotification sms = new SMSNotification(recipient, message,"9876543210", 20);
        PushNotification push = new PushNotification(recipient, message,"DEVICE123", "High");

        email.send();
        sms.send();
        push.send();

        System.out.println("\n===== Resending as Copies =====");

        EmailNotification emailCopy = new EmailNotification(email);

        SMSNotification smsCopy = new SMSNotification(sms);

        PushNotification pushCopy =  new PushNotification(push);

        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}
