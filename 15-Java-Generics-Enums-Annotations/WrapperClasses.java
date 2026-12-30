public class WrapperClasses {
    public static void main(String[] args) {

        int a = 10;
        Integer obj = Integer.valueOf(a);

        double b = 20.5;
        Double obj2 = Double.valueOf(b);

        char c = 'A';
        Character obj3 = Character.valueOf(c);

        System.out.println(obj);
        System.out.println(obj2);
        System.out.println(obj3);
    }
}
