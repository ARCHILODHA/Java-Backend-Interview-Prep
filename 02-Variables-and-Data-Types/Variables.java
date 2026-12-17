public class Variables {

    int age = 20;              // Instance Variable
    static String college = "Techno NJR"; // Static Variable

    public static void main(String[] args) {

        int marks = 90;        // Local Variable
        String name = "Archi";

        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);

        Variables obj = new Variables();

        System.out.println("Age: " + obj.age);
        System.out.println("College: " + college);
    }
}
