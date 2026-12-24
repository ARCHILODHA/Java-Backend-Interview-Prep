interface Father {

    void showFather();
}

interface Mother {

    void showMother();
}

class Child implements Father, Mother {

    public void showFather() {
        System.out.println("Father's properties");
    }

    public void showMother() {
        System.out.println("Mother's properties");
    }
}

public class InterfaceMultipleInheritance {
    public static void main(String[] args) {

        Child c = new Child();

        c.showFather();
        c.showMother();
    }
}
