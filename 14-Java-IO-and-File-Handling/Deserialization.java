import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.lang.ClassNotFoundException;

public class Deserialization {
    public static void main(String[] args) {

        try (
            FileInputStream file =
                    new FileInputStream("user.ser");

            ObjectInputStream input =
                    new ObjectInputStream(file)
        ) {

            User user = (User) input.readObject();

            System.out.println("ID: " + user.id);
            System.out.println("Name: " + user.name);

        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
