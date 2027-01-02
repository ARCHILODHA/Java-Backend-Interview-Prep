import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

interface Notification {
    void send();
}

@Component("emailNotification")
class EmailNotification implements Notification {

    public void send() {
        System.out.println("Email notification sent");
    }
}

@Component("smsNotification")
class SMSNotification implements Notification {

    public void send() {
        System.out.println("SMS notification sent");
    }
}

@Service
class NotificationService {

    private final Notification notification;

    public NotificationService(
            @Qualifier("emailNotification")
            Notification notification) {

        this.notification = notification;
    }

    public void notifyUser() {
        notification.send();
    }
}
