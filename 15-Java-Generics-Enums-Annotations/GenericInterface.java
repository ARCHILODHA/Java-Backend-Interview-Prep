interface Repository<T> {
    void save(T data);
}

class UserRepository implements Repository<String> {

    public void save(String data) {
        System.out.println("Saving: " + data);
    }
}

public class GenericInterface {
    public static void main(String[] args) {

        UserRepository repository = new UserRepository();

        repository.save("Rahul");
    }
}
