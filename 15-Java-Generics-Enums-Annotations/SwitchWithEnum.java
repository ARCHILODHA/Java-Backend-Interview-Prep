enum OrderStatus {
    PLACED,
    SHIPPED,
    DELIVERED,
    CANCELLED
}

public class SwitchWithEnum {
    public static void main(String[] args) {

        OrderStatus status = OrderStatus.SHIPPED;

        switch (status) {

            case PLACED:
                System.out.println("Order placed");
                break;

            case SHIPPED:
                System.out.println("Order shipped");
                break;

            case DELIVERED:
                System.out.println("Order delivered");
                break;

            case CANCELLED:
                System.out.println("Order cancelled");
                break;
        }
    }
}
