enum Status {
    PENDING,
    APPROVED,
    REJECTED
}

public class EnumMethods {
    public static void main(String[] args) {

        Status status = Status.APPROVED;

        System.out.println(status.name());

        System.out.println(status.ordinal());

        Status s = Status.valueOf("PENDING");

        System.out.println(s);

        for (Status value : Status.values()) {
            System.out.println(value);
        }
    }
}
