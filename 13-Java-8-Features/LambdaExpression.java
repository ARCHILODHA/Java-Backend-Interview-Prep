interface MyInterface {
    void display();
}

public class LambdaExpression {
    public static void main(String[] args) {

        MyInterface obj = () -> {
            System.out.println("Hello Java 8");
        };

        obj.display();
    }
}
