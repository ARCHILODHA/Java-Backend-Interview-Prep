import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface MyAnnotation {
    String value();
}

class Demo {

    @MyAnnotation("Important Method")
    public void show() {
        System.out.println("Hello Java");
    }
}

public class CustomAnnotation {
    public static void main(String[] args) {

        Demo obj = new Demo();

        obj.show();
    }
}
