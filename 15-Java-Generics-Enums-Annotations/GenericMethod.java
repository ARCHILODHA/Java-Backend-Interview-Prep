public class GenericMethod {

    public static <T> void display(T value) {
        System.out.println(value);
    }

    public static void main(String[] args) {

        display("Hello Java");
        display(100);
        display(20.5);
    }
}
