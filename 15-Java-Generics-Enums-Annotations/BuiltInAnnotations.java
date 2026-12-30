class Parent {

    void display() {
        System.out.println("Parent method");
    }
}

class Child extends Parent {

    @Override
    void display() {
        System.out.println("Child method");
    }

    @Deprecated
    void oldMethod() {
        System.out.println("Old method");
    }
}

public class BuiltInAnnotations {
    public static void main(String[] args) {

        Child obj = new Child();

        obj.display();

        obj.oldMethod();
    }
}
