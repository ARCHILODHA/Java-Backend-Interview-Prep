public class ThrowKeyword {
    public static void main(String[] args) {

        int age = 16;

        if (age < 18) {
            throw new IllegalArgumentException("Not eligible to vote");
        }

        System.out.println("Eligible to vote");
    }
}
