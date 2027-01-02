interface Engine {

    void start();
}

class PetrolEngine implements Engine {

    public void start() {
        System.out.println("Petrol engine started");
    }
}

class Car {

    private Engine engine;

    Car(Engine engine) {
        this.engine = engine;
    }

    void drive() {
        engine.start();
        System.out.println("Car is running");
    }
}
