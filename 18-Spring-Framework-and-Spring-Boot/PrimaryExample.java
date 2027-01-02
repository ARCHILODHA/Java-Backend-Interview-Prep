import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

interface Payment {
    void pay();
}

@Component
@Primary
class UpiPayment implements Payment {

    public void pay() {
        System.out.println("UPI payment");
    }
}

@Component
class CardPayment implements Payment {

    public void pay() {
        System.out.println("Card payment");
    }
}
