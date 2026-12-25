import java.io.*;

public class TryWithResources {
    public static void main(String[] args) {

        try (FileReader file = new FileReader("test.txt")) {

            int data;

            while ((data = file.read()) != -1) {
                System.out.print((char) data);
            }

        }
        catch (IOException e) {
            System.out.println("File handling error");
        }
    }
}
