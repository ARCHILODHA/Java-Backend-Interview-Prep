public class StringMethods {

    public static void main(String[] args) {

        String s = "Hello Java";

        System.out.println("Length: " + s.length());

        System.out.println("Character: " + s.charAt(0));

        System.out.println("Uppercase: " + s.toUpperCase());

        System.out.println("Lowercase: " + s.toLowerCase());

        System.out.println("Substring: " + s.substring(0, 5));

        System.out.println("Contains: " + s.contains("Java"));

        System.out.println("Replace: " + s.replace("Java", "World"));

        System.out.println("Index: " + s.indexOf("Java"));

        System.out.println("Trim: " + s.trim());

    }
}
