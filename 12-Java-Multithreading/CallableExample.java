import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class CallableExample {
    public static void main(String[] args) throws Exception {

        Callable<Integer> task = () -> {
            return 100;
        };

        FutureTask<Integer> future = new FutureTask<>(task);

        Thread t1 = new Thread(future);

        t1.start();

        System.out.println(future.get());
    }
}
