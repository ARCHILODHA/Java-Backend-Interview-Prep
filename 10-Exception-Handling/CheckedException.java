import java.io.*;

public class CheckedException {
    public static void main(String[] args) {

        try {
            FileReader file = new FileReader("test.txt");

            file.close();
        }
        catch (IOException e) {
            System.out.println("File not found or cannot be read");
        }
    }
}
