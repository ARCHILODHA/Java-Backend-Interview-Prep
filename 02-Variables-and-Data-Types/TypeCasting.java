public class TypeCasting {

    public static void main(String[] args) {

        // Widening Casting
        int number = 100;

        double converted = number;

        System.out.println("Widening: " + converted);

        // Narrowing Casting
        double price = 99.99;

        int convertedPrice = (int) price;

        System.out.println("Narrowing: " + convertedPrice);
    }
}
