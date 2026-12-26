import java.util.ArrayList;
import java.util.Collections;

class Student implements Comparable<Student> {

    int marks;

    Student(int marks) {
        this.marks = marks;
    }

    public int compareTo(Student other) {
        return Integer.compare(this.marks, other.marks);
    }
}

public class ComparableExample {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(80));
        list.add(new Student(60));
        list.add(new Student(90));

        Collections.sort(list);

        for (Student s : list) {
            System.out.println(s.marks);
        }
    }
}
