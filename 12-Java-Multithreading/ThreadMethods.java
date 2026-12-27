public class ThreadMethods {
    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {

            System.out.println("Thread started");

            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Thread completed");
        });

        t1.start();

        System.out.println("Main thread");
    }
}
