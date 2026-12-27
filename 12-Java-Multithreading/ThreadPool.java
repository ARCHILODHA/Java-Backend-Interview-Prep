import java.util.concurrent.*;

public class ThreadPoolExample {
    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 5; i++) {

            int taskNumber = i;

            executor.submit(() -> {
                System.out.println(
                    Thread.currentThread().getName()
                    + " executing task " + taskNumber
                );
            });
        }

        executor.shutdown();
    }
}
