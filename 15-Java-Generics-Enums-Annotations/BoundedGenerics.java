class Calculator<T extends Number> {

    T number;

    Calculator(T number) {
        this.number = number;
    }

    double getDoubleValue() {
        return number.doubleValue();
    }
}

public class BoundedGenerics {
    public static void main(String[] args) {

        Calculator<Integer> c1 = new Calculator<>(100);
        Calculator<Double> c2 = new Calculator<>(25.5);

        System.out.println(c1.getDoubleValue());
        System.out.println(c2.getDoubleValue());
    }
}
