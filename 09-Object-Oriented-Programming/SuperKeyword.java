class Animal {

    String name = "Animal";

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {

    String name = "Dog";

    void display() {

        System.out.println(super.name);

        super.eat();
    }
}

public class SuperKeyword {
    public static void main(String[] args) {

        Dog d = new Dog();

        d.display();
    }
}
