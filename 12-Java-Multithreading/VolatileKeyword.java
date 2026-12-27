class SharedData {

    volatile boolean running = true;
}

public class VolatileKeyword {
    public static void main(String[] args) throws InterruptedException {

        SharedData data = new SharedData();

        Thread t1 = new Thread(() -> {

            while (data.running) {
                // Waiting for running to become false
            }

            System.out.println("Thread stopped");
        });

        t1.start();

        Thread.sleep(1000);

        data.running = false;

        t1.join();
    }
}
