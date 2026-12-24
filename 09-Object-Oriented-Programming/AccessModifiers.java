class Student {

    public String name = "Rahul";

    private int age = 21;

    protected String college = "Tech College";

    String city = "Udaipur";

    public void display() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(college);
        System.out.println(city);
    }
}

public class AccessModifiers {
    public static void main(String[] args) {

        Student s = new Student();

        s.display();

        System.out.println(s.name);
        System.out.println(s.city);
    }
}
