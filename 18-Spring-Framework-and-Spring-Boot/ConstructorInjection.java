import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
class DatabaseService {

    public void connect() {
        System.out.println("Database connected");
    }
}

@Service
class UserService {

    private final DatabaseService databaseService;

    public UserService(DatabaseService databaseService) {
        this.databaseService = databaseService;
    }

    public void getUser() {
        databaseService.connect();
        System.out.println("Fetching user");
    }
}
