import java.util.ArrayList;
import java.util.Collections;

public class CollectionSorting {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Rahul");
        names.add("Aman");
        names.add("Priya");

        Collections.sort(names);

        System.out.println(names);
    }
}
