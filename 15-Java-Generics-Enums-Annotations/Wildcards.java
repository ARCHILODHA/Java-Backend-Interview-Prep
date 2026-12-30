import java.util.*;

public class Wildcards {

    public static void display(List<?> list) {

        for (Object value : list) {
            System.out.println(value);
        }
    }

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Aman", "Rahul");
        List<Integer> numbers = Arrays.asList(10, 20, 30);

        display(names);
        display(numbers);
    }
}
