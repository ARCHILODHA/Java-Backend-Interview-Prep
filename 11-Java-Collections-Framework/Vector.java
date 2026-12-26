import java.util.Vector;

public class VectorExample {
    public static void main(String[] args) {

        Vector<Integer> v = new Vector<>();

        v.add(10);
        v.add(20);
        v.add(30);

        System.out.println(v);

        System.out.println(v.get(1));

        v.remove(0);

        System.out.println(v);
    }
}
