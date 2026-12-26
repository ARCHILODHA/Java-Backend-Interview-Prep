import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(20);

        System.out.println(numbers);

        System.out.println(numbers.get(1));

        numbers.set(1, 50);

        numbers.remove(Integer.valueOf(30));

        System.out.println(numbers);

        System.out.println(numbers.size());
    }
}
