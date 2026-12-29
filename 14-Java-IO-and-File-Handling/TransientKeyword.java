import java.io.*;

class Student implements Serializable {

    int id;
    String name;
    transient String password;

    Student(int id, String name, String password) {
        this.id = id;
        this.name = name;
        this.password = password;
    }
}

public class TransientKeyword {
    public static void main(String[] args) {

        Student student =
                new Student(1, "Aman", "secret123");

        try {
            ObjectOutputStream output =
                    new ObjectOutputStream(
                            new FileOutputStream("student.ser"));

            output.writeObject(student);
            output.close();

            ObjectInputStream input =
                    new ObjectInputStream(
                            new FileInputStream("student.ser"));

            Student result = (Student) input.readObject();

            System.out.println(result.id);
            System.out.println(result.name);
            System.out.println(result.password);

            input.close();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
