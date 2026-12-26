import java.util.HashMap;

public class HashMapExample {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Rahul");
        map.put(2, "Aman");
        map.put(3, "Priya");

        System.out.println(map);

        System.out.println(map.get(2));

        map.put(2, "Rohit");

        System.out.println(map);

        System.out.println(map.containsKey(1));
    }
}
