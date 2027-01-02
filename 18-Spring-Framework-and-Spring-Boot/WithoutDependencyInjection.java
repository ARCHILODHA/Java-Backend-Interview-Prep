class Database {

    void connect() {
        System.out.println("Database connected");
    }
}

class UserService {

    Database database = new Database();

    void getUser() {
        database.connect();
        System.out.println("Fetching user");
    }
}

public class WithoutDependencyInjection {

    public static void main(String[] args) {

        UserService service = new UserService();

        service.getUser();
    }
}
