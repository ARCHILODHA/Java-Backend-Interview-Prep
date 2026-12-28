interface Vehicle {

    default void start() {
        System.out.println("Vehicle started");
    }
}

class Car implements Vehicle {
}

public class DefaultMethod {
    public static void main(String[] args) {

        Car c = new Car();

        c.start();
    }
}
