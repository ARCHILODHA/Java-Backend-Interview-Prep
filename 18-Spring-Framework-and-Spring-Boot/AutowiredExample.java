import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
class EngineService {

    public void start() {
        System.out.println("Engine started");
    }
}

@Component
class VehicleService {

    private final EngineService engineService;

    @Autowired
    public VehicleService(EngineService engineService) {
        this.engineService = engineService;
    }

    public void drive() {
        engineService.start();
    }
}
