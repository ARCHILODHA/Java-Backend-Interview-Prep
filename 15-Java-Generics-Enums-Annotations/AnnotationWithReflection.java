import java.lang.annotation.*;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Info {
    String description();
}

class Test {

    @Info(description = "This is a test method")
    public void display() {
        System.out.println("Display method");
    }
}

public class AnnotationWithReflection {
    public static void main(String[] args) throws Exception {

        Class<?> obj = Test.class;

        Method method = obj.getMethod("display");

        Info annotation = method.getAnnotation(Info.class);

        System.out.println(annotation.description());
    }
}
