import java.util.*;
import java.util.stream.*;

public class StreamInterviewPrograms {
    public static void main(String[] args) {

        List<Integer> numbers =
            Arrays.asList(10, 20, 30, 40, 50, 20);

        // 1. Find even numbers
        List<Integer> even = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());

        System.out.println("Even: " + even);

        // 2. Find maximum number
        int max = numbers.stream()
            .max(Integer::compareTo)
            .orElseThrow();

        System.out.println("Maximum: " + max);

        // 3. Find minimum number
        int min = numbers.stream()
            .min(Integer::compareTo)
            .orElseThrow();

        System.out.println("Minimum: " + min);

        // 4. Find sum
        int sum = numbers.stream()
            .mapToInt(Integer::intValue)
            .sum();

        System.out.println("Sum: " + sum);

        // 5. Remove duplicates
        List<Integer> unique = numbers.stream()
            .distinct()
            .collect(Collectors.toList());

        System.out.println("Unique: " + unique);

        // 6. Sort numbers
        List<Integer> sorted = numbers.stream()
            .sorted()
            .collect(Collectors.toList());

        System.out.println("Sorted: " + sorted);

        // 7. Count elements
        long count = numbers.stream().count();

        System.out.println("Count: " + count);

        // 8. Find first element
        int first = numbers.stream()
            .findFirst()
            .orElseThrow();

        System.out.println("First: " + first);

        // 9. Check whether any number is greater than 40
        boolean result = numbers.stream()
            .anyMatch(n -> n > 40);

        System.out.println("Any greater than 40: " + result);

        // 10. Square every number
        List<Integer> squares = numbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());

        System.out.println("Squares: " + squares);
    }
}
