import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
class PaymentService {

    private NotificationService notificationService;

    @Autowired
    public void setNotificationService(
            NotificationService notificationService) {

        this.notificationService = notificationService;
    }

    public void makePayment() {

        System.out.println("Payment successful");

        notificationService.sendNotification();
    }
}
