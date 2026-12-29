import java.io.FileWriter;
import java.io.IOException;

public class AppendFile {
    public static void main(String[] args) {

        try (FileWriter writer = new FileWriter("example.txt", true)) {

            writer.write("\nThis is appended content.");

            System.out.println("Data appended successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
