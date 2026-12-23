public class PassByValue {

    static void change(int number) {

        number = 100;

    }

    public static void main(String[] args) {

        int a = 10;

        change(a);

        System.out.println(a);

    }
}
