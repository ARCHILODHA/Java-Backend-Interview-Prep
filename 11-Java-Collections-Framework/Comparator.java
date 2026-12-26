import java.util.ArrayList;
import java.util.Comparator;

public class ComparatorExample {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(40);
        list.add(10);
        list.add(30);
        list.add(20);

        list.sort(Comparator.reverseOrder());

        System.out.println(list);
    }
}
