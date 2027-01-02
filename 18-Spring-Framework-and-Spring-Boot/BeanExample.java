import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

class Employee {

    public void display() {
        System.out.println("Employee Bean Created");
    }
}

@Configuration
class AppConfig {

    @Bean
    public Employee employee() {
        return new Employee();
    }
}
