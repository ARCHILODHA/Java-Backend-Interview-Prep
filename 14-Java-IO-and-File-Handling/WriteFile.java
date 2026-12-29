import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    public static void main(String[] args) {

        try (FileWriter writer = new FileWriter("example.txt")) {

            writer.write("Hello Java!");
            writer.write("\nLearning Java File Handling.");

            System.out.println("Data written successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
