import java.util.concurrent.*;

public class FutureExample {
    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<Integer> future = executor.submit(() -> {

            Thread.sleep(1000);

            return 50;
        });

        System.out.println("Task submitted");

        System.out.println("Result: " + future.get());

        executor.shutdown();
    }
}
