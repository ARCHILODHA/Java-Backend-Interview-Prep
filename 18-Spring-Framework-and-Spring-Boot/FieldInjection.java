import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
class OrderService {

    @Autowired
    private NotificationService notificationService;

    public void placeOrder() {

        System.out.println("Order placed");

        notificationService.sendNotification();
    }
}
