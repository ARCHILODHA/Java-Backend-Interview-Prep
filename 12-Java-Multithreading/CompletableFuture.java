import java.util.concurrent.*;

public class CompletableFutureExample {
    public static void main(String[] args) {

        CompletableFuture<Integer> future =
            CompletableFuture.supplyAsync(() -> 10);

        future.thenApply(result -> result * 2)
              .thenAccept(result ->
                  System.out.println(result)
              )
              .join();
    }
}
