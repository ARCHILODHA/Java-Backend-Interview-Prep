public class TernaryOperator {

    public static void main(String[] args) {

        int a = 25;
        int b = 40;

        int largest = (a > b) ? a : b;

        System.out.println("Largest Number: " + largest);

        int number = 15;

        String result = (number % 2 == 0) ? "Even" : "Odd";

        System.out.println(result);

    }
}
