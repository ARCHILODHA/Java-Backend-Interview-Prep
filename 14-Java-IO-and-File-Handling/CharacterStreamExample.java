import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CharacterStreamExample {
    public static void main(String[] args) {

        try (
            FileReader reader = new FileReader("input.txt");
            FileWriter writer = new FileWriter("output.txt")
        ) {

            int data;

            while ((data = reader.read()) != -1) {
                writer.write(data);
            }

            System.out.println("Text copied successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
