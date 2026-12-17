public class VariableScope {

    int instanceVariable = 10;

    static int staticVariable = 20;

    public void display() {

        int localVariable = 30;

        System.out.println("Local: " + localVariable);
        System.out.println("Instance: " + instanceVariable);
        System.out.println("Static: " + staticVariable);
    }

    public static void main(String[] args) {

        VariableScope obj = new VariableScope();

        obj.display();
    }
}
