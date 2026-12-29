import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class Serialization {
    public static void main(String[] args) {

        User user = new User(101, "Rahul");

        try (
            FileOutputStream file =
                    new FileOutputStream("user.ser");

            ObjectOutputStream output =
                    new ObjectOutputStream(file)
        ) {

            output.writeObject(user);

            System.out.println("Object serialized successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
