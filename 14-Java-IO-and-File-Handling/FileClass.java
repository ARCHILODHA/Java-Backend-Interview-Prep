import java.io.File;

public class FileClass {
    public static void main(String[] args) {

        File file = new File("example.txt");

        System.out.println("File name: " + file.getName());
        System.out.println("Exists: " + file.exists());
        System.out.println("Path: " + file.getAbsolutePath());
        System.out.println("Readable: " + file.canRead());
        System.out.println("Writable: " + file.canWrite());
    }
}
