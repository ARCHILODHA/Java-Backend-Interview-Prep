class MyTask implements Runnable {

    public void run() {
        System.out.println("Runnable thread is running");
    }
}

public class RunnableInterface {
    public static void main(String[] args) {

        MyTask task = new MyTask();

        Thread t1 = new Thread(task);

        t1.start();
    }
}
