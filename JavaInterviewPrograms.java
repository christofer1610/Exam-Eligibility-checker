import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/** Small, independent programs commonly used in entry-level Java interviews. */
public class JavaInterviewPrograms {
    public static void main(String[] args) {
        System.out.println("Reverse: " + reverse("Java Interview"));
        System.out.println("Palindrome: " + isPalindrome("Madam"));
        System.out.println("Factorial: " + factorial(5));
        System.out.println("Fibonacci: " + fibonacci(8));
        System.out.println("Prime: " + isPrime(29));
        System.out.println("Duplicates: " + duplicateCharacters("programming"));
        System.out.println("Second largest: " + secondLargest(new int[] {10, 4, 20, 20, 7}));
        System.out.println("Sorted: " + Arrays.toString(sort(new int[] {5, 1, 4, 2})));
        System.out.println("Word counts: " + wordCounts("java is fun and java is practical"));
    }

    static String reverse(String text) {
        return new StringBuilder(text).reverse().toString();
    }

    static boolean isPalindrome(String text) {
        String normalized = text.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        return normalized.equals(reverse(normalized));
    }

    static long factorial(int number) {
        if (number < 0) throw new IllegalArgumentException("Number must be non-negative");
        long result = 1;
        for (int i = 2; i <= number; i++) result *= i;
        return result;
    }

    static List<Integer> fibonacci(int count) {
        if (count < 0) throw new IllegalArgumentException("Count must be non-negative");
        java.util.ArrayList<Integer> values = new java.util.ArrayList<>();
        int first = 0, second = 1;
        for (int i = 0; i < count; i++) {
            values.add(first);
            int next = first + second;
            first = second;
            second = next;
        }
        return values;
    }

    static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int divisor = 2; divisor * divisor <= number; divisor++) {
            if (number % divisor == 0) return false;
        }
        return true;
    }

    static Map<Character, Long> duplicateCharacters(String text) {
        return text.toLowerCase().chars()
                .filter(Character::isLetterOrDigit)
                .mapToObj(value -> (char) value)
                .collect(Collectors.groupingBy(
                        Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                        (a, b) -> a, LinkedHashMap::new));
    }

    static int secondLargest(int[] values) {
        return Arrays.stream(values)
                .distinct()
                .boxed()
                .sorted(java.util.Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Need two distinct values"));
    }

    static int[] sort(int[] values) {
        return Arrays.stream(values).sorted().toArray();
    }

    static Map<String, Long> wordCounts(String sentence) {
        return Arrays.stream(sentence.toLowerCase().split("\\s+"))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
    }
}
