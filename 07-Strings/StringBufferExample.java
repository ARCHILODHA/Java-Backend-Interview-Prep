public class StringBufferExample {

    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("Java");

        sb.append(" Programming");

        sb.insert(4, " Backend");

        System.out.println(sb);

        sb.reverse();

        System.out.println(sb);

    }
}
