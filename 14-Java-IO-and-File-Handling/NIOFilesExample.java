import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class NIOFilesExample {
    public static void main(String[] args) {

        Path path = Path.of("nio-example.txt");

        try {

            Files.writeString(path, "Learning Java NIO");

            String content = Files.readString(path);

            System.out.println(content);

            System.out.println("File exists: " +
                    Files.exists(path));

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
