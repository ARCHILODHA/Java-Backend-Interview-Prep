import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamExample {
    public static void main(String[] args) {

        try (
            FileInputStream input = new FileInputStream("input.jpg");
            FileOutputStream output = new FileOutputStream("copy.jpg")
        ) {

            int data;

            while ((data = input.read()) != -1) {
                output.write(data);
            }

            System.out.println("File copied successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
