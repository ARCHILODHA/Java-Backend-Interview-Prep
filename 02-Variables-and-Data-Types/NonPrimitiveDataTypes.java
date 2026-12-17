public class NonPrimitiveDataTypes {

    public static void main(String[] args) {

        String name = "Archi";

        int[] marks = {85, 90, 95};

        System.out.println("Name: " + name);

        System.out.println("Marks:");

        for (int mark : marks) {
            System.out.println(mark);
        }
    }
}
