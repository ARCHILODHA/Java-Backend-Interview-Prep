import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWriterExample {
    public static void main(String[] args) {

        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter("output.txt"))) {

            bw.write("Java Backend Development");
            bw.newLine();
            bw.write("Learning Java I/O");

            System.out.println("File written successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
