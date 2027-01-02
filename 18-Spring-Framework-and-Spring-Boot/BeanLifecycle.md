import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import org.springframework.stereotype.Component;

@Component
public class DatabaseConnection {

    @PostConstruct
    public void initialize() {
        System.out.println("Bean initialized");
    }

    public void connect() {
        System.out.println("Database connected");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("Bean destroyed");
    }
}
